/*
 * Copyright © 2015 The Gravitee team (http://gravitee.io)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.gravitee.apim.core.logs_engine.use_case;

import io.gravitee.apim.core.UseCase;
import io.gravitee.apim.core.audit.model.AuditInfo;
import io.gravitee.apim.core.log.crud_service.ConnectionLogsCrudService;
import io.gravitee.apim.core.logs_engine.model.ApiLog;
import io.gravitee.apim.core.logs_engine.model.ApiLogDiagnostic;
import io.gravitee.apim.core.logs_engine.model.ArrayFilter;
import io.gravitee.apim.core.logs_engine.model.BaseApplication;
import io.gravitee.apim.core.logs_engine.model.BasePlan;
import io.gravitee.apim.core.logs_engine.model.Filter;
import io.gravitee.apim.core.logs_engine.model.HttpMethod;
import io.gravitee.apim.core.logs_engine.model.NumberFilter;
import io.gravitee.apim.core.logs_engine.model.Operator;
import io.gravitee.apim.core.logs_engine.model.Pagination;
import io.gravitee.apim.core.logs_engine.model.SearchLogsRequest;
import io.gravitee.apim.core.logs_engine.model.SearchLogsResponse;
import io.gravitee.apim.core.logs_engine.model.StringFilter;
import io.gravitee.definition.model.DefinitionVersion;
import io.gravitee.rest.api.model.analytics.Range;
import io.gravitee.rest.api.model.analytics.SearchLogsFilters;
import io.gravitee.rest.api.model.common.Pageable;
import io.gravitee.rest.api.model.common.PageableImpl;
import io.gravitee.rest.api.model.v4.log.connection.BaseConnectionLog;
import io.gravitee.rest.api.model.v4.log.connection.ConnectionDiagnosticModel;
import io.gravitee.rest.api.service.common.ExecutionContext;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@UseCase
public class SearchEnvironmentLogsUseCase {

    private static final int DEFAULT_PAGE = 1;
    private static final int DEFAULT_PER_PAGE = 10;

    private final ConnectionLogsCrudService connectionLogsCrudService;

    public SearchEnvironmentLogsUseCase(ConnectionLogsCrudService connectionLogsCrudService) {
        this.connectionLogsCrudService = connectionLogsCrudService;
    }

    public record Input(AuditInfo auditInfo, SearchLogsRequest request) {}

    public record Output(SearchLogsResponse response) {}

    public Output execute(Input input) {
        var executionContext = new ExecutionContext(input.auditInfo.organizationId(), input.auditInfo.environmentId());
        var pageable = buildPageable(input.request);
        var searchFilters = buildFilters(input.request);
        io.gravitee.rest.api.model.v4.log.SearchLogsResponse<BaseConnectionLog> searchLogResponse =
            connectionLogsCrudService.searchConnectionLogs(executionContext, searchFilters, pageable, List.of(DefinitionVersion.V4));
        return new Output(mapResponse(searchLogResponse, pageable));
    }

    private Pageable buildPageable(SearchLogsRequest request) {
        var page = Optional.ofNullable(request.page()).orElse(DEFAULT_PAGE);
        var perPage = Optional.ofNullable(request.perPage()).orElse(DEFAULT_PER_PAGE);
        return new PageableImpl(page, perPage);
    }

    private SearchLogsFilters buildFilters(SearchLogsRequest request) {
        var builder = SearchLogsFilters.builder();

        if (request.timeRange() != null) {
            builder.from(toEpochMilli(request.timeRange().from()));
            builder.to(toEpochMilli(request.timeRange().to()));
        }

        Set<String> apiIds = new HashSet<>();
        Set<String> applicationIds = new HashSet<>();
        Set<String> planIds = new HashSet<>();
        Set<io.gravitee.common.http.HttpMethod> methods = new HashSet<>();
        Set<Integer> statuses = new HashSet<>();
        Set<String> entrypointIds = new HashSet<>();
        String uri = null;
        List<Range> responseTimeRanges = new ArrayList<>();

        if (request.filters() != null) {
            for (Filter filter : request.filters()) {
                var instance = filter.actualInstance();
                if (instance instanceof StringFilter stringFilter) {
                    uri = applyStringFilter(stringFilter, apiIds, applicationIds, planIds, methods, statuses, entrypointIds, uri);
                } else if (instance instanceof ArrayFilter arrayFilter) {
                    applyArrayFilter(arrayFilter, apiIds, applicationIds, planIds, methods, statuses, entrypointIds);
                } else if (instance instanceof NumberFilter numberFilter) {
                    applyNumberFilter(numberFilter, statuses, responseTimeRanges);
                }
            }
        }

        builder.apiIds(apiIds.isEmpty() ? null : apiIds);
        builder.applicationIds(applicationIds.isEmpty() ? null : applicationIds);
        builder.planIds(planIds.isEmpty() ? null : planIds);
        builder.methods(methods.isEmpty() ? null : methods);
        builder.statuses(statuses.isEmpty() ? null : statuses);
        builder.entrypointIds(entrypointIds.isEmpty() ? null : entrypointIds);
        builder.uri(uri);
        builder.responseTimeRanges(responseTimeRanges.isEmpty() ? null : responseTimeRanges);

        return builder.build();
    }

    private String applyStringFilter(
        StringFilter filter,
        Set<String> apiIds,
        Set<String> applicationIds,
        Set<String> planIds,
        Set<io.gravitee.common.http.HttpMethod> methods,
        Set<Integer> statuses,
        Set<String> entrypointIds,
        String uri
    ) {
        if (filter.operator() != Operator.EQ) {
            return uri;
        }

        return switch (filter.name()) {
            case API -> {
                apiIds.add(filter.value());
                yield uri;
            }
            case APPLICATION -> {
                applicationIds.add(filter.value());
                yield uri;
            }
            case PLAN -> {
                planIds.add(filter.value());
                yield uri;
            }
            case HTTP_METHOD -> {
                methods.add(io.gravitee.common.http.HttpMethod.valueOf(filter.value()));
                yield uri;
            }
            case HTTP_STATUS -> {
                statuses.add(Integer.parseInt(filter.value()));
                yield uri;
            }
            case HTTP_PATH -> filter.value();
            case HTTP_PATH_MAPPING -> filter.value();
            case GATEWAY -> {
                entrypointIds.add(filter.value());
                yield uri;
            }
            default -> uri;
        };
    }

    private void applyArrayFilter(
        ArrayFilter filter,
        Set<String> apiIds,
        Set<String> applicationIds,
        Set<String> planIds,
        Set<io.gravitee.common.http.HttpMethod> methods,
        Set<Integer> statuses,
        Set<String> entrypointIds
    ) {
        if (filter.operator() != Operator.IN) {
            return;
        }
        switch (filter.name()) {
            case API -> apiIds.addAll(filter.value());
            case APPLICATION -> applicationIds.addAll(filter.value());
            case PLAN -> planIds.addAll(filter.value());
            case HTTP_METHOD -> filter.value().forEach(value -> methods.add(io.gravitee.common.http.HttpMethod.valueOf(value)));
            case HTTP_STATUS -> filter.value().forEach(value -> statuses.add(Integer.parseInt(value)));
            case HTTP_PATH, HTTP_PATH_MAPPING -> {
                /* not supported as list */
            }
            case GATEWAY -> entrypointIds.addAll(filter.value());
            default -> {}
        }
    }

    private void applyNumberFilter(NumberFilter filter, Set<Integer> statuses, List<Range> responseTimeRanges) {
        switch (filter.name()) {
            case HTTP_STATUS -> statuses.add(filter.value());
            case HTTP_GATEWAY_RESPONSE_TIME -> {
                if (filter.operator() == Operator.GTE) {
                    responseTimeRanges.add(new Range(filter.value().longValue(), null));
                } else if (filter.operator() == Operator.LTE) {
                    responseTimeRanges.add(new Range(null, filter.value().longValue()));
                }
            }
            default -> {}
        }
    }

    private long toEpochMilli(OffsetDateTime odt) {
        return odt.toInstant().toEpochMilli();
    }

    private SearchLogsResponse mapResponse(
        io.gravitee.rest.api.model.v4.log.SearchLogsResponse<BaseConnectionLog> source,
        Pageable pageable
    ) {
        var perPage = pageable.getPageSize();
        var page = pageable.getPageNumber();
        var data = source.logs() == null ? List.<ApiLog>of() : source.logs().stream().map(this::mapApiLog).toList();

        var pageCount = perPage == 0 ? 0 : (int) Math.ceil((double) source.total() / perPage);
        var pagination = new Pagination(page, perPage, pageCount, data.size(), source.total());

        return new SearchLogsResponse(data, pagination, null);
    }

    private ApiLog mapApiLog(BaseConnectionLog item) {
        return new ApiLog(
            toOffsetDateTime(item.getTimestamp()),
            item.getRequestId(),
            item.getRequestId(),
            mapHttpMethod(item.getMethod()),
            item.getClientIdentifier(),
            mapPlan(item.getPlanId()),
            mapApplication(item.getApplicationId()),
            item.getTransactionId(),
            item.getStatus(),
            item.isRequestEnded(),
            safeToInteger(item.getGatewayResponseTime()),
            item.getUri(),
            item.getEndpoint(),
            item.getMessage(),
            item.getErrorKey(),
            item.getErrorComponentName(),
            item.getErrorComponentType(),
            mapWarnings(item.getWarnings()),
            item.getAdditionalMetrics() != null ? item.getAdditionalMetrics() : Map.of()
        );
    }

    private OffsetDateTime toOffsetDateTime(String timestamp) {
        return timestamp == null ? null : OffsetDateTime.parse(timestamp);
    }

    private HttpMethod mapHttpMethod(io.gravitee.common.http.HttpMethod method) {
        return method == null ? null : HttpMethod.valueOf(method.name());
    }

    private BasePlan mapPlan(String planId) {
        if (planId == null) {
            return null;
        }
        return new BasePlan(planId, null, null, null, null, null);
    }

    private BaseApplication mapApplication(String applicationId) {
        if (applicationId == null) {
            return null;
        }
        return new BaseApplication(applicationId, null, null, null, null, null, null);
    }

    private Integer safeToInteger(long value) {
        return (int) Math.min(Integer.MAX_VALUE, value);
    }

    private List<ApiLogDiagnostic> mapWarnings(List<ConnectionDiagnosticModel> warnings) {
        if (warnings == null) {
            return List.of();
        }
        return warnings
            .stream()
            .map(warning ->
                new ApiLogDiagnostic(warning.getComponentType(), warning.getComponentName(), warning.getKey(), warning.getMessage())
            )
            .collect(Collectors.toList());
    }
}

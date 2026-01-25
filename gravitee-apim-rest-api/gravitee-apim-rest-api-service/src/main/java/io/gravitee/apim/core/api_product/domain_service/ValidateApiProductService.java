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
package io.gravitee.apim.core.api_product.domain_service;

import io.gravitee.apim.core.DomainService;
import io.gravitee.apim.core.api.model.Api;
import io.gravitee.apim.core.api.model.ApiFieldFilter;
import io.gravitee.apim.core.api.model.ApiSearchCriteria;
import io.gravitee.apim.core.api_product.exception.ApisNotLinkableException;
import io.gravitee.apim.core.api_product.model.ApiProduct;
import io.gravitee.apim.core.api.query_service.ApiQueryService;
import io.gravitee.apim.core.utils.StringUtils;
import io.gravitee.definition.model.DefinitionVersion;
import io.gravitee.definition.model.v4.ApiType;
import io.gravitee.rest.api.service.exceptions.InvalidDataException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;

@DomainService
@RequiredArgsConstructor
public class ValidateApiProductService {

    private final ApiQueryService apiQueryService;

    public void validate(ApiProduct apiProduct) {
        if (StringUtils.isEmpty(apiProduct.getName())) {
            throw new InvalidDataException("API Product name is required.");
        }
        if (StringUtils.isEmpty(apiProduct.getVersion())) {
            throw new InvalidDataException("API Product version is required.");
        }
    }

    /**
     * Validates that all given API IDs refer to APIs that are linkable to an API Product
     * (V4 Proxy with {@code allowInApiProduct} enabled). Uses a single bulk fetch and in-memory filter.
     *
     * @param environmentId the environment id
     * @param apiIds        the API IDs to validate
     * @throws ApisNotLinkableException if any API is not linkable, containing the invalid IDs
     */
    public void validateApisAreLinkable(String environmentId, Set<String> apiIds) {
        if (apiIds == null || apiIds.isEmpty()) {
            return;
        }

        var criteria = ApiSearchCriteria
            .builder()
            .ids(new ArrayList<>(apiIds))
            .environmentId(environmentId)
            .build();
        var fieldFilter = ApiFieldFilter.builder().definitionExcluded(false).pictureExcluded(true).build();

        List<Api> foundApis = apiQueryService.search(criteria, null, fieldFilter).collect(Collectors.toList());

        Set<String> nonLinkableApiIds = foundApis
            .stream()
            .filter(api -> !isLinkable(api))
            .map(Api::getId)
            .collect(Collectors.toSet());

        Set<String> requestedIds = Set.copyOf(apiIds);
        Set<String> foundIds = foundApis.stream().map(Api::getId).collect(Collectors.toSet());
        for (String id : requestedIds) {
            if (!foundIds.contains(id)) {
                nonLinkableApiIds.add(id);
            }
        }

        if (!nonLinkableApiIds.isEmpty()) {
            throw new ApisNotLinkableException(nonLinkableApiIds);
        }
    }

    private static boolean isLinkable(Api api) {
        if (api.getType() != ApiType.PROXY || api.getDefinitionVersion() != DefinitionVersion.V4) {
            return false;
        }
        var def = api.getApiDefinitionValue();
        return def instanceof io.gravitee.definition.model.v4.Api v4Def && v4Def.isAllowInApiProduct();
    }
}

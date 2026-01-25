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
package io.gravitee.apim.core.api.use_case;

import io.gravitee.apim.core.UseCase;
import io.gravitee.apim.core.api.crud_service.ApiCrudService;
import io.gravitee.apim.core.api.domain_service.import_definition.ImportDefinitionCreateDomainService;
import io.gravitee.apim.core.api.model.ApiWithFlows;
import io.gravitee.apim.core.api.model.import_definition.ApiExport;
import io.gravitee.apim.core.api.model.import_definition.ImportDefinition;
import io.gravitee.apim.core.api_product.query_service.ApiProductQueryService;
import io.gravitee.apim.core.audit.model.AuditInfo;
import io.gravitee.apim.core.exception.ValidationDomainException;
import io.gravitee.definition.model.DefinitionVersion;
import io.gravitee.definition.model.v4.ApiType;
import io.gravitee.rest.api.service.exceptions.ApiAlreadyExistsException;
import io.gravitee.rest.api.service.exceptions.ApiDefinitionVersionNotSupportedException;
import lombok.CustomLog;

@UseCase
@CustomLog
public class ImportApiDefinitionUseCase {

    public record Input(ImportDefinition importDefinition, AuditInfo auditInfo) {}

    public record Output(ApiWithFlows apiWithFlows) {}

    private final ApiCrudService apiCrudService;
    private final ImportDefinitionCreateDomainService importDefinitionCreateDomainService;
    private final ApiProductQueryService apiProductQueryService;

    public ImportApiDefinitionUseCase(
        ApiCrudService apiCrudService,
        ImportDefinitionCreateDomainService importDefinitionCreateDomainService,
        ApiProductQueryService apiProductQueryService
    ) {
        this.apiCrudService = apiCrudService;
        this.importDefinitionCreateDomainService = importDefinitionCreateDomainService;
        this.apiProductQueryService = apiProductQueryService;
    }

    public Output execute(Input input) {
        ensureIsV4Api(input.importDefinition().getApiExport());
        ensureApiDoesNotExist(input);
        validateAllowInApiProductForImport(input.importDefinition().getApiExport());

        var createdApi = importDefinitionCreateDomainService.create(input.auditInfo, input.importDefinition);
        return new Output(createdApi);
    }

    /**
     * Check no API with the same ID already exist, else throw an exception. Then create the API with the ID from input.
     */
    private void ensureApiDoesNotExist(Input input) {
        var apiId = input.importDefinition().getApiExport().getId();
        if (apiId != null && apiCrudService.existsById(apiId)) {
            throw new ApiAlreadyExistsException(apiId);
        }
    }

    private void ensureIsV4Api(ApiExport api) {
        if (api.getDefinitionVersion() != DefinitionVersion.V4) {
            throw new ApiDefinitionVersionNotSupportedException(api.getDefinitionVersion().getLabel());
        }
    }

    /**
     * Validates that allowInApiProduct is not being disabled if the API is already in an API Product.
     * This check is performed before the API is created/imported.
     *
     * @param apiExport the API export definition being imported
     */
    private void validateAllowInApiProductForImport(ApiExport apiExport) {
        // Only validate for V4 Proxy APIs
        if (apiExport.getType() != ApiType.PROXY) {
            return;
        }

        // Identify the effective value of 'allowInApiProduct' from the imported definition.
        // Default to false if null/missing, consistent with the constructor.
        boolean isAllowedInProduct = Boolean.TRUE.equals(apiExport.getAllowInApiProduct());

        // Resolve the API ID. The import definition usually contains the ID.
        String targetApiId = apiExport.getId();

        // Validation: If the user tries to set it to FALSE, check if it's already in a product.
        // We use existsByApiId because if the API was deleted (and being re-imported),
        // this will naturally return false, allowing the import.
        // If the API exists and is linked, this returns true, blocking the invalid update.
        if (!isAllowedInProduct && targetApiId != null) {
            boolean isUsedInProduct = apiProductQueryService.existsByApiId(targetApiId);
            if (isUsedInProduct) {
                throw new ValidationDomainException(
                    "Cannot disable 'allowInApiProduct' because this API is already part of an API Product. " +
                        "Remove the API from all API Products before disabling this setting."
                );
            }
        }
    }
}

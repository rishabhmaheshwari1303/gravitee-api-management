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

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import io.gravitee.apim.core.api.query_service.ApiQueryService;
import io.gravitee.apim.core.api_product.query_service.ApiProductQueryService;
import io.gravitee.apim.core.exception.ValidationDomainException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ValidateApiProductServiceTest {

    private ApiQueryService apiQueryService;
    private ApiProductQueryService apiProductQueryService;

    private ValidateApiProductService cut;

    @BeforeEach
    void setUp() {
        apiQueryService = mock(ApiQueryService.class);
        apiProductQueryService = mock(ApiProductQueryService.class);
        cut = new ValidateApiProductService(apiQueryService, apiProductQueryService);
    }

    @Test
    void should_allow_change_when_not_in_product() {
        // Given
        String apiId = "api-id";
        Boolean currentAllowInApiProduct = true;
        Boolean updateAllowInApiProduct = false;

        when(apiProductQueryService.existsByApiId(apiId)).thenReturn(false);

        // When / Then
        assertThatCode(() ->
            cut.validateAllowInProductChange(apiId, currentAllowInApiProduct, updateAllowInApiProduct)
        ).doesNotThrowAnyException();
    }

    @Test
    void should_block_change_when_in_product_and_value_changes() {
        // Given
        String apiId = "api-id";
        Boolean currentAllowInApiProduct = true;
        Boolean updateAllowInApiProduct = false;

        when(apiProductQueryService.existsByApiId(apiId)).thenReturn(true);

        // When / Then
        assertThatThrownBy(() -> cut.validateAllowInProductChange(apiId, currentAllowInApiProduct, updateAllowInApiProduct))
            .isInstanceOf(ValidationDomainException.class)
            .hasMessageContaining("part of an API Product");
    }

    @Test
    void should_allow_change_when_in_product_but_value_unchanged() {
        // Given
        String apiId = "api-id";
        Boolean currentAllowInApiProduct = true;
        Boolean updateAllowInApiProduct = true;

        when(apiProductQueryService.existsByApiId(apiId)).thenReturn(true);

        // When / Then
        assertThatCode(() ->
            cut.validateAllowInProductChange(apiId, currentAllowInApiProduct, updateAllowInApiProduct)
        ).doesNotThrowAnyException();
    }

    @Test
    void should_return_early_when_update_value_is_null() {
        // Given
        String apiId = "api-id";
        Boolean currentAllowInApiProduct = true;

        // When / Then (no interaction with ApiProductQueryService expected)
        assertThatCode(() -> cut.validateAllowInProductChange(apiId, currentAllowInApiProduct, null)).doesNotThrowAnyException();
    }
}

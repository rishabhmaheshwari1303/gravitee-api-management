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
package io.gravitee.apim.core.api_product.exception;

import io.gravitee.apim.core.exception.ValidationDomainException;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.Getter;

/**
 * Thrown when one or more APIs cannot be added to an API Product because {@code allowInApiProduct} is disabled.
 * Carries the set of invalid API IDs for precise error reporting.
 */
@Getter
public class ApisNotLinkableException extends ValidationDomainException {

    public static final String TECHNICAL_CODE = "apis_not_linkable";
    public static final String PARAM_INVALID_API_IDS = "invalid_api_ids";

    private final Set<String> invalidApiIds;

    public ApisNotLinkableException(Set<String> apiIds) {
        super(
            "The following APIs cannot be added to an API Product because 'allowInApiProduct' is disabled: " +
            String.join(", ", apiIds),
            Map.of(PARAM_INVALID_API_IDS, apiIds.stream().sorted().collect(Collectors.joining(",")))
        );
        this.invalidApiIds = Set.copyOf(apiIds);
    }
}

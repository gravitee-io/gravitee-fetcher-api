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
package io.gravitee.fetcher.api;

import java.net.InetAddress;
import java.net.URI;

/**
 * Decides which destinations a fetcher may connect to. The Management API provides it as a bean, built from the
 * node's import settings.
 *
 * <p>A fetcher connects to the address returned here rather than resolving the host again: a second resolution may
 * answer differently from the one that was checked.
 */
public interface DestinationPolicy {
    /**
     * Resolves the host of a destination and checks it against the node's rules.
     *
     * @param destination an absolute URI, the configured one or a redirect target
     * @return the address to connect to
     * @throws DestinationForbiddenException when the node's rules refuse the destination
     * @throws FetcherException when the host cannot be resolved
     */
    InetAddress resolve(URI destination) throws FetcherException;

    /**
     * Checks a destination against the node's rules without returning an address, for a fetcher that does not connect
     * to it directly, such as one going through a proxy that resolves the host itself. The host is resolved only when
     * the rules need its addresses.
     *
     * @param destination an absolute URI, the configured one or a redirect target
     * @throws DestinationForbiddenException when the node's rules refuse the destination
     */
    void check(URI destination) throws FetcherException;
}

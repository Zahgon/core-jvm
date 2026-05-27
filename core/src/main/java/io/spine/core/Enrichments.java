/*
 * Copyright 2022, TeamDev. All rights reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Redistribution and use in source and/or binary forms, with or without
 * modification, must retain the above copyright notice and the following
 * disclaimer.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS
 * "AS IS" AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT
 * LIMITED TO, THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR
 * A PARTICULAR PURPOSE ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT
 * OWNER OR CONTRIBUTORS BE LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL,
 * SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT
 * LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS OF USE,
 * DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND ON ANY
 * THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 * (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
 * OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
package io.spine.core;

import com.google.protobuf.Message;
import io.spine.core.Enrichment.Container;
import io.spine.core.Enrichment.ModeCase;
import io.spine.type.TypeName;
import java.util.Deque;
import java.util.Optional;
import static com.google.common.collect.Queues.newArrayDeque;
import static io.spine.protobuf.AnyPacker.unpack;
import static io.spine.util.Exceptions.newIllegalStateException;

/**
 * Utility class for working with event enrichments.
 */
final class Enrichments {

    /**
     * Prevents instantiation of this utility class.
     */
    private Enrichments() {
    }

    /**
     * Obtains the container of enrichments from the passed enclosing instance,
     * if it its {@link ModeCase} allows for having enrichments.
     *
     * <p>Otherwise, empty {@code Optional} is returned.
     */
    static Optional<Container> containerIn(EnrichableMessageContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains enrichment from the passed container.
     */
    static <E extends Message> Optional<E> find(Class<E> enrichmentClass, Container container) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains enrichment of the passed class from the container.
     *
     * @throws IllegalStateException if there is no enrichment of this class in the passed container
     */
    static <E extends Message> E get(Class<E> enrichmentClass, Container container) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <E extends Message> Optional<E> findType(TypeName typeName, Class<E> enrichmentClass, Container container) {
        var any = container.getItemsMap().get(typeName.value());
        var result = Optional.ofNullable(any).map(packed -> unpack(packed, enrichmentClass));
        return result;
    }

    /**
     * Clears the enrichments from the {@code event} and its origin.
     */
    // Uses the deprecated field to be sure to clean up old data.
    @SuppressWarnings("deprecation")
    static Event clear(Event event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Clears the enrichments from the {@code event} and all of its parent contexts.
     */
    @SuppressWarnings({ "deprecation", /* Uses the deprecated field to be sure to clean up old data. */
    "ConstantConditions" /* Checked logically. */
    })
    static Event clearAll(Event event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Traverses the event parent context hierarchy until non-{@link EventContext} origin is found.
     *
     * <p>All of the {@link EventContext}-kind origins are collected and returned as
     * {@code Deque<EventContext.Builder>}, where the deepest origin resides last.
     */
    // Uses the deprecated field to be sure to clean up old data.
    @SuppressWarnings("deprecation")
    private static Deque<EventContext.Builder> eventContextHierarchy(EventContext.Builder eventContext) {
        var child = eventContext;
        var originCase = child.getOriginCase();
        Deque<EventContext.Builder> contexts = newArrayDeque();
        contexts.add(child);
        while (originCase == EventContext.OriginCase.EVENT_CONTEXT) {
            var origin = child.getEventContext().toBuilder().clearEnrichment();
            contexts.add(origin);
            child = origin;
            originCase = child.getOriginCase();
        }
        return contexts;
    }
}

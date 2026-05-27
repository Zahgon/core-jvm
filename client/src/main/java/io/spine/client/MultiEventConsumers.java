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
package io.spine.client;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import io.grpc.stub.StreamObserver;
import io.spine.base.EventMessage;
import io.spine.core.Event;
import io.spine.core.EventContext;
import io.spine.logging.WithLogging;
import org.jspecify.annotations.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import static com.google.common.base.Preconditions.checkNotNull;

/**
 * An association of event types to their consumers which also delivers events.
 *
 * <p>A consumer of an event can accept {@linkplain EventConsumer event message and its context}
 * or {@linkplain Consumer only event message}.
 */
final class MultiEventConsumers implements WithLogging {

    private final ImmutableMap<Class<? extends EventMessage>, EventConsumers<? extends EventMessage>> map;

    static Builder newBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private MultiEventConsumers(Builder builder) {
        this.map = ImmutableMap.copyOf(builder.toMap());
    }

    /**
     * Obtains the set of consumed event types.
     */
    ImmutableSet<Class<? extends EventMessage>> eventTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns {@code true} if no event consumers were collected, {@code false} otherwise.
     */
    boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains all the consumers grouped by type of consumed events.
     */
    ImmutableMap<Class<? extends EventMessage>, StreamObserver<Event>> toObservers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an observer that would deliver events to all the consumers.
     *
     * @param handler
     *         the handler for possible errors reported by the server.
     *         If null the error will be simply logged.
     */
    StreamObserver<Event> toObserver(@Nullable ErrorHandler handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder for {@link MultiEventConsumers}.
     */
    static final class Builder {

        /**
         * Maps a type of an event to the builder of {@code EventConsumers} of such events.
         */
        private final Map<Class<? extends EventMessage>, EventConsumers.Builder<? extends EventMessage>> map = new HashMap<>();

        /**
         * The handler for streaming errors that may occur during gRPC calls.
         */
        @Nullable
        private ErrorHandler streamingErrorHandler;

        /**
         * The common handler for errors of all consumed event types that may occur.
         */
        @Nullable
        private ConsumerErrorHandler<EventMessage> consumingErrorHandler;

        @CanIgnoreReturnValue
        <E extends EventMessage> Builder observe(Class<E> eventType, Consumer<E> consumer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Adds the consumer of the event message and its context.
         */
        @CanIgnoreReturnValue
        <E extends EventMessage> Builder observe(Class<E> eventType, EventConsumer<E> consumer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @CanIgnoreReturnValue
        private <E extends EventMessage> Builder doPut(Class<E> eventType, EventConsumer<E> ec) {
            if (map.containsKey(eventType)) {
                @SuppressWarnings("unchecked")
                var // The cast is protected by generic params of this method.
                builder = (EventConsumers.Builder<E>) map.get(eventType);
                builder.add(ec);
            } else {
                map.put(eventType, EventConsumers.<E>newBuilder().add(ec));
            }
            return this;
        }

        /**
         * Produces a map from an event type to consumers of those events.
         */
        private ImmutableMap<Class<? extends EventMessage>, EventConsumers<? extends EventMessage>> toMap() {
            ImmutableMap.Builder<Class<? extends EventMessage>, EventConsumers<? extends EventMessage>> builder = ImmutableMap.builder();
            for (var eventType : map.keySet()) {
                var consumers = map.get(eventType);
                if (streamingErrorHandler != null) {
                    consumers.onStreamingError(streamingErrorHandler);
                }
                if (consumingErrorHandler != null) {
                    consumers.onConsumingError(new DelegatingEventConsumerHandler<>(consumingErrorHandler));
                }
                builder.put(eventType, consumers.build());
            }
            return builder.build();
        }

        /**
         * Assigns a handler for the error reported to
         * {@link StreamObserver#onError(Throwable)}.
         *
         * <p>Once this handler is called, no more messages will be delivered to consumers.
         *
         * @see #onConsumingError(ConsumerErrorHandler)
         */
        @CanIgnoreReturnValue
        Builder onStreamingError(ErrorHandler handler) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Assigns a handler for an error that may occur in the code of one of the consumers.
         *
         * <p>After this handler called, remaining consumers will get the message as usually.
         *
         * @see #onStreamingError(ErrorHandler)
         */
        @CanIgnoreReturnValue
        Builder onConsumingError(ConsumerErrorHandler<EventMessage> handler) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Creates the new instance.
         */
        MultiEventConsumers build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Adapts generified {@code ConsumerErrorHandler<E>} API to non-generified
     * so that a common error handler can be used for all the consumers.
     *
     * @param <E>
     *         the type of events observed by an instance of {@code EventConsumers}
     * @see Builder#toMap()
     */
    private static final class DelegatingEventConsumerHandler<E extends EventMessage> implements ConsumerErrorHandler<E> {

        private final ConsumerErrorHandler<EventMessage> delegate;

        private DelegatingEventConsumerHandler(ConsumerErrorHandler<EventMessage> delegate) {
            this.delegate = checkNotNull(delegate);
        }

        @Override
        public void accept(MessageConsumer<E, ?> consumer, Throwable throwable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}

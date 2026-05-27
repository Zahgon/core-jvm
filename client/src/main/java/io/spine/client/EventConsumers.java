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

import io.grpc.stub.StreamObserver;
import io.spine.base.EventMessage;
import io.spine.core.Event;
import io.spine.core.EventContext;

/**
 * A collection of event consumers that delivers messages to them.
 *
 * @param <E>
 *         the type of event messages
 */
final class EventConsumers<E extends EventMessage> extends Consumers<E, EventContext, Event> {

    static <E extends EventMessage> Builder<E> newBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private EventConsumers(Builder<E> builder) {
        super(builder);
    }

    @Override
    StreamObserver<Event> toObserver() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The observer to be supplied to gRPC API.
     */
    private final class DeliveringEventObserver extends DeliveringObserver {

        // The correct type is provided by subscription impl.
        @SuppressWarnings("unchecked")
        @Override
        E toMessage(Event event) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        EventContext toContext(Event event) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * The builder for consumers of events.
     *
     * @param <E>
     *         the type of event messages
     */
    static final class Builder<E extends EventMessage> extends Consumers.Builder<E, EventContext, Event, Builder<E>> {

        @Override
        Builder<E> self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        EventConsumers<E> build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}

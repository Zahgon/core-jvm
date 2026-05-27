/*
 * Copyright 2023, TeamDev. All rights reserved.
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

import com.google.errorprone.annotations.Immutable;
import com.google.protobuf.Descriptors.FieldDescriptor;
import com.google.protobuf.Timestamp;
import io.spine.annotation.GeneratedMixin;
import io.spine.annotation.Internal;
import io.spine.base.Identifier;
import io.spine.logging.WithLogging;
import io.spine.validation.FieldAwareMessage;
import java.util.Optional;
import static io.spine.type.ProtoTexts.shortDebugString;
import static io.spine.util.Exceptions.newIllegalStateException;
import static java.lang.String.format;

/**
 * Mixin interface for {@link EventContext}s.
 */
@GeneratedMixin
@Immutable
interface EventContextMixin extends EventContextOrBuilder, SignalContext, WithTime, EnrichableMessageContext, FieldAwareMessage, WithLogging {

    /**
     * Obtains an actor context for the event context.
     *
     * <p>The context is obtained by traversing the events origin for a valid context source.
     * There can be three sources for the actor context:
     * <ol>
     *     <li>The command context set as the event origin.
     *     <li>The command context of an event which is an origin of this event.
     *     <li>The import context if the event is imported to an aggregate.
     * </ol>
     *
     * <p>If at some point the event origin is not set, an {@link IllegalArgumentException} is
     * thrown as it contradicts the Spine validation rules. See {@link EventContext} proto
     * declaration.
     */
    @Override
    @SuppressWarnings({ // which is the only impl.
    "ClassReferencesSubclass", // For backward compatibility.
    "deprecation" })
    default ActorContext actorContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains the ID of the first signal in a chain.
     *
     * <p>The root message is either a {@code Command} or an {@code Event} which was produced by
     * an actor directly and caused the associated {@code Event} to be emitted.
     *
     * <p>If the associated {@code Event} itself is the root of its chain, i.e. it was imported into
     * the system, the ID cannot be assembled and thus an {@code Optional.empty()} is returned.
     *
     * <p>If the origin cannot be determined, an {@code Optional.empty()} is returned.
     *
     * @see Event#rootMessage()
     */
    // For backward compatibility.
    @SuppressWarnings("deprecation")
    default Optional<MessageId> rootMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains the ID of the entity which produced the event.
     */
    default Object producer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains the time of the event as {@link Timestamp}.
     *
     * @see #instant()
     */
    @Override
    default Timestamp timestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads the values of the fields without using the reflection.
     *
     * <p>During the validation of the contents this call reduces the cost of value extraction.
     * It is needed to improve the performance. However, some of the fields in {@code EventContext}
     * are deprecated, so the respective warnings are suppressed.
     */
    // see the docs.
    @SuppressWarnings({ "OverlyComplexMethod", "MagicNumber", "deprecation" })
    @Override
    @Internal
    default Object readValue(FieldDescriptor field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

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
package io.spine.server.model;

import com.google.common.collect.ImmutableSet;
import com.google.common.reflect.TypeToken;
import com.google.errorprone.annotations.Immutable;
import com.google.protobuf.Message;
import io.spine.annotation.Internal;
import java.lang.reflect.TypeVariable;
import java.util.Optional;
import java.util.function.Predicate;
import static com.google.common.base.Preconditions.checkArgument;
import static com.google.common.base.Preconditions.checkNotNull;

/**
 * Tells if a passed class satisfies some particular criterion.
 */
@Internal
@Immutable
public interface TypeMatcher extends Predicate<Class<?>> {

    /**
     * Creates a type matcher which matches the type if it is a class (i.e., not an interface)
     * implementing the given interface.
     */
    static TypeMatcher classImplementing(Class<?> iface) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a type matcher which matches the type is equal to the passed type.
     */
    static TypeMatcher exactly(Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Tells whether the {@code actual} type matches the {@code expected}.
     *
     * <h2>Use Cases</h2>
     *
     * <h3>Legend</h3>
     *
     * <p>Examples below refer to the types for simplicity;
     * in fact, the respective {@code TypeToken}s for the types are passed into the method.
     *
     * <h3>Rules</h3>
     *
     * <ul>
     *      <li> The same types always match;
     *      e.g. {@code UserId.class} always matches {@code UserId.class}.
     *
     *      <li> Different types always don't match.
     *      e.g. {@code UserId.class} always does not match {@code Nothing.class};
     *
     *      <li> If {@code actual} is a subtype of {@code expected}, they match.
     *      e.g. {@code matches(EventMessage, Nothing)} returns {@code true}.
     *
     *      <li> The generic parameters are taken into account in a similar manner:
     *      same always match, a subtype matches a parent type, different types aren't matching;
     *      e.g.
     *          {@literal matches(Collection<EventMessage>, Set<ProjectEvent>)} is {@code true};
     *          {@literal matches(Collection<EventMessage>, Set<CommandMessage>)} is {@code false}.
     *
     *      <li> If both {@code expected} and {@code actual} types define generic parameters,
     *      and the parameters contain {@code Optional<T>}, the latter is "unpacked" for comparison.
     *      e.g.
     *          {@literal matches(
     *                  Iterable<EventMessage>,
     *                  Triplet<ProjectCreated, ProjectAssigned, Optional<ProjectStarted>
     *              )} is {@code true},
     *          {@literal matches(Optional<EventMessage>, Optional<AddTask>)} is {@code false}.
     *
     *      <li> Generic parameters with wildcard are <em>not</em> supported.
     * </ul>
     */
    // Here we chose readability over compactness.
    @SuppressWarnings("PMD.SimplifyBooleanReturns")
    static boolean matches(TypeToken<?> expected, TypeToken<?> actual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Resolves the generic parameter of the passed type into an actual value.
     *
     * <p>If the resolved parameter type is {@code Optional<T>}, resolves its parameter {@code T}
     * and returns the result. In case the {@code Optional} does not have the generic parameter,
     * returns the type of {@code Optional} itself.
     */
    static TypeToken<?> resolve(TypeToken<?> type, TypeVariable<? extends Class<?>> param) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Tells whether the {@code type} is not the same nor a descendant as {@code expectedSuper}.
     */
    static boolean differs(TypeToken<?> type, TypeToken<?> expectedSuper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean matchOneToOne(TypeToken<?> expected, TypeToken<?> actual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static TypeVariable<? extends Class<?>>[] genericTypesOf(TypeToken<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean matchActualGenericsToOne(TypeToken<?> whoseGenerics, TypeToken<?> expectedGenericType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a set of {@link Message} types that are declared by the given type.
     *
     * <p>The types returned are as narrow as possible.
     *
     * <p>E.g. {@code Pair<TaskCreated, TaskAssigned>} returns {@literal Class<TaskCreated>} and
     * {@code Class<TaskAssigned>}.
     */
    static ImmutableSet<Class<? extends Message>> messagesFitting(TypeToken<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Previously checked {@code cls} is a {@code Message} subtype.
    @SuppressWarnings("unchecked")
    static Class<? extends Message> asMessageType(Class<?> cls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

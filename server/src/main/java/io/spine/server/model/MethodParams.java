/*
 * Copyright 2025, TeamDev. All rights reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * https://www.apache.org/licenses/LICENSE-2.0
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

import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import com.google.errorprone.annotations.Immutable;
import io.spine.base.CommandMessage;
import io.spine.server.event.model.SubscriberMethod;
import org.jspecify.annotations.Nullable;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import static com.google.common.base.Preconditions.checkNotNull;
import static com.google.common.collect.ImmutableList.toImmutableList;
import static io.spine.server.model.TypeMatcher.exactly;

/**
 * Provides information about parameters of a method.
 */
@Immutable
public final class MethodParams {

    private final ImmutableList<Class<?>> params;

    @Nullable
    private final ArgumentFilter filter;

    /**
     * Obtains parameters of the subscriber method.
     *
     * <p>Parameters may include an argument filter.
     */
    public static MethodParams of(SubscriberMethod method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains parameters from the passed method.
     */
    public static MethodParams of(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates the instance with a single parameter of the passed type.
     */
    static MethodParams ofType(Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private MethodParams(@Nullable ArgumentFilter filter, Class<?>... types) {
        this(filter, ImmutableList.copyOf(types));
    }

    private MethodParams(@Nullable ArgumentFilter filter, ImmutableList<Class<?>> params) {
        this.filter = filter;
        this.params = params;
    }

    /**
     * Obtains the number of parameters passed to the method.
     */
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains the simple names of the method parameters.
     */
    public ImmutableList<String> simpleNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains the argument filter if it is specified for the first argument of
     * this instance of method parameters.
     */
    public Optional<ArgumentFilter> filter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains the type of the method parameter.
     *
     * @param index the zero-based index of the type.
     */
    public Class<?> type(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verifies if the method has only one parameter matching the passed criterion.
     */
    public boolean is(TypeMatcher type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verifies if these parameters are exactly of the respective passed types.
     */
    public boolean are(Class<?>... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verifies if these parameters satisfy the respective type matchers.
     */
    public boolean match(TypeMatcher... criteria) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verifies if these parameters satisfy the respective type matchers.
     */
    public boolean match(List<TypeMatcher> criteria) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finds out if the first method parameter is a {@linkplain CommandMessage}.
     *
     * @param method
     *         the method to inspect
     * @return {@code true} if the first parameter is a {@code Command} message,
     *         {@code false} otherwise
     */
    public static boolean firstIsCommand(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // others also have the `filter` field.
    @SuppressWarnings("DuplicateStringLiteralInspection")
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

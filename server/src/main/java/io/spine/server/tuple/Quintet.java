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
package io.spine.server.tuple;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.protobuf.Message;
import io.spine.server.tuple.Element.AValue;
import io.spine.server.tuple.Element.BValue;
import io.spine.server.tuple.Element.CValue;
import io.spine.server.tuple.Element.DValue;
import io.spine.server.tuple.Element.EValue;
import org.jspecify.annotations.Nullable;
import java.io.Serial;
import java.util.Optional;
import static io.spine.server.tuple.Element.value;
import static java.util.Optional.ofNullable;

/**
 * A tuple of five elements.
 *
 * <p>The first element must be a non-default {@link Message}
 * and not {@link com.google.protobuf.Empty Empty}.
 *
 * <p>Other four can be {@code Message}, {@link java.util.Optional Optional} or
 * {@link Either}.
 *
 * @param <A>
 *         the type of the first element
 * @param <B>
 *         the type of the second element
 * @param <C>
 *         the type of the third element
 * @param <D>
 *         the type of the fourth element
 * @param <E>
 *         the type of the fifth element
 */
public final class Quintet<A extends Message, B, C, D, E> extends Tuple implements AValue<A>, BValue<B>, CValue<C>, DValue<D>, EValue<E> {

    @Serial
    private static final long serialVersionUID = 0L;

    private Quintet(A a, B b, C c, D d, E e) {
        super(a, b, c, d, e);
    }

    /**
     * Creates a quintet with all values present.
     */
    public static <A extends Message, B extends Message, C extends Message, D extends Message, E extends Message> Quintet<A, B, C, D, E> of(A a, B b, C c, D d, E e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a quintet with one optional value.
     */
    public static <A extends Message, B extends Message, C extends Message, D extends Message, E extends Message> Quintet<A, B, C, D, Optional<E>> withNullable(A a, B b, C c, D d, @Nullable E e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a quintet with two optional values.
     */
    public static <A extends Message, B extends Message, C extends Message, D extends Message, E extends Message> Quintet<A, B, C, Optional<D>, Optional<E>> withNullable2(A a, B b, C c, @Nullable D d, @Nullable E e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a quintet with three optional values.
     */
    public static <A extends Message, B extends Message, C extends Message, D extends Message, E extends Message> Quintet<A, B, Optional<C>, Optional<D>, Optional<E>> withNullable3(A a, B b, @Nullable C c, @Nullable D d, @Nullable E e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a quintet with four optional values.
     */
    public static <A extends Message, B extends Message, C extends Message, D extends Message, E extends Message> Quintet<A, Optional<B>, Optional<C>, Optional<D>, Optional<E>> withNullable4(A a, @Nullable B b, @Nullable C c, @Nullable D d, @Nullable E e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public A getA() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Tells whether the first element of the tuple is set.
     *
     * <p>Always returns {@code true}.
     */
    @Override
    public boolean hasA() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public B getB() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasB() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public C getC() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasC() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public D getD() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasD() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E getE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CanIgnoreReturnValue
    private static <M extends Message> M checkNotNullOrEmpty(M value) {
        return checkNotNullOrEmpty(Quintet.class, value);
    }

    @CanIgnoreReturnValue
    @Nullable
    private static <M extends Message> M checkNotEmpty(@Nullable M value) {
        return checkNotEmpty(Quintet.class, value);
    }

    @SafeVarargs
    private static <M extends Message> void checkAllNotNullOrEmpty(M... values) {
        checkAllNotNullOrEmpty(Quintet.class, values);
    }

    @SafeVarargs
    private static <M extends Message> void checkAllNotEmpty(M... values) {
        checkAllNotEmpty(Quintet.class, values);
    }
}

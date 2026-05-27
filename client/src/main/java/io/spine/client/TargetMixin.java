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

import com.google.protobuf.Descriptors.Descriptor;
import com.google.protobuf.Message;
import io.spine.annotation.GeneratedMixin;
import io.spine.base.EntityState;
import io.spine.base.EventMessage;
import io.spine.type.TypeUrl;
import java.util.Collection;
import static io.spine.util.Exceptions.newIllegalStateException;

/**
 * Extends the {@link Target} with validation routines.
 */
@GeneratedMixin
interface TargetMixin extends TargetOrBuilder {

    /**
     * Returns the URL of the target type.
     */
    default TypeUrl type() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains the class of the target.
     */
    default Class<Message> messageClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains the descriptor of the target type.
     */
    default Descriptor messageDescriptor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verifies that the target type is a valid type for querying.
     *
     * @throws IllegalArgumentException
     *         if the target type is not a valid type for querying
     */
    default void checkTypeValid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verifies that the target has valid type and filters.
     *
     * @throws IllegalStateException
     *         if either the target type is not a valid type for querying or the filters
     *         are invalid
     * @see FilterMixin#checkCanApplyTo(Target)
     */
    // OK for a proto mixin.
    @SuppressWarnings("ClassReferencesSubclass")
    default void checkValid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

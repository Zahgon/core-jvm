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
package io.spine.server.storage.memory;

import com.google.common.base.MoreObjects;
import io.spine.core.BoundedContextName;
import io.spine.type.TypeUrl;
import java.io.Serializable;
import java.util.Objects;
import static com.google.common.base.Preconditions.checkNotNull;
import static io.spine.util.Preconditions2.checkNotDefaultArg;

/**
 * Attributes for accessing in-memory storage over in-process gRPC.
 *
 * @param <I> the type of entity identifiers used by the storage
 */
public final class StorageSpec<I> implements Serializable {

    private static final long serialVersionUID = 0L;

    // Such a popular noun!
    @SuppressWarnings("DuplicateStringLiteralInspection")
    private static final String FLD_BOUNDED_CONTEXT_NAME = "context";

    private static final String FLD_ENTITY_STATE_URL = "entityStateUrl";

    private static final String FLD_ID_CLASS = "idClass";

    private final BoundedContextName context;

    private final TypeUrl entityStateUrl;

    private final Class<I> idClass;

    public static <I> StorageSpec<I> of(BoundedContextName context, TypeUrl entityStateUrl, Class<I> idClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private StorageSpec(BoundedContextName context, TypeUrl entityStateUrl, Class<I> idClass) {
        this.context = context;
        this.entityStateUrl = entityStateUrl;
        this.idClass = idClass;
    }

    /**
     * Obtains the name of the context served by the storage.
     */
    public BoundedContextName context() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains the URL of the entity state type.
     */
    public TypeUrl entityStateUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains the class of identifiers used by the storage.
     */
    public Class<I> idClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

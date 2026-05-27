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
package io.spine.server.projection;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import io.spine.annotation.Internal;
import io.spine.base.ProjectionState;
import io.spine.server.delivery.EventEndpoint;
import io.spine.server.dispatch.DispatchOutcome;
import io.spine.server.entity.EntityLifecycleMonitor;
import io.spine.server.entity.EntityMessageEndpoint;
import io.spine.server.entity.Repository;
import io.spine.server.entity.TransactionListener;
import io.spine.server.type.EventEnvelope;
import static io.spine.server.projection.ProjectionTransaction.start;

/**
 * Dispatches an event to projections.
 *
 * @param <I>
 *         the type of IDs of projections
 * @param <P>
 *         the type of projections
 * @param <S>
 *         the type of projection states
 */
@Internal
public class ProjectionEndpoint<I, P extends Projection<I, S, ?>, S extends ProjectionState<I>> extends EntityMessageEndpoint<I, P, EventEnvelope> implements EventEndpoint<I> {

    protected ProjectionEndpoint(Repository<I, P> repository, EventEnvelope event) {
        super(repository, event);
    }

    static <I, P extends Projection<I, S, ?>, S extends ProjectionState<I>> ProjectionEndpoint<I, P, S> of(ProjectionRepository<I, P, ?> repository, EventEnvelope event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProjectionRepository<I, P, ?> repository() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected DispatchOutcome performDispatch(I entityId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void afterDispatched(I entityId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected DispatchOutcome runTransactionFor(P projection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CanIgnoreReturnValue
    @Override
    protected DispatchOutcome invokeDispatcher(P projection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean isModified(P projection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void onModified(P projection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Does nothing since a state of a projection should not be necessarily
     * updated upon execution of a {@linkplain io.spine.core.Subscribe subscriber} method.
     */
    @Override
    protected void onEmptyResult(P entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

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
package io.spine.server.entity;

import io.spine.base.Error;
import io.spine.core.Event;
import io.spine.validation.NonValidated;

/**
 * An implementation of a {@code TransactionListener} which does not set any behavior for its
 * callbacks.
 *
 * @param <I>
 *         ID type of the entity under transaction
 */
final class SilentWitness<I> implements TransactionListener<I> {

    @Override
    public void onBeforePhase(Phase<I> phase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onAfterPhase(Phase<I> phase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onBeforeCommit(@NonValidated EntityRecord entityRecord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onTransactionFailed(Error cause, @NonValidated EntityRecord record) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onTransactionFailed(Event cause, @NonValidated EntityRecord entityRecord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onAfterCommit(EntityRecordChange change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

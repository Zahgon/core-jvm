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
package io.spine.server.aggregate;

import com.google.protobuf.util.Timestamps;
import io.spine.base.Identifier;
import io.spine.core.Event;
import io.spine.protobuf.AnyPacker;
import io.spine.server.entity.EntityRecord;
import io.spine.string.Stringifiers;
import static com.google.common.base.Preconditions.checkArgument;
import static com.google.common.base.Preconditions.checkNotNull;
import static com.google.protobuf.util.Timestamps.checkValid;
import static io.spine.util.Preconditions2.checkNotEmptyOrBlank;
import static java.lang.String.format;

/**
 * A factory of records storing the {@link Aggregate} data in a storage.
 */
final class AggregateRecords {

    /**
     * Prevents this utility from instantiation.
     */
    private AggregateRecords() {
    }

    /**
     * Creates a new record for the event emitted by an {@code Aggregate}.
     *
     * @param aggregateId
     *         identifier of the aggregate
     * @param event
     *         event to transform into a record
     * @param <I>
     *         type of Aggregate identifiers
     * @return a new record
     */
    static <I> AggregateEventRecord newEventRecord(I aggregateId, Event event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a new record for the snapshot of the {@code Aggregate}.
     *
     * @param aggregateId
     *         identifier of the aggregate
     * @param snapshot
     *         snapshot to transform into a record
     * @param <I>
     *         type of Aggregate identifiers
     * @return a new record
     */
    static <I> AggregateEventRecord newEventRecord(I aggregateId, Snapshot snapshot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a new record to store the {@code Aggregate} state.
     *
     * @param aggregate
     *         an instance of the aggregate
     * @param includeState
     *         whether the {@linkplain Aggregate#state() business state}
     *         of the Aggregate should be stored
     * @param <I>
     *         type of Aggregate identifiers
     * @return a new record
     */
    static <I> EntityRecord newStateRecord(Aggregate<I, ?, ?> aggregate, boolean includeState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static AggregateEventRecordId eventRecordId(String snapshotId) {
        return AggregateEventRecordId.newBuilder().setValue(snapshotId).build();
    }
}

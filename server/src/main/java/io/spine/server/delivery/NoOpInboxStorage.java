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
package io.spine.server.delivery;

import com.google.common.collect.ImmutableList;
import com.google.protobuf.Timestamp;
import io.spine.server.storage.memory.InMemoryStorageFactory;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

/**
 * An {@code InboxStorage} which does nothing.
 *
 * <p>To be used strictly in a {@linkplain Delivery#direct() direct} delivery mode,
 * which assumes that dispatched signals should skip their corresponding {@code Inbox}es.
 */
final class NoOpInboxStorage extends InboxStorage {

    @MonotonicNonNull
    private static NoOpInboxStorage instance = null;

    private NoOpInboxStorage() {
        super(InMemoryStorageFactory.newInstance(), false);
    }

    /**
     * Returns the singleton instance of {@code NoOpInboxStorage}.
     */
    static synchronized NoOpInboxStorage instance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Always returns {@code Optional.empty()}.
     */
    @Override
    public Optional<InboxMessage> read(InboxMessageId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Always returns an empty page of messages.
     */
    @Override
    public Page<InboxMessage> readAll(ShardIndex index, int pageSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Always returns an empty list of messages.
     */
    @Override
    public ImmutableList<InboxMessage> readAll(ShardIndex index, @Nullable Timestamp sinceWhen, int pageSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Always returns {@code Optional.empty()}.
     */
    @Override
    public Optional<InboxMessage> newestMessageToDeliver(ShardIndex index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Does nothing.
     */
    @Override
    public synchronized void write(InboxMessageId id, InboxMessage message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A page of {@code InboxMessage}s which is always empty.
     */
    private static class EmptyPage implements Page<InboxMessage> {

        @MonotonicNonNull
        private static EmptyPage instance = null;

        private static synchronized EmptyPage instance() {
            if (instance == null) {
                instance = new EmptyPage();
            }
            return instance;
        }

        @Override
        public ImmutableList<InboxMessage> contents() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Optional<Page<InboxMessage>> next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}

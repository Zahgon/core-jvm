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
package io.spine.system.server;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import io.spine.annotation.Internal;
import io.spine.environment.Environment;
import io.spine.environment.Tests;
import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ForkJoinPool;
import static com.google.common.base.Preconditions.checkNotNull;
import static com.google.common.base.Preconditions.checkState;
import static java.util.Objects.hash;

/**
 * A configuration of features of a system context.
 *
 * <p>Users may choose to turn certain system features on or off depending
 * on the required performance.
 */
public final class SystemSettings implements SystemFeatures {

    /**
     * A default executor for parallel posting of system events.
     */
    private static final Executor defaultExecutor = ForkJoinPool.commonPool();

    /**
     * A custom executor for parallel posting of system events.
     */
    @Nullable
    private Executor customExecutor;

    private boolean commandLog;

    private boolean storeEvents;

    private boolean parallelPosting;

    /**
     * Prevents direct instantiation.
     */
    private SystemSettings() {
    }

    /**
     * Obtains the default configuration.
     *
     * <p>By default, the system context:
     * <ol>
     *     <li>Does not store {@link io.spine.system.server.CommandLog CommandLog}.
     *     <li>Does not store system events.
     *     <li>Allows parallel posting of system events in production and disallows in tests.
     * </ol>
     */
    public static SystemSettings defaults() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enables the configured system context to store
     * {@link io.spine.system.server.CommandLog CommandLog}s for domain commands.
     *
     * @return self for method chaining
     * @see #disableCommandLog()
     */
    @CanIgnoreReturnValue
    public SystemSettings enableCommandLog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Disables {@link io.spine.system.server.CommandLog CommandLog}.
     *
     * <p>This is the default setting.
     *
     * @return self for method chaining
     * @see #enableCommandLog()
     */
    @CanIgnoreReturnValue
    public SystemSettings disableCommandLog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configures the system context to store system events.
     *
     * @return self for method chaining
     * @see #forgetEvents()
     */
    @CanIgnoreReturnValue
    public SystemSettings persistEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configures the system context NOT to store system events for better performance.
     *
     * <p>This is the default setting.
     *
     * @return self for method chaining
     * @see #persistEvents()
     */
    @CanIgnoreReturnValue
    public SystemSettings forgetEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configures the system context to post system events in parallel.
     *
     * <p>The events are posted using the {@link ForkJoinPool#commonPool() common pool}.
     *
     * <p>This is the default setting in production environment.
     *
     * @return self for method chaining
     *
     * @see #useCustomPostingExecutor(Executor)
     * @see #disableParallelPosting()
     */
    @CanIgnoreReturnValue
    public SystemSettings enableParallelPosting() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configures the system context NOT to post system events in parallel.
     *
     * <p>Choosing this configuration option may affect performance.
     *
     * <p>This is the default setting in test environment.
     *
     * @return self for method chaining
     * @see #enableParallelPosting()
     */
    @CanIgnoreReturnValue
    public SystemSettings disableParallelPosting() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configures the system context to post system events using the given {@code Executor}.
     *
     * <p>Please note, this setting can be configured only if {@link #postEventsInParallel()} is
     * enabled.
     *
     * @return self for method chaining
     *
     * @see #enableParallelPosting()
     * @see #useDefaultPostingExecutor()
     */
    @CanIgnoreReturnValue
    public SystemSettings useCustomPostingExecutor(Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configures the system context to post system events using
     * the {@link ForkJoinPool#commonPool() common pool}.
     *
     * <p>Please note, this setting can be configured only if parallel posting of events
     * {@linkplain #postEventsInParallel() is enabled}.
     *
     * @return self for method chaining
     *
     * @see #enableParallelPosting()
     * @see #useCustomPostingExecutor(Executor)
     */
    @CanIgnoreReturnValue
    public SystemSettings useDefaultPostingExecutor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Internal
    @Override
    public boolean includeCommandLog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Internal
    @Override
    public boolean includePersistentEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Internal
    @Override
    public boolean postEventsInParallel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Copies these settings into an immutable feature set.
     */
    SystemConfig freeze() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("NonFinalFieldReferenceInEquals")
    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("NonFinalFieldReferencedInHashCode")
    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

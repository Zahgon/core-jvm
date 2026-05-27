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

import com.google.common.collect.ImmutableList;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.inprocess.InProcessChannelBuilder;
import io.spine.annotation.VisibleForTesting;
import io.spine.base.EntityState;
import io.spine.client.grpc.CommandServiceGrpc;
import io.spine.client.grpc.CommandServiceGrpc.CommandServiceBlockingStub;
import io.spine.client.grpc.QueryServiceGrpc;
import io.spine.client.grpc.QueryServiceGrpc.QueryServiceBlockingStub;
import io.spine.core.Ack;
import io.spine.core.Command;
import io.spine.core.TenantId;
import io.spine.core.UserId;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;
import org.jspecify.annotations.Nullable;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import static com.google.common.base.Preconditions.checkNotNull;
import static io.spine.util.Exceptions.illegalStateWithCauseOf;
import static io.spine.util.Preconditions2.checkNotDefaultArg;
import static io.spine.util.Preconditions2.checkNotEmptyOrBlank;
import static java.util.concurrent.TimeUnit.SECONDS;

/**
 * The gRPC-based gateway for backend services such as {@code CommandService},
 * {@code QueryService}, or {@code SubscriptionService}.
 *
 * <p>A connection can be established via {@linkplain #connectTo(String, int) host/port}
 * combination, or via already available {@link #usingChannel(ManagedChannel) ManagedChannel}.
 *
 * <p>Multitenant applications need to specify {@link Builder#forTenant(TenantId) TenantId}
 * for a new client connection. Single-tenant applications do nothing about it.
 *
 * <p>Client requests can be created on behalf of a {@linkplain #asGuest() guest user},
 * if the user is not yet authenticated, and on behalf of the
 * {@linkplain #onBehalfOf(UserId) current user} after the user is authenticated.
 *
 * <p>Please note that Spine client-side library does not define the authentication process.
 * The {@code Client} class simply relies on the fact that {@link UserId} passed to the method
 * {@link #onBehalfOf(UserId)} represents a valid logged-in user, ID of whom the client application
 * got (presumably as field of a {@code UserLoggedIn} event) following due authentication process.
 * The server-side code also needs to make sure that the {@link UserId} matches security
 * constraints of the backend services. Security arrangements is not a part of the Spine client-side
 * library either.
 *
 * <p>Subscriptions to {@linkplain SubscriptionRequest entity states} or
 * {@linkplain EventSubscriptionRequest events} must be {@linkplain #cancel(Subscription)
 * cancelled} when no longer needed to preserve both client-side and backend resources.
 *
 * <p>The client connection must be {@link #close() closed} when the application finishes its work.
 */
public final class Client implements AutoCloseable {

    /**
     * The default port number for a gRCP connection.
     */
    public static final int DEFAULT_CLIENT_SERVICE_PORT = 50051;

    /**
     * The default amount of time to wait when {@linkplain #close() closing} the client.
     */
    public static final Timeout DEFAULT_SHUTDOWN_TIMEOUT = Timeout.of(5, SECONDS);

    /**
     * Default ID for a guest user.
     */
    public static final UserId DEFAULT_GUEST_ID = user("guest");

    /**
     * The ID of the tenant in a multi-tenant application, or {@code null} if single-tenant.
     */
    @Nullable
    private final TenantId tenant;

    /**
     * The ID of a user to be used for performing {@linkplain #asGuest() guest requests}.
     */
    private final UserId guestUser;

    /**
     * The channel for gRPC requests.
     */
    private final ManagedChannel channel;

    /**
     * The amount of time to wait before {@linkplain #close() closing} the client.
     */
    private final Timeout shutdownTimeout;

    /**
     * The stub for communicating with the {@code QueryService}.
     */
    private final QueryServiceBlockingStub queryService;

    /**
     * The stub for communicating with the {@code CommandService}.
     */
    private final CommandServiceBlockingStub commandService;

    /**
     * Active subscriptions maintained by the client.
     */
    private final Subscriptions subscriptions;

    /**
     * The handler for errors that may occur during async. requests initiated by this client.
     */
    @Nullable
    private final ErrorHandler streamingErrorHandler;

    /**
     * The handler for errors returned from server side in response to posted messages.
     */
    @Nullable
    private final ServerErrorHandler serverErrorHandler;

    /**
     * Creates a builder for a client connected to the specified address.
     *
     * <p>The returned builder will create {@code ManagedChannel} with the default configuration.
     * For a channel with custom configuration please use {@link #usingChannel(ManagedChannel)}.
     *
     * @see #usingChannel(ManagedChannel)
     * @see #inProcess(String)
     */
    public static Builder connectTo(String host, int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a builder for a client which will use the passed channel for the communication
     * with the backend services.
     *
     * <p>Use this method when a channel with custom configuration is needed for your client
     * application.
     *
     * @see #connectTo(String, int)
     * @see #inProcess(String)
     * @see ManagedChannel
     */
    public static Builder usingChannel(ManagedChannel channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a builder for the client which will be connected to the in-process
     * server with the given name.
     *
     * <p>The client is fully-featured, high performance, and is useful in testing.
     *
     * @see #connectTo(String, int)
     * @see #usingChannel(ManagedChannel)
     */
    public static Builder inProcess(String serverName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a new client which uses the passed channel for communications
     * with the backend services.
     */
    private Client(Builder builder) {
        this.tenant = builder.tenant;
        this.guestUser = builder.guestUser;
        this.channel = checkNotNull(builder.channel);
        this.shutdownTimeout = checkNotNull(builder.shutdownTimeout);
        this.commandService = CommandServiceGrpc.newBlockingStub(channel);
        this.queryService = QueryServiceGrpc.newBlockingStub(channel);
        this.streamingErrorHandler = builder.streamingErrorHandler;
        this.serverErrorHandler = builder.serverErrorHandler;
        this.subscriptions = new Subscriptions(channel, streamingErrorHandler, serverErrorHandler);
    }

    /**
     * Obtains the tenant of this client connection in a multi-tenant application,
     * and empty {@code Optional} in a single-tenant one.
     *
     * @see Builder#forTenant(TenantId)
     */
    public Optional<TenantId> tenant() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Closes the client by shutting down the gRPC connection.
     *
     * <p>Subscriptions created by this client which were not cancelled
     * {@linkplain #cancel(Subscription) directly} will be cancelled.
     *
     * @see #isOpen()
     */
    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Same as {@link #close()}.
     */
    public void shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verifies if the client connection is open.
     *
     * @see #close()
     */
    public boolean isOpen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a builder for requests on behalf of the passed user.
     *
     * @see #asGuest()
     */
    public ClientRequest onBehalfOf(UserId user) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a builder for posting guest requests.
     *
     * @see #onBehalfOf(UserId)
     */
    public ClientRequest asGuest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Requests cancellation of the passed subscription.
     *
     * @see ClientRequest#subscribeTo(Class)
     * @see ClientRequest#subscribeToEvent(Class)
     * @deprecated please call {@link Subscriptions#cancel(Subscription)}
     */
    // Make this method package-access during next deprecation cycle.
    @Deprecated
    public void cancel(Subscription s) {
        subscriptions.cancel(s);
    }

    @VisibleForTesting
    ManagedChannel channel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    Timeout shutdownTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains subscriptions created by this client.
     */
    public Subscriptions subscriptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a new request factory for the requests to be sent on behalf of the passed user.
     */
    ActorRequestFactory requestOf(UserId user) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Posts the command to the {@code CommandService}.
     */
    Ack post(Command c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Queries the read-side with the specified query.
     */
    <S extends EntityState<?>> ImmutableList<S> read(Query query, Class<S> stateType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static UserId user(String value) {
        checkNotEmptyOrBlank(value);
        return UserId.newBuilder().setValue(value).build();
    }

    /**
     * The builder for the client.
     */
    public static final class Builder {

        /**
         * The channel to be used in the client.
         *
         * <p>If not set directly, the channel will be created using the assigned
         * host and port values.
         */
        private ManagedChannel channel;

        /**
         * The address of the host which will be used for creating an instance
         * of {@code ManagedChannel}.
         *
         * <p>This field is {@code null} if the builder is created using already made
         * {@code ManagedChannel}.
         */
        @MonotonicNonNull
        private String host;

        private int port;

        @MonotonicNonNull
        private Timeout shutdownTimeout;

        /**
         * The ID of the tenant in a multi-tenant application.
         *
         * <p>Is {@code null} in single-tenant applications.
         */
        @Nullable
        private TenantId tenant;

        /**
         * The ID of the user for performing requests on behalf of a non-logged in user.
         */
        private UserId guestUser = DEFAULT_GUEST_ID;

        @Nullable
        private ErrorHandler streamingErrorHandler;

        @Nullable
        private ServerErrorHandler serverErrorHandler;

        private Builder(ManagedChannel channel) {
            this.channel = checkNotNull(channel);
        }

        private Builder(String host, int port) {
            this.host = host;
            this.port = port;
        }

        private Builder(String processServerName) {
            this(inprocessChannel(processServerName));
        }

        private static ManagedChannel inprocessChannel(String serverName) {
            var result = InProcessChannelBuilder.forName(serverName).directExecutor().build();
            return result;
        }

        private static ManagedChannel createChannel(String host, int port) {
            var result = ManagedChannelBuilder.forAddress(host, port).build();
            return result;
        }

        /**
         * Assigns the tenant for the client connection to be built.
         *
         * <p>This method should be called only in multi-tenant applications.
         *
         * @param tenant
         *          a non-null and non-default ID of the tenant
         */
        @CanIgnoreReturnValue
        public Builder forTenant(TenantId tenant) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Assigns the ID of the user for performing requests on behalf of non-logged in user.
         *
         * <p>If is not set directly, the value {@code "guest"} will be used.
         *
         * @param guestUser
         *         non-null and non-default value
         */
        @CanIgnoreReturnValue
        public Builder withGuestId(UserId guestUser) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Assigns the ID of the user for performing requests on behalf of non-logged in user.
         *
         * <p>If the not set directly, the value {@code "guest"} will be used.
         *
         * @param guestUser
         *         non-null and not empty or a blank value
         */
        @CanIgnoreReturnValue
        public Builder withGuestId(String guestUser) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the timeout for the {@linkplain Client#close() shutdown operation} of the client.
         *
         * <p>If not specified directly, {@link Client#DEFAULT_SHUTDOWN_TIMEOUT} will be used.
         *
         * @deprecated Use {@link #shutdownTimeout(long, TimeUnit)} instead.
         */
        @Deprecated
        @CanIgnoreReturnValue
        public Builder shutdownTimout(long timeout, TimeUnit timeUnit) {
            checkNotNull(timeUnit);
            this.shutdownTimeout = Timeout.of(timeout, timeUnit);
            return this;
        }

        /**
         * Sets the timeout for the {@linkplain Client#close() shutdown operation} of the client.
         *
         * <p>If not specified directly, {@link Client#DEFAULT_SHUTDOWN_TIMEOUT} will be used.
         */
        @CanIgnoreReturnValue
        public Builder shutdownTimeout(long timeout, TimeUnit timeUnit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Assigns a default handler for streaming errors for the asynchronous requests
         * initiated by the client.
         */
        @CanIgnoreReturnValue
        public Builder onStreamingError(ErrorHandler handler) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Assigns a default handler for an error occurred on the server-side (such as
         * validation error) in response to a message posted by the client.
         */
        @CanIgnoreReturnValue
        public Builder onServerError(ServerErrorHandler handler) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Creates a new instance of the client.
         */
        public Client build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @VisibleForTesting
        @Nullable
        String host() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @VisibleForTesting
        int port() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @VisibleForTesting
        @Nullable
        ManagedChannel channel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}

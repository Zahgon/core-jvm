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
package io.spine.server;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.FormatMethod;
import com.google.errorprone.annotations.FormatString;
import io.grpc.BindableService;
import io.grpc.Server;
import io.grpc.ServerBuilder;
import io.grpc.ServerServiceDefinition;
import io.grpc.inprocess.InProcessServerBuilder;
import io.spine.annotation.Experimental;
import io.spine.annotation.VisibleForTesting;
import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Function;
import static com.google.common.base.Preconditions.checkNotNull;
import static com.google.common.base.Preconditions.checkState;
import static io.spine.server.GrpcContainer.ConfigureServer.doNothing;
import static java.lang.String.format;
import static java.util.Objects.requireNonNull;

/**
 * Wrapping container for gRPC server.
 *
 * <p>Maintains and deploys several of gRPC services within a single server.
 *
 * <p>Uses {@link ServerServiceDefinition}s of each service.
 */
@SuppressWarnings("ClassWithTooManyMethods")
public final class /* Extensive configuration. */
GrpcContainer {

    private static final String SERVER_NOT_STARTED_MSG = "gRPC server was not started or is shut down already.";

    /**
     * The port at which the container is exposed.
     *
     * <p>Is {@code null} if the container is exposed in the in-process mode with a server name.
     */
    @Nullable
    private final Integer port;

    @Nullable
    private final String serverName;

    private final ImmutableSet<ServerServiceDefinition> services;

    @Nullable
    private Server grpcServer;

    @VisibleForTesting
    @Nullable
    private Server injectedServer;

    private final ConfigureServer configureServer;

    /**
     * Initiates creating a container exposed at the given port.
     */
    public static Builder atPort(int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Initiates creating an in-process container exposed with the given server name.
     *
     * <p>The container in fully-featured, high performance, and is useful in testing.
     */
    public static Builder inProcess(String serverName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private GrpcContainer(Builder builder) {
        this.port = builder.hasPort() ? builder.getPort() : null;
        this.serverName = builder.hasServerName() ? builder.getServerName() : null;
        this.services = builder.services();
        this.configureServer = builder.configureServer == null ? doNothing() : builder.configureServer;
    }

    /**
     * Checks whether the port has been configured.
     *
     * @return {@code true} if the port was set, {@code false} otherwise
     */
    public boolean hasPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains the port at which the container is exposed.
     *
     * @return the port
     * @throws NullPointerException if the port was not set (in-process container)
     */
    public int getPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains the port at which the container is exposed, or empty {@code Optional} if this
     * is an in-process container.
     *
     * @deprecated Use {@link #getPort()} and {@link #hasPort()} instead.
     * @see #serverName()
     */
    @Deprecated
    public Optional<Integer> port() {
        return Optional.ofNullable(port);
    }

    /**
     * Checks whether the server name has been configured.
     *
     * @return {@code true} if the server name was set, {@code false} otherwise
     */
    public boolean hasServerName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains the name of the in-process server.
     *
     * @return the server name
     * @throws NullPointerException if the server name was not set (port-based container)
     */
    public String getServerName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains the name of the in-process server, or empty {@code Optinal} if the container is
     * exposed at a port.
     *
     * @deprecated Use {@link #getServerName()} and {@link #hasServerName()} instead.
     * @see #port()
     */
    @Deprecated
    public Optional<String> serverName() {
        return Optional.ofNullable(serverName);
    }

    /**
     * Starts the service.
     *
     * <p>A gRPC-default executor is used for the server routines:
     *
     * <ul>
     *     <li>for an in-process gRPC server, a {@linkplain ServerBuilder#directExecutor()
     *     direct executor} is used;
     *     <li>for a server exposed at a port, a shared cached thread pool is used.
     * </ul>
     *
     * <p>See the {@link ServerBuilder} Javadocs corresponding to the current gRPC version
     * for more details.
     *
     * @throws IOException
     *         if unable to bind
     */
    public void start() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Starts the service on top of the given {@code Executor}.
     *
     * @param executor
     *         an executor to use for gRPC server
     * @throws IOException
     *         if unable to bind
     */
    public void start(Executor executor) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void checkNotStarted() {
        checkState(grpcServer == null, "gRPC server is started already.");
    }

    /**
     * Returns {@code true} if the server is shut down or was not started at all,
     * {@code false} otherwise.
     *
     * @see GrpcContainer#shutdown()
     */
    public boolean isShutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Initiates an orderly shutdown in which existing calls continue but new calls are rejected.
     */
    public void shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Initiates a forceful shutdown in which preexisting and new calls are rejected.
     *
     * <p>The method returns when the service becomes terminated.
     * The most common usage scenario for this method is clean-up in unit tests
     * (e.g. {@literal @}{@code AfterEach} in JUnit5) that involve gRPC communications.
     */
    @VisibleForTesting
    public void shutdownNowAndWait() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Waits for the service to become terminated.
     */
    public void awaitTermination() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if the given gRPC service is scheduled for the deployment in this container.
     *
     * <p>Note that the given gRPC service will become available to the clients,
     * once the gRPC container is started.
     *
     * <p>To find out whether the service is already available for calls,
     * use {@link #isLive(BindableService)} method.
     *
     * @param service
     *         the gRPC service to check
     * @return {@code true}, if the given gRPC service for deployment and {@code false} otherwise
     */
    public boolean isScheduledForDeployment(BindableService service) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if the given gRPC service has actually been deployed and is available for interaction
     * within this container.
     *
     * <p>Returns {@code true} if and only if
     * <p>  a. the service has been previously scheduled for the deployment,
     * <p>  b. the container has been started.
     *
     * @param service
     *         the gRPC service
     * @return {@code true}, if the service is available for interaction within this container and
     *         {@code false} otherwise
     */
    public boolean isLive(BindableService service) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Makes the JVM shut down the service when it is shutting down itself.
     *
     * <p>Call this method when running the service in a separate JVM.
     */
    public void addShutdownHook() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a gRPC server which uses a specified executor.
     *
     * <p>If {@code null} is passed, a default behavior of the gRPC {@link ServerBuilder}
     * is applied.
     *
     * @param executor
     *         executor to use for the gRPC server
     */
    private Server createGrpcServer(@Nullable Executor executor) {
        if (injectedServer != null) {
            return injectedServer;
        }
        var builder = createServerBuilder(executor);
        for (var service : services) {
            builder.addService(service);
        }
        builder = configureServer.apply(builder);
        return builder.build();
    }

    /**
     * Creates a builder of the gRPC server with the provided executor.
     *
     * <p>If {@code null} is passed, a default behavior of the gRPC {@link ServerBuilder}
     * is applied.
     *
     * @param executor
     *         executor to configure for the created builder
     */
    private ServerBuilder<?> createServerBuilder(@Nullable Executor executor) {
        var serverNameGiven = serverName != null;
        @Nullable
        Integer port = serverNameGiven ? null : requireNonNull(this.port);
        var result = serverNameGiven ? inProcessBuilder(serverName, executor) : builderAtPort(requireNonNull(port), executor);
        return result;
    }

    private static ServerBuilder<?> inProcessBuilder(String name, @Nullable Executor executor) {
        var builder = InProcessServerBuilder.forName(name);
        builder = executor == null ? builder.directExecutor() : builder.executor(executor);
        return builder;
    }

    private static ServerBuilder<?> builderAtPort(Integer port, @Nullable Executor executor) {
        var builder = ServerBuilder.forPort(port);
        builder = executor == null ? builder : builder.executor(executor);
        return builder;
    }

    /**
     * Injects a server to this container.
     *
     * <p>All calls to {@link #createGrpcServer(Executor)} will resolve to the given server
     * instance. The server instance is used as-is, no other
     * {@linkplain Builder#withServer(ConfigureServer) configuration methods}
     * have any effect on it.
     *
     * <p>A test-only method.
     */
    @VisibleForTesting
    public void injectServer(Server server) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    Runnable shutdownCallback() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    @Nullable
    Server grpcServer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Shuts down the container printing the status to {@code System.err}.
     *
     * <p>Stderr is used since the logger may have been reset already by its JVM shutdown hook.
     */
    // see Javadoc
    @SuppressWarnings({ "UseOfSystemOutOrSystemErr", "CatchAndPrintStackTrace" })
    final class ShutdownCallback implements Runnable {

        private final String containerClass = GrpcContainer.class.getName();

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @FormatMethod
        private void println(@FormatString String msgFormat, Object... arg) {
            var msg = format(msgFormat, arg);
            System.err.println(msg);
        }
    }

    /**
     * The builder for {@code GrpcContainer} allows to define a port and services exposed
     * by the container.
     */
    public static final class Builder extends ConnectionBuilder {

        private final Set<ServerServiceDefinition> services = Sets.newHashSet();

        @Nullable
        private ConfigureServer configureServer;

        private Builder(@Nullable Integer port, @Nullable String serverName) {
            super(port, serverName);
        }

        /**
         * Adds a gRPC service to deploy within the container being built.
         *
         * @return this instance of {@code Builder}, for call chaining
         */
        @CanIgnoreReturnValue
        public Builder addService(BindableService service) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Removes the {@linkplain #addService(BindableService) previously added}
         * gRPC service.
         *
         * <p>If the service under the given definition was not added previously,
         * this method does nothing.
         *
         * @return this instance of {@code Builder}, for call chaining
         */
        @CanIgnoreReturnValue
        public Builder removeService(ServerServiceDefinition service) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Obtains the services already added to the builder.
         */
        public ImmutableSet<ServerServiceDefinition> services() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets an additional configuration action for the gRPC {@link Server} instance,
         * created for this {@code GrpcContainer} to run on top of. This configuration is applied
         * right before the {@linkplain #start() server is started}.
         *
         * <p>Allows the direct access to gRPC {@link ServerBuilder}'s API.
         *
         * <p>Please note this API is experimental.
         *
         * @return this instance of {@code Builder}, for call chaining
         * @see ConfigureServer
         */
        @Experimental
        @CanIgnoreReturnValue
        public Builder withServer(ConfigureServer action) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GrpcContainer build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Allows to configure the gRPC's {@link Server} instance,
     * on top of which this {@code GrpcContainer} will operate.
     *
     * <p>It is expected that the obtained builder of gRPC server is used to perform
     * some fine-grained tuning of its features. The same instance of {@link ServerBuilder}
     * should be returned.
     *
     * <p>Example.
     *
     * <pre>
     *
     * val container =
     *     GrpcContainer.atPort(1654)
     * {@literal                 .withServer((server) -> server.maxInboundMessageSize(16_000_000)) }
     *                  // ...
     *                  .build();
     *
     * </pre>
     *
     * <p>Please note this interface is a part of experimental API.
     *
     * @see Builder#withServer(ConfigureServer)
     */
    @Experimental
    @FunctionalInterface
    public interface ConfigureServer extends Function<ServerBuilder<?>, ServerBuilder<?>> {

        /**
         * Returns an instance which does nothing and returns the same {@code ServerBuilder}.
         */
        static ConfigureServer doNothing() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}

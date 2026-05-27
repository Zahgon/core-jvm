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

import io.grpc.BindableService;
import io.grpc.stub.StreamObserver;
import io.spine.base.Error;
import io.spine.base.Errors;
import io.spine.client.grpc.CommandServiceGrpc;
import io.spine.core.Ack;
import io.spine.core.Command;
import io.spine.logging.WithLogging;
import io.spine.server.commandbus.UnsupportedCommandException;
import io.spine.server.type.CommandClass;
import io.spine.type.MessageClass;
import io.spine.type.TypeUrl;
import io.spine.type.UnpublishedLanguageException;
import org.jspecify.annotations.Nullable;
import static com.google.common.base.Preconditions.checkNotNull;
import static com.google.common.collect.ImmutableSet.toImmutableSet;
import static io.spine.server.bus.MessageIdExtensions.causedError;
import static java.lang.String.format;

/**
 * The {@code CommandService} provides a synchronous way to post commands
 * to the application backend.
 *
 * <p>This class is an implementation of a corresponding gRPC service.
 * Hence, the public API of this class is dictated by
 * the {@linkplain CommandServiceGrpc generated code}.
 *
 * <p>Commands are sent to the application backend by an instance
 * of the {@linkplain io.spine.client.Client Client} class.
 */
public final class CommandService extends CommandServiceGrpc.CommandServiceImplBase implements WithLogging {

    private final CommandServiceImpl impl;

    /**
     * Creates a new instance using the given {@link TypeDictionary}.
     */
    // Safe, injected at the end of the ctor.
    @SuppressWarnings("ThisEscapedInObjectConstruction")
    private CommandService(TypeDictionary types) {
        super();
        this.impl = new CommandServiceImpl(this, types);
    }

    /**
     * Creates a new builder for the service.
     */
    public static Builder newBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a service with the single given Bounded Context.
     *
     * @see #newBuilder()
     */
    public static CommandService withSingle(BoundedContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Posts the command to {@code CommandBus}.
     *
     * @param command
     *         The command to post
     * @param observer
     *         The observer for the acknowledgement for the command.
     */
    @Override
    public void post(Command command, StreamObserver<Ack> observer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class CommandServiceImpl extends ServiceDelegate<Command, Ack> {

        private CommandServiceImpl(BindableService service, TypeDictionary types) {
            super(service, types);
        }

        @Override
        protected TypeUrl enclosedMessageType(Command request) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected void serve(BoundedContext context, Command cmd, StreamObserver<Ack> observer, @Nullable Object params) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected void handleInternal(Command cmd, StreamObserver<Ack> observer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Since a command can be handled by only one bounded context, responds
         * with the acknowledgement containing {@link UnsupportedCommandException}.
         */
        @Override
        protected void serveNoContext(Command cmd, StreamObserver<Ack> observer, @Nullable Object params) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static void respondWithError(Command cmd, Error err, StreamObserver<Ack> observer) {
            var id = cmd.getId();
            var response = causedError(id, err);
            observer.onNext(response);
            observer.onCompleted();
        }
    }

    /**
     * The builder for a {@code CommandService}.
     */
    public static class Builder extends AbstractServiceBuilder<CommandService, Builder> {

        /**
         * Builds a new {@link CommandService}.
         */
        @Override
        public CommandService build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}

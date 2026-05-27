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
package io.spine.server.procman;

import com.google.common.collect.ImmutableSet;
import com.google.errorprone.annotations.OverridingMethodsMustInvokeSuper;
import io.spine.annotation.Internal;
import io.spine.annotation.VisibleForTesting;
import io.spine.base.ProcessManagerState;
import io.spine.core.Command;
import io.spine.server.BoundedContext;
import io.spine.server.ServerEnvironment;
import io.spine.server.commandbus.CommandBus;
import io.spine.server.commandbus.CommandDispatcherDelegate;
import io.spine.server.commandbus.DelegatingCommandDispatcher;
import io.spine.server.delivery.BatchDeliveryListener;
import io.spine.server.delivery.Inbox;
import io.spine.server.delivery.InboxLabel;
import io.spine.server.dispatch.DispatchOutcome;
import io.spine.server.entity.EntityLifecycleMonitor;
import io.spine.server.entity.EntityRecord;
import io.spine.server.entity.EventDispatchingRepository;
import io.spine.server.entity.EventProducingRepository;
import io.spine.server.entity.RepositoryCache;
import io.spine.server.entity.TransactionListener;
import io.spine.server.event.EventBus;
import io.spine.server.procman.model.ProcessManagerClass;
import io.spine.server.route.CommandRouting;
import io.spine.server.route.EventRoute;
import io.spine.server.route.EventRouting;
import io.spine.server.route.setup.CommandRoutingSetup;
import io.spine.server.type.CommandClass;
import io.spine.server.type.CommandEnvelope;
import io.spine.server.type.EventClass;
import io.spine.server.type.EventEnvelope;
import io.spine.server.type.SignalEnvelope;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;
import java.util.Collection;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import static com.google.common.base.Preconditions.checkNotNull;
import static com.google.common.base.Suppliers.memoize;
import static io.spine.grpc.StreamObservers.noOpObserver;
import static io.spine.option.EntityOption.Kind.PROCESS_MANAGER;
import static io.spine.server.dispatch.DispatchOutcomes.maybeSentToInbox;
import static io.spine.server.dispatch.DispatchOutcomes.sentToInbox;
import static io.spine.server.procman.model.ProcessManagerClass.asProcessManagerClass;
import static io.spine.server.tenant.TenantAwareRunner.with;
import static io.spine.util.Exceptions.newIllegalStateException;

/**
 * The abstract base for Process Managers repositories.
 *
 * @param <I>
 *         the type of IDs of process managers
 * @param <P>
 *         the type of process managers
 * @param <S>
 *         the type of process manager state messages
 * @see ProcessManager
 */
public abstract class ProcessManagerRepository<I, P extends ProcessManager<I, S, ?>, S extends ProcessManagerState<I>> extends EventDispatchingRepository<I, P, S> implements CommandDispatcherDelegate, EventProducingRepository {

    /**
     * The command routing schema used by this repository.
     */
    private final Supplier<CommandRouting<I>> commandRouting;

    /**
     * The {@link Inbox} for the messages, which are sent to the instances managed by this
     * repository.
     */
    @MonotonicNonNull
    private Inbox<I> inbox;

    @MonotonicNonNull
    private RepositoryCache<I, P> cache;

    protected ProcessManagerRepository() {
        super();
        this.commandRouting = memoize(() -> CommandRouting.newInstance(idClass()));
    }

    /**
     * Obtains class information of process managers managed by this repository.
     */
    private ProcessManagerClass<P> processManagerClass() {
        return (ProcessManagerClass<P>) entityModelClass();
    }

    @Internal
    @Override
    protected final ProcessManagerClass<P> toModelClass(Class<P> cls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>Customizes event routing to use first message field.
     *
     * <p>Registers with the {@code CommandBus} for dispatching commands
     * (via {@linkplain DelegatingCommandDispatcher delegating dispatcher}).
     *
     * <p>Registers with the {@code IntegrationBroker} for dispatching external events and
     * rejections.
     *
     * <p>Ensures there is at least one handler method declared by the class of the managed
     * process manager:
     *
     * <ul>
     *     <li>command handler methods;
     *     <li>domestic or external event reactor methods;
     *     <li>domestic or external rejection reactor methods;
     *     <li>commanding method.
     * </ul>
     *
     * <p>Throws an {@code IllegalStateException} otherwise.
     *
     * @param context
     *         the Bounded Context of this repository
     * @throws IllegalStateException
     *         if the Process Manager class of this repository does not declare message
     *         handling methods
     */
    @Override
    @OverridingMethodsMustInvokeSuper
    public void registerWith(BoundedContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void doSetupCommandRouting() {
        var cmdRouting = commandRouting();
        var entityClass = entityClass();
        CommandRoutingSetup.apply(entityClass, cmdRouting);
        setupCommandRouting(cmdRouting);
    }

    @Override
    public final EventBus eventBus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void initCache(boolean multitenant) {
        cache = new RepositoryCache<>(multitenant, this::doFindOrCreate, this::doStore);
    }

    /**
     * Initializes the {@code Inbox}.
     */
    private void initInbox() {
        var delivery = ServerEnvironment.instance().delivery();
        inbox = delivery.<I>newInbox(entityStateType()).withBatchListener(new BatchDeliveryListener<>() {

            @Override
            public void onStart(I id) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onEnd(I id) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }).addEventEndpoint(InboxLabel.REACT_UPON_EVENT, e -> PmEventEndpoint.of(this, e)).addCommandEndpoint(InboxLabel.HANDLE_COMMAND, c -> PmCommandEndpoint.of(this, c)).build();
    }

    private Inbox<I> inbox() {
        return checkNotNull(inbox);
    }

    /**
     * Replaces default routing with the one that takes the target ID from the first field
     * of an event message.
     *
     * @param routing
     *         the routing to customize
     */
    @Override
    @OverridingMethodsMustInvokeSuper
    protected void setupEventRouting(EventRouting<I> routing) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A callback for derived classes to customize routing schema for commands.
     *
     * <p>Default routing returns the value of the first field of a command message.
     *
     * @param routing
     *         the routing schema to customize
     */
    // See Javadoc
    @SuppressWarnings("NoopMethodInAbstractClass")
    protected void setupCommandRouting(CommandRouting<I> routing) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Ensures the process manager class handles at least one type of messages.
     */
    private void checkNotDeaf() {
        if (!dispatchesCommands() && !dispatchesEvents()) {
            throw newIllegalStateException("Process managers of the repository `%s` have no command handlers, " + "and do not react to any events.", this);
        }
    }

    /**
     * Obtains a set of event classes to which process managers of this repository react.
     *
     * @return a set of event classes or empty set if process managers do not react to
     *         domestic events
     */
    @Override
    public final ImmutableSet<EventClass> messageClasses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains classes of domestic events to which the process managers managed by this repository
     * react.
     *
     * @return a set of event classes or an empty set if process managers do not react to
     *         domestic events
     */
    @Override
    public final ImmutableSet<EventClass> domesticEventClasses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains classes of external events to which the process managers managed by this repository
     * react.
     *
     * @return a set of event classes or an empty set if process managers do not react to
     *         external events
     */
    @Override
    public final ImmutableSet<EventClass> externalEventClasses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains a set of classes of commands handled by process managers of this repository.
     *
     * @return a set of command classes or empty set if process managers do not handle commands
     */
    @Override
    public final ImmutableSet<CommandClass> commandClasses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains command routing schema used by this repository.
     */
    private CommandRouting<I> commandRouting() {
        return commandRouting.get();
    }

    @Override
    public ImmutableSet<EventClass> outgoingEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Dispatches the command to a corresponding process manager.
     *
     * <p>If there is no stored process manager with such an ID,
     * a new process manager is created and stored after it handles the passed command.
     *
     * @param command
     *         a request to dispatch
     */
    @Override
    public final DispatchOutcome dispatchCommand(CommandEnvelope command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Optional<I> route(CommandEnvelope cmd) {
        var target = route(commandRouting(), cmd);
        target.ifPresent(id -> onCommandTargetSet(id, cmd));
        return target;
    }

    private void onCommandTargetSet(I id, CommandEnvelope cmd) {
        var lifecycle = lifecycleOf(id);
        var commandId = cmd.id();
        with(cmd.tenantId()).run(() -> lifecycle.onTargetAssignedToCommand(commandId));
    }

    @Internal
    @Override
    protected final void onRoutingFailed(SignalEnvelope<?, ?, ?> envelope, Throwable cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean canDispatch(EventEnvelope envelope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>Sends the given event to the {@code Inbox}es of respective entities.
     */
    @Override
    protected final DispatchOutcome dispatchTo(Set<I> ids, EventEnvelope event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // to avoid massive generic-related issues.
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @VisibleForTesting
    protected PmTransaction<?, ?, ?> beginTransactionFor(P manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Posts passed commands to {@link CommandBus}.
     */
    final void postCommands(Collection<Command> commands) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and {@linkplain #configure(ProcessManager) configures} an instance of
     * the process manager by the passed record.
     */
    @Override
    protected final P toEntity(EntityRecord record) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @OverridingMethodsMustInvokeSuper
    @Override
    public P create(I id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A callback method for configuring a recently created {@code ProcessManager} instance
     * before it is returned by the repository as the result of creating a new process manager
     * instance or finding existing one.
     *
     * <p>Default implementation attaches the process manager to the bounded context,
     * so that it can perform querying. Overriding repositories may use this method for
     * injecting other dependencies that process managers need to have.
     *
     * @param processManager
     *         the process manager to configure
     */
    @OverridingMethodsMustInvokeSuper
    protected void configure(@SuppressWarnings("unused") P processManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>Overrides to expose the method to the package.
     */
    @Override
    protected final P findOrCreate(I id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private P doFindOrCreate(I id) {
        return super.findOrCreate(id);
    }

    @Override
    public final void store(P entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void doStore(P entity) {
        super.store(entity);
    }

    @OverridingMethodsMustInvokeSuper
    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

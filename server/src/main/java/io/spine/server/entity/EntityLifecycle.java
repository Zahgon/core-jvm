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

import com.google.common.collect.ImmutableList;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import io.spine.annotation.Internal;
import io.spine.annotation.VisibleForTesting;
import io.spine.base.Error;
import io.spine.base.EventMessage;
import io.spine.base.Identifier;
import io.spine.client.EntityId;
import io.spine.core.Command;
import io.spine.core.CommandId;
import io.spine.core.CommandValidationError;
import io.spine.core.Event;
import io.spine.core.EventId;
import io.spine.core.EventValidationError;
import io.spine.core.MessageId;
import io.spine.core.Origin;
import io.spine.core.Version;
import io.spine.option.EntityOption;
import io.spine.server.Identity;
import io.spine.server.delivery.CatchUpId;
import io.spine.server.delivery.event.EntityPreparedForCatchUp;
import io.spine.server.dispatch.BatchDispatchOutcome;
import io.spine.server.entity.model.EntityClass;
import io.spine.server.type.CommandEnvelope;
import io.spine.server.type.EventEnvelope;
import io.spine.server.type.SignalEnvelope;
import io.spine.system.server.AggregateHistoryCorrupted;
import io.spine.system.server.CannotDispatchDuplicateCommand;
import io.spine.system.server.CannotDispatchDuplicateEvent;
import io.spine.system.server.CommandTarget;
import io.spine.system.server.ConstraintViolated;
import io.spine.system.server.EntityTypeName;
import io.spine.system.server.HandlerFailedUnexpectedly;
import io.spine.system.server.SystemWriteSide;
import io.spine.system.server.event.CommandDispatchedToHandler;
import io.spine.system.server.event.CommandHandled;
import io.spine.system.server.event.CommandRejected;
import io.spine.system.server.event.EntityArchived;
import io.spine.system.server.event.EntityCreated;
import io.spine.system.server.event.EntityDeleted;
import io.spine.system.server.event.EntityRestored;
import io.spine.system.server.event.EntityStateChanged;
import io.spine.system.server.event.EntityUnarchived;
import io.spine.system.server.event.EventDispatchedToReactor;
import io.spine.system.server.event.EventDispatchedToSubscriber;
import io.spine.system.server.event.EventImported;
import io.spine.system.server.event.MigrationApplied;
import io.spine.system.server.event.TargetAssignedToCommand;
import io.spine.type.TypeUrl;
import io.spine.validation.ValidationError;
import java.util.Collection;
import java.util.Optional;
import java.util.Set;
import static com.google.common.base.Preconditions.checkNotNull;
import static com.google.common.base.Preconditions.checkState;
import static io.spine.base.Time.currentTime;
import static io.spine.core.CommandValidationError.DUPLICATE_COMMAND_VALUE;
import static io.spine.core.EventValidationError.DUPLICATE_EVENT_VALUE;
import static io.spine.server.entity.EventFilter.allowAll;

/**
 * The lifecycle callbacks of an {@link Entity}.
 *
 * <p>On each call, posts from zero to several system commands. See the individual method
 * descriptions for more info about the posted commands.
 *
 * <p>An instance of {@code EntityLifecycle} is associated with a single instance of entity.
 *
 * @see Repository#lifecycleOf(Object) Repository.lifecycleOf(I)
 */
@Internal
@SuppressWarnings("ClassWithTooManyMethods")
public class // Posts system messages in multiple cases.
EntityLifecycle {

    /**
     * The {@link SystemWriteSide} which the system messages are posted into.
     */
    private final SystemWriteSide systemWriteSide;

    /**
     * The {@link EventFilter} applied to system events before posting.
     */
    private final EventFilter eventFilter;

    /**
     * The message ID of the associated {@link Entity} state.
     */
    private final MessageId entityId;

    private final EntityTypeName typeName;

    /**
     * Creates a new instance.
     *
     * <p>Use this constructor for test purposes <b>only</b>.
     *
     * @see EntityLifecycle.Builder
     */
    @VisibleForTesting
    protected EntityLifecycle(Object entityId, TypeUrl entityType, SystemWriteSide writeSide, EventFilter eventFilter, EntityTypeName typeName) {
        this.systemWriteSide = checkNotNull(writeSide);
        this.eventFilter = checkNotNull(eventFilter);
        this.typeName = checkNotNull(typeName);
        this.entityId = Identity.ofEntity(entityId, entityType);
    }

    private EntityLifecycle(Builder builder) {
        this(builder.entityId, builder.entityType.stateTypeUrl(), builder.writeSide, builder.eventFilter, builder.entityType.typeName());
    }

    /**
     * Posts the {@link EntityCreated} system event.
     *
     * @param entityKind
     *         the kind of the created entity
     */
    public final void onEntityCreated(EntityOption.Kind entityKind) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Posts the {@link TargetAssignedToCommand}
     * system command.
     *
     * @param commandId
     *         the ID of the command which should be handled by the entity
     */
    public final void onTargetAssignedToCommand(CommandId commandId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Posts the {@link io.spine.system.server.event.CommandDispatchedToHandler} system command.
     *
     * @param command
     *         the dispatched command
     */
    public final void onDispatchCommand(Command command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Posts the {@link CommandHandled} system event.
     *
     * @param command
     *         the handled command
     */
    public final void onCommandHandled(Command command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Posts the {@link CommandRejected} system event.
     *
     * @param commandId
     *         the ID of the rejected command
     * @param rejection
     *         the rejection event
     */
    public final void onCommandRejected(CommandId commandId, Event rejection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Posts the {@link EventDispatchedToSubscriber} system event.
     *
     * @param event
     *         the dispatched event
     */
    public final void onDispatchEventToSubscriber(Event event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void onEventImported(Event event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Posts the {@link EventDispatchedToReactor} system event.
     *
     * @param event
     *         the dispatched event
     */
    public final void onDispatchEventToReactor(Event event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Posts the {@link EntityStateChanged} system event and the events related to
     * the lifecycle flags.
     *
     * <p>Only the actual changes in the entity attributes result into system events.
     * If the previous and new values are equal, then no events are posted.
     *
     * @param change
     *         the change in the entity state and attributes
     * @param messageIds
     *         the IDs of the messages which caused the {@code change}; typically,
     *         {@link EventId EventId}s or {@link CommandId}s
     */
    public final void onStateChanged(EntityRecordChange change, Set<? extends MessageId> messageIds, Origin origin) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Posts the {@link EntityDeleted} event signaling that the entity record was removed from the
     * storage.
     *
     * @param signalIds
     *         the IDs of handled messages that caused the deletion
     */
    public final void onRemovedFromStorage(Iterable<MessageId> signalIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Posts the {@link MigrationApplied} event.
     *
     * @return the event or an empty {@code Optional} if the posting was blocked by the
     *         {@link #eventFilter}
     */
    public final Optional<Event> onMigrationApplied() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Posts the {@link ConstraintViolated} system event.
     *
     * @param lastMessage
     *         the last message handled by the entity
     * @param root
     *         the root message of the message chain which led to the violation
     * @param error
     *         the description of violation
     * @param version
     *         the version of the invalid entity
     */
    public final void onInvalidEntity(MessageId lastMessage, MessageId root, ValidationError error, Version version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Posts a diagnostic event on a dispatching error.
     *
     * <p>Depending on the error type and code, may emit {@link HandlerFailedUnexpectedly},
     * {@link CannotDispatchDuplicateEvent}, or {@link CannotDispatchDuplicateCommand}.
     *
     * @param signal
     *         the dispatched signal
     * @param error
     *         the dispatching error
     */
    public final void onDispatchingFailed(SignalEnvelope<?, ?, ?> signal, Error error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void onDuplicateEvent(EventEnvelope event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Invoked when this entity has prepared itself for the catch-up.
     *
     * @param catchUpId
     *         the ID of the catch-up process
     */
    public void onEntityPreparedForCatchUp(CatchUpId catchUpId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void onDuplicateCommand(CommandEnvelope command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void onCorruptedState(BatchDispatchOutcome outcome) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void postIfChanged(EntityRecordChange change, Collection<? extends MessageId> messageIds, Origin origin) {
        var oldState = change.getPreviousValue().getState();
        var newState = change.getNewValue().getState();
        if (!oldState.equals(newState)) {
            var newVersion = change.getNewValue().getVersion();
            var event = EntityStateChanged.newBuilder().setEntity(entityId).setOldState(oldState).setNewState(newState).addAllSignalId(messageIds).setNewVersion(newVersion).build();
            postEvent(event, origin);
        }
    }

    private void postIfArchived(EntityRecordChange change, Collection<? extends MessageId> messageIds) {
        var oldValue = change.getPreviousValue().getLifecycleFlags().getArchived();
        var newValue = change.getNewValue().getLifecycleFlags().getArchived();
        if (newValue && !oldValue) {
            var version = change.getNewValue().getVersion();
            var lastKnownState = change.getPreviousValue().getState();
            var event = EntityArchived.newBuilder().setEntity(entityId).addAllSignalId(ImmutableList.copyOf(messageIds)).setVersion(version).setLastState(lastKnownState).build();
            postEvent(event);
        }
    }

    private void postIfDeleted(EntityRecordChange change, Collection<? extends MessageId> messageIds) {
        var oldValue = change.getPreviousValue().getLifecycleFlags().getDeleted();
        var newValue = change.getNewValue().getLifecycleFlags().getDeleted();
        if (newValue && !oldValue) {
            var version = change.getNewValue().getVersion();
            var lastKnownState = change.getPreviousValue().getState();
            var event = EntityDeleted.newBuilder().setEntity(entityId).addAllSignalId(ImmutableList.copyOf(messageIds)).setVersion(version).setMarkedAsDeleted(true).setLastState(lastKnownState).build();
            postEvent(event);
        }
    }

    private void postIfExtracted(EntityRecordChange change, Collection<? extends MessageId> messageIds) {
        var oldValue = change.getPreviousValue().getLifecycleFlags().getArchived();
        var newValue = change.getNewValue().getLifecycleFlags().getArchived();
        if (!newValue && oldValue) {
            var newRecord = change.getNewValue();
            var version = newRecord.getVersion();
            var event = EntityUnarchived.newBuilder().setEntity(entityId).addAllSignalId(ImmutableList.copyOf(messageIds)).setVersion(version).setState(newRecord.getState()).build();
            postEvent(event);
        }
    }

    private void postIfRestored(EntityRecordChange change, Collection<? extends MessageId> messageIds) {
        var oldValue = change.getPreviousValue().getLifecycleFlags().getDeleted();
        var newValue = change.getNewValue().getLifecycleFlags().getDeleted();
        if (!newValue && oldValue) {
            var newRecord = change.getNewValue();
            var version = newRecord.getVersion();
            var event = EntityRestored.newBuilder().setEntity(entityId).addAllSignalId(ImmutableList.copyOf(messageIds)).setVersion(version).setState(newRecord.getState()).build();
            postEvent(event);
        }
    }

    private boolean postIfDuplicate(SignalEnvelope<?, ?, ?> handledSignal, Error error) {
        return postIfDuplicateCommand(handledSignal, error) || postIfDuplicateEvent(handledSignal, error);
    }

    private boolean postIfDuplicateCommand(SignalEnvelope<?, ?, ?> handledSignal, Error error) {
        var errorType = error.getType();
        var errorCode = error.getCode();
        var duplicateCommand = errorType.equals(CommandValidationError.class.getSimpleName()) && errorCode == DUPLICATE_COMMAND_VALUE;
        if (duplicateCommand) {
            var asCommand = (CommandEnvelope) handledSignal;
            onDuplicateCommand(asCommand);
        }
        return duplicateCommand;
    }

    private boolean postIfDuplicateEvent(SignalEnvelope<?, ?, ?> handledSignal, Error error) {
        var errorType = error.getType();
        var errorCode = error.getCode();
        var duplicateEvent = errorType.equals(EventValidationError.class.getSimpleName()) && errorCode == DUPLICATE_EVENT_VALUE;
        if (duplicateEvent) {
            var asEvent = (EventEnvelope) handledSignal;
            onDuplicateEvent(asEvent);
        }
        return duplicateEvent;
    }

    private void postHandlerFailed(MessageId handledSignal, Error error) {
        var systemEvent = HandlerFailedUnexpectedly.newBuilder().setEntity(entityId).setHandledSignal(handledSignal).setError(error).build();
        postEvent(systemEvent);
    }

    /**
     * Posts a system event with the specified origin.
     *
     * @param event
     *         an event to post
     * @param explicitOrigin
     *         the event origin
     * @return an instance of posted {@code Event} if it was actually posted and an empty
     *         {@code Optional} if the event was intercepted by the {@link #eventFilter}
     */
    @CanIgnoreReturnValue
    protected Optional<Event> postEvent(EventMessage event, Origin explicitOrigin) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Posts an event to a system write side.
     *
     * @param event
     *         an event to post
     * @return an instance of posted {@code Event} if it was actually posted and an empty
     *         {@code Optional} if the event was intercepted by the {@link #eventFilter}
     */
    @CanIgnoreReturnValue
    protected Optional<Event> postEvent(EventMessage event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a new instance of {@code Builder} for {@code EntityLifecycle} instances.
     *
     * @return new instance of {@code Builder}
     */
    static Builder newBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A builder for the {@code EntityLifecycle} instances.
     */
    static final class Builder {

        private Object entityId;

        private EntityClass<?> entityType;

        private SystemWriteSide writeSide;

        private EventFilter eventFilter;

        /**
         * Prevents direct instantiation.
         */
        private Builder() {
        }

        @CanIgnoreReturnValue
        Builder setEntityId(Object entityId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @CanIgnoreReturnValue
        Builder setEntityType(EntityClass<?> entityType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @CanIgnoreReturnValue
        Builder setSystemWriteSide(SystemWriteSide writeSide) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @CanIgnoreReturnValue
        Builder setEventFilter(EventFilter eventFilter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Creates a new instance of {@code EntityLifecycle}.
         *
         * @return new instance of {@code EntityLifecycle}
         */
        EntityLifecycle build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}

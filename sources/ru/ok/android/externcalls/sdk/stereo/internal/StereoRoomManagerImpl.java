package ru.ok.android.externcalls.sdk.stereo.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.id.IdMappingWrapper;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.id.mapping.IdMappingResolver;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.externcalls.sdk.stereo.hands.StereoRoomHandsQueueImpl;
import ru.ok.android.externcalls.sdk.stereo.internal.command.StereoRoomCommandExecutor;
import ru.ok.android.externcalls.sdk.stereo.internal.listener.StereoRoomListenerManagerImpl;
import ru.ok.android.externcalls.sdk.stereo.listener.StereoRoomManagerListener;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.chatroom.CallWaitingRoomEvent;
import ru.ok.android.webrtc.listeners.CallWaitingRoomListener;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: compiled from: StereoRoomManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class StereoRoomManagerImpl implements CallWaitingRoomListener {
    private static final Companion Companion = new Companion(null);
    private final StereoRoomCommandExecutor commandExecutor;
    private final GrantRolesRequest grantRolesRequest;
    private final StereoRoomHandsQueueImpl handsQueue;
    private final IdMappingWrapper idMappingWrapper;
    private final IdMappingResolver idResolver;
    private boolean isMePromoted;
    private final StereoRoomListenerManagerImpl listenersManager;
    private final RTCLog logger;
    private final ParticipantStore store;

    /* JADX INFO: compiled from: StereoRoomManagerImpl.kt */
    public interface GrantRolesRequest {
    }

    @Override // ru.ok.android.webrtc.listeners.CallWaitingRoomListener
    public void onFeedback(CallWaitingRoomEvent.Feedback event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public StereoRoomManagerImpl(RTCLog logger, ParticipantStore store, IdMappingResolver idResolver, GrantRolesRequest grantRolesRequest, StereoRoomCommandExecutor commandExecutor, IdMappingWrapper idMappingWrapper, StereoRoomListenerManagerImpl listenersManager, TimeProvider timeProvider) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(idResolver, "idResolver");
        Intrinsics.checkNotNullParameter(grantRolesRequest, "grantRolesRequest");
        Intrinsics.checkNotNullParameter(commandExecutor, "commandExecutor");
        Intrinsics.checkNotNullParameter(idMappingWrapper, "idMappingWrapper");
        Intrinsics.checkNotNullParameter(listenersManager, "listenersManager");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.logger = logger;
        this.store = store;
        this.idResolver = idResolver;
        this.grantRolesRequest = grantRolesRequest;
        this.commandExecutor = commandExecutor;
        this.idMappingWrapper = idMappingWrapper;
        this.listenersManager = listenersManager;
        this.handsQueue = new StereoRoomHandsQueueImpl(commandExecutor, new StereoRoomManagerImpl$handsQueue$1(this), new StereoRoomManagerImpl$handsQueue$2(this), listenersManager, timeProvider);
    }

    public StereoRoomHandsQueueImpl getHandsQueue() {
        return this.handsQueue;
    }

    public boolean isMePromoted() {
        return this.isMePromoted;
    }

    @Override // ru.ok.android.webrtc.listeners.CallWaitingRoomListener
    public void onAttendee(final CallWaitingRoomEvent.Attendee event) {
        Intrinsics.checkNotNullParameter(event, "event");
        resolveIdsAndThen(CollectionsKt.plus((Collection) event.getAddedParticipantIds(), (Iterable) event.getRemovedParticipantIds()), new Function0() { // from class: ru.ok.android.externcalls.sdk.stereo.internal.StereoRoomManagerImpl.onAttendee.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m18481invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m18481invoke() {
                StereoRoomListenerManagerImpl stereoRoomListenerManagerImpl = StereoRoomManagerImpl.this.listenersManager;
                int totalCount = event.getTotalCount();
                List removedParticipantIds = event.getRemovedParticipantIds();
                StereoRoomManagerImpl stereoRoomManagerImpl = StereoRoomManagerImpl.this;
                ArrayList arrayList = new ArrayList();
                Iterator it = removedParticipantIds.iterator();
                while (it.hasNext()) {
                    ParticipantId externalId = stereoRoomManagerImpl.getExternalId((CallParticipant.ParticipantId) it.next());
                    if (externalId != null) {
                        arrayList.add(externalId);
                    }
                }
                List addedParticipantIds = event.getAddedParticipantIds();
                StereoRoomManagerImpl stereoRoomManagerImpl2 = StereoRoomManagerImpl.this;
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = addedParticipantIds.iterator();
                while (it2.hasNext()) {
                    ParticipantId externalId2 = stereoRoomManagerImpl2.getExternalId((CallParticipant.ParticipantId) it2.next());
                    if (externalId2 != null) {
                        arrayList2.add(externalId2);
                    }
                }
                stereoRoomListenerManagerImpl.onListenersChanged(new StereoRoomManagerListener.ListenersUpdated(totalCount, arrayList2, arrayList));
            }
        });
    }

    @Override // ru.ok.android.webrtc.listeners.CallWaitingRoomListener
    public void onHandUp(CallWaitingRoomEvent.HandUp event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getHandsQueue().onHandUp(event);
    }

    @Override // ru.ok.android.webrtc.listeners.CallWaitingRoomListener
    public void onPromotionUpdated(CallWaitingRoomEvent.PromotionApproved event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.listenersManager.onPromotionRequestUpdated(new StereoRoomManagerListener.PromotionRequestUpdated(event.getApproved()));
    }

    @Override // ru.ok.android.webrtc.listeners.CallWaitingRoomListener
    public void onMeInWaitingRoomChanged(boolean z) {
        this.isMePromoted = !z;
        this.listenersManager.onOwnPromotionChanged(isMePromoted());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ParticipantId getExternalId(CallParticipant.ParticipantId participantId) {
        ParticipantId externalId;
        ConversationParticipant byInternal = this.store.getByInternal(participantId);
        return (byInternal == null || (externalId = byInternal.getExternalId()) == null) ? this.idMappingWrapper.getByInternal(participantId) : externalId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resolveIdsAndThen(final List list, final Function0 function0) {
        final ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CallParticipant.ParticipantId participantId = (CallParticipant.ParticipantId) it.next();
            if (getExternalId(participantId) == null) {
                arrayList.add(participantId);
            }
        }
        if (arrayList.isEmpty()) {
            function0.invoke();
        } else {
            this.idResolver.resolveExternalsByInternalsIds(arrayList, new Runnable() { // from class: ru.ok.android.externcalls.sdk.stereo.internal.StereoRoomManagerImpl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    StereoRoomManagerImpl.resolveIdsAndThen$lambda$9(function0);
                }
            }, new Runnable() { // from class: ru.ok.android.externcalls.sdk.stereo.internal.StereoRoomManagerImpl$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    StereoRoomManagerImpl.resolveIdsAndThen$lambda$10(this.f$0, arrayList, list, function0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resolveIdsAndThen$lambda$9(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resolveIdsAndThen$lambda$10(StereoRoomManagerImpl this$0, List unresolvedExternalIds, List ids, Function0 block) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(unresolvedExternalIds, "$unresolvedExternalIds");
        Intrinsics.checkNotNullParameter(ids, "$ids");
        Intrinsics.checkNotNullParameter(block, "$block");
        this$0.logger.log("StereoRoomManagerImpl", "Something went wrong during internal to external id list resolution");
        if (unresolvedExternalIds.size() < ids.size()) {
            block.invoke();
        }
    }

    /* JADX INFO: compiled from: StereoRoomManagerImpl.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

package ru.ok.android.externcalls.sdk.record.internal;

import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.events.RecordEventListener;
import ru.ok.android.externcalls.sdk.id.IdMappingWrapper;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.id.mapping.IdMappingResolver;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.externcalls.sdk.record.RecordDescription;
import ru.ok.android.externcalls.sdk.record.RecordDescriptionHistory;
import ru.ok.android.externcalls.sdk.signaling.SignalingProvider;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.listeners.CallRecordListener;
import ru.ok.android.webrtc.listeners.CallSessionRoomsListener;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.record.CallRecordDescription;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;
import ru.ok.android.webrtc.signaling.record.RecordCommandParamsCreator;

/* JADX INFO: compiled from: RecordManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class RecordManagerImpl implements CallSessionRoomsListener, CallRecordListener {
    private static final Companion Companion = new Companion(null);
    private SessionRoomId activeRoomId;
    private final RecordCommandParamsCreator commandParamsCreator;
    private final RecordEventListener deprecatedRecordListener;
    private final IdMappingResolver idMappingResolver;
    private final IdMappingWrapper idMappingWrapper;
    private final CopyOnWriteArraySet listeners;
    private final RTCLog logger;
    private final ParticipantStore participantStore;
    private final HashMap sessionRoomToRecordInfo;
    private final HashMap sessionRoomToRecordInfoHistory;
    private final SignalingProvider signalingProvider;

    public RecordManagerImpl(RTCLog logger, ParticipantStore participantStore, IdMappingResolver idMappingResolver, IdMappingWrapper idMappingWrapper, SignalingProvider signalingProvider, RecordEventListener deprecatedRecordListener) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(participantStore, "participantStore");
        Intrinsics.checkNotNullParameter(idMappingResolver, "idMappingResolver");
        Intrinsics.checkNotNullParameter(idMappingWrapper, "idMappingWrapper");
        Intrinsics.checkNotNullParameter(signalingProvider, "signalingProvider");
        Intrinsics.checkNotNullParameter(deprecatedRecordListener, "deprecatedRecordListener");
        this.logger = logger;
        this.participantStore = participantStore;
        this.idMappingResolver = idMappingResolver;
        this.idMappingWrapper = idMappingWrapper;
        this.signalingProvider = signalingProvider;
        this.deprecatedRecordListener = deprecatedRecordListener;
        this.commandParamsCreator = new RecordCommandParamsCreator();
        this.listeners = new CopyOnWriteArraySet();
        this.sessionRoomToRecordInfo = new HashMap();
        this.sessionRoomToRecordInfoHistory = new HashMap();
        this.activeRoomId = SessionRoomId.MainCall.INSTANCE;
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomsListener
    public void onCurrentParticipantActiveRoomChanged(CallSessionRoomsListener.ActiveRoomChangedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(params.getRoomId(), this.activeRoomId)) {
            return;
        }
        SessionRoomId sessionRoomId = this.activeRoomId;
        SessionRoomId roomId = params.getRoomId();
        this.activeRoomId = roomId;
        notifyListenersWhenActiveRoomChanged(sessionRoomId, roomId);
    }

    private final void notifyListenersWhenActiveRoomChanged(SessionRoomId sessionRoomId, SessionRoomId sessionRoomId2) {
        if (this.sessionRoomToRecordInfo.get(sessionRoomId) != null) {
            RecordDescription recordDescription = (RecordDescription) this.sessionRoomToRecordInfo.get(sessionRoomId);
            reportStopped(recordDescription != null ? recordDescription.getInitiator() : null);
        }
        if (this.sessionRoomToRecordInfo.get(sessionRoomId2) != null) {
            reportStarted();
        }
    }

    @Override // ru.ok.android.webrtc.listeners.CallRecordListener
    public void onRecordStarted(final CallRecordListener.RecordStartInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (this.participantStore.getByInternal(info.getRecordDescription().getInitiator()) != null) {
            applyRecordStarted(info);
        } else {
            this.idMappingResolver.resolveExternalsByInternalsIds(CollectionsKt.listOf(info.getRecordDescription().getInitiator()), new Runnable() { // from class: ru.ok.android.externcalls.sdk.record.internal.RecordManagerImpl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    RecordManagerImpl.onRecordStarted$lambda$4(this.f$0, info);
                }
            }, new Runnable() { // from class: ru.ok.android.externcalls.sdk.record.internal.RecordManagerImpl$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    RecordManagerImpl.onRecordStarted$lambda$5(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onRecordStarted$lambda$4(RecordManagerImpl this$0, CallRecordListener.RecordStartInfo info) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(info, "$info");
        this$0.applyRecordStarted(info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onRecordStarted$lambda$5(RecordManagerImpl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.logger.log("RecordManagerImpl", "Can't resolve internal id");
    }

    private final void applyRecordStarted(CallRecordListener.RecordStartInfo recordStartInfo) {
        RecordDescription recordDescription = toRecordDescription(recordStartInfo.getRecordDescription());
        if (recordDescription == null) {
            return;
        }
        setMyRecordHistory(recordDescription.getInitiator(), recordStartInfo.getSessionRoomId(), recordDescription);
        this.sessionRoomToRecordInfo.put(recordStartInfo.getSessionRoomId(), recordDescription);
        if (Intrinsics.areEqual(recordStartInfo.getSessionRoomId(), this.activeRoomId)) {
            reportStarted();
        }
    }

    private final RecordDescription toRecordDescription(CallRecordDescription callRecordDescription) {
        ParticipantId byInternal;
        ConversationParticipant byInternal2 = this.participantStore.getByInternal(callRecordDescription.getInitiator());
        if ((byInternal2 == null || (byInternal = byInternal2.getExternalId()) == null) && (byInternal = this.idMappingWrapper.getByInternal(callRecordDescription.getInitiator())) == null) {
            return null;
        }
        return new RecordDescription(byInternal, callRecordDescription.getRecordType(), callRecordDescription.getRecordStartTime(), callRecordDescription.getRecordMovieId(), callRecordDescription.getRecordExternalMovieId(), callRecordDescription.getRecordExternalOwnerId());
    }

    @Override // ru.ok.android.webrtc.listeners.CallRecordListener
    public void onRecordStopped(CallRecordListener.RecordStopInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        RecordDescription recordDescription = (RecordDescription) this.sessionRoomToRecordInfo.get(info.getSessionRoomId());
        setMyRecordHistory(recordDescription != null ? recordDescription.getInitiator() : null, info.getSessionRoomId(), null);
        this.sessionRoomToRecordInfo.remove(info.getSessionRoomId());
        if (Intrinsics.areEqual(info.getSessionRoomId(), this.activeRoomId)) {
            CallParticipant.ParticipantId stoppedBy = info.getStoppedBy();
            ConversationParticipant byInternal = stoppedBy != null ? this.participantStore.getByInternal(stoppedBy) : null;
            reportStopped(byInternal != null ? byInternal.getExternalId() : null);
        }
    }

    private final void setMyRecordHistory(ParticipantId participantId, SessionRoomId sessionRoomId, RecordDescription recordDescription) {
        ConversationParticipant me2 = this.participantStore.getMe();
        if (Intrinsics.areEqual(participantId, me2 != null ? me2.getExternalId() : null)) {
            HashMap map = this.sessionRoomToRecordInfoHistory;
            RecordDescriptionHistory recordDescriptionHistory = (RecordDescriptionHistory) map.get(sessionRoomId);
            map.put(sessionRoomId, new RecordDescriptionHistory(recordDescription, recordDescriptionHistory != null ? recordDescriptionHistory.getCurrentState() : null));
        }
    }

    public void onRecordError(CallRecordListener.RecordErrorInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        reportError(info.getError());
    }

    private final void reportStarted() {
        this.deprecatedRecordListener.onRecordStarted();
        Iterator it = this.listeners.iterator();
        while (it.hasNext()) {
            ((RecordEventListener) it.next()).onRecordStarted();
        }
    }

    private final void reportStopped(ParticipantId participantId) {
        ConversationParticipant byExternal = participantId != null ? this.participantStore.getByExternal(participantId) : null;
        this.deprecatedRecordListener.onRecordStopped(byExternal);
        Iterator it = this.listeners.iterator();
        while (it.hasNext()) {
            ((RecordEventListener) it.next()).onRecordStopped(byExternal);
        }
    }

    private final void reportError(String str) {
        this.deprecatedRecordListener.onRecordError(str);
        Iterator it = this.listeners.iterator();
        while (it.hasNext()) {
            ((RecordEventListener) it.next()).onRecordError(str);
        }
    }

    /* JADX INFO: compiled from: RecordManagerImpl.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

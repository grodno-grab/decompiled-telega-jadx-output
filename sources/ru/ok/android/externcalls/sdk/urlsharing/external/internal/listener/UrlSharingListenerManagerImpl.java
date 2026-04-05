package ru.ok.android.externcalls.sdk.urlsharing.external.internal.listener;

import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.id.IdMappingWrapper;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.id.mapping.IdMappingResolver;
import ru.ok.android.externcalls.sdk.urlsharing.external.UrlSharingInfo;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.listeners.CallSessionRoomsListener;
import ru.ok.android.webrtc.listeners.CallUrlSharingListener;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;
import ru.ok.android.webrtc.signaling.urlsharing.SignalingUrlSharingInfo;

/* JADX INFO: compiled from: UrlSharingListenerManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class UrlSharingListenerManagerImpl implements UrlSharingListenerManager, CallUrlSharingListener, CallSessionRoomsListener {
    private static final Companion Companion = new Companion(null);
    private SessionRoomId activeRoomId;
    private final IdMappingResolver idMappingResolver;
    private final IdMappingWrapper idMappingWrapper;
    private final CopyOnWriteArraySet listeners;
    private final RTCLog logger;
    private Map roomIdToUrlSharingInfo;

    public UrlSharingListenerManagerImpl(IdMappingResolver idMappingResolver, IdMappingWrapper idMappingWrapper, RTCLog logger) {
        Intrinsics.checkNotNullParameter(idMappingResolver, "idMappingResolver");
        Intrinsics.checkNotNullParameter(idMappingWrapper, "idMappingWrapper");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.idMappingResolver = idMappingResolver;
        this.idMappingWrapper = idMappingWrapper;
        this.logger = logger;
        this.listeners = new CopyOnWriteArraySet();
        this.roomIdToUrlSharingInfo = new HashMap();
        this.activeRoomId = SessionRoomId.MainCall.INSTANCE;
    }

    @Override // ru.ok.android.webrtc.listeners.CallUrlSharingListener
    public void onUrlSharingInfoUpdated(CallUrlSharingListener.UrlSharingState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        SignalingUrlSharingInfo info = state.getInfo();
        if (info == null) {
            this.roomIdToUrlSharingInfo.put(state.getRoomId(), null);
            if (Intrinsics.areEqual(state.getRoomId(), this.activeRoomId)) {
                reportForActiveRoom();
                return;
            }
            return;
        }
        saveUrlSharing(state.getRoomId(), info);
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomsListener
    public void onCurrentParticipantActiveRoomChanged(CallSessionRoomsListener.ActiveRoomChangedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(this.activeRoomId, params.getRoomId())) {
            return;
        }
        this.activeRoomId = params.getRoomId();
        reportForActiveRoom();
    }

    private final void saveUrlSharing(final SessionRoomId sessionRoomId, final SignalingUrlSharingInfo signalingUrlSharingInfo) {
        ParticipantId byInternal = this.idMappingWrapper.getByInternal(signalingUrlSharingInfo.getInitiator());
        if (byInternal != null) {
            saveUrlSharingWithId(sessionRoomId, byInternal, signalingUrlSharingInfo.getUrl());
        } else {
            this.idMappingResolver.resolveExternalsByInternalsIds(CollectionsKt.listOf(signalingUrlSharingInfo.getInitiator()), new Runnable() { // from class: ru.ok.android.externcalls.sdk.urlsharing.external.internal.listener.UrlSharingListenerManagerImpl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    UrlSharingListenerManagerImpl.saveUrlSharing$lambda$0(this.f$0, signalingUrlSharingInfo, sessionRoomId);
                }
            }, new Runnable() { // from class: ru.ok.android.externcalls.sdk.urlsharing.external.internal.listener.UrlSharingListenerManagerImpl$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    UrlSharingListenerManagerImpl.saveUrlSharing$lambda$1(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveUrlSharing$lambda$0(UrlSharingListenerManagerImpl this$0, SignalingUrlSharingInfo info, SessionRoomId roomId) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(info, "$info");
        Intrinsics.checkNotNullParameter(roomId, "$roomId");
        ParticipantId byInternal = this$0.idMappingWrapper.getByInternal(info.getInitiator());
        if (byInternal == null) {
            return;
        }
        this$0.saveUrlSharingWithId(roomId, byInternal, info.getUrl());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveUrlSharing$lambda$1(UrlSharingListenerManagerImpl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.logger.log("UrlSharingListenerManagerImpl", "Can't resolve internal id");
    }

    private final void saveUrlSharingWithId(SessionRoomId sessionRoomId, ParticipantId participantId, String str) {
        this.roomIdToUrlSharingInfo.put(sessionRoomId, new UrlSharingInfo(str, participantId));
        if (Intrinsics.areEqual(sessionRoomId, this.activeRoomId)) {
            reportForActiveRoom();
        }
    }

    private final void reportForActiveRoom() {
        UrlSharingInfo urlSharingInfo = (UrlSharingInfo) this.roomIdToUrlSharingInfo.get(this.activeRoomId);
        Iterator it = this.listeners.iterator();
        if (it.hasNext()) {
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            urlSharingInfo.getClass();
            throw null;
        }
    }

    /* JADX INFO: compiled from: UrlSharingListenerManagerImpl.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

package ru.ok.android.externcalls.sdk.asr.internal.listeners;

import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.asr.AsrInfo;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.webrtc.listeners.CallAsrListener;
import ru.ok.android.webrtc.listeners.CallSessionRoomsListener;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: compiled from: AsrListenerManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AsrListenerManagerImpl implements AsrListenerManager, CallAsrListener, CallSessionRoomsListener {
    private SessionRoomId activeRoomId;
    private final CopyOnWriteArraySet listeners;
    private final HashMap sessionRoomToAsrInfo;
    private final ParticipantStore store;

    public AsrListenerManagerImpl(ParticipantStore store) {
        Intrinsics.checkNotNullParameter(store, "store");
        this.store = store;
        this.listeners = new CopyOnWriteArraySet();
        this.sessionRoomToAsrInfo = new HashMap();
        this.activeRoomId = store.getActiveRoomId();
    }

    @Override // ru.ok.android.webrtc.listeners.CallAsrListener
    public void onAsrRecordStarted(CallAsrListener.AsrRecordStartInfo startInfo) {
        Intrinsics.checkNotNullParameter(startInfo, "startInfo");
        ConversationParticipant byInternal = this.store.getByInternal(startInfo.getCallAsrInfo().getInitiatorId());
        if (byInternal == null) {
            return;
        }
        AsrInfo asrInfo = new AsrInfo(byInternal, startInfo.getCallAsrInfo().getMovieId());
        this.sessionRoomToAsrInfo.put(startInfo.getSessionRoomId(), asrInfo);
        if (Intrinsics.areEqual(startInfo.getSessionRoomId(), this.activeRoomId)) {
            notifyAsrRecordStarted(asrInfo);
        }
    }

    @Override // ru.ok.android.webrtc.listeners.CallAsrListener
    public void onAsrRecordStopped(CallAsrListener.AsrRecordStopInfo stopInfo) {
        Intrinsics.checkNotNullParameter(stopInfo, "stopInfo");
        AsrInfo asrInfo = (AsrInfo) this.sessionRoomToAsrInfo.remove(stopInfo.getSessionRoomId());
        if (!Intrinsics.areEqual(stopInfo.getSessionRoomId(), this.activeRoomId) || asrInfo == null) {
            return;
        }
        notifyAsrRecordStopped();
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomsListener
    public void onCurrentParticipantActiveRoomChanged(CallSessionRoomsListener.ActiveRoomChangedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        SessionRoomId roomId = params.getRoomId();
        if (Intrinsics.areEqual(roomId, this.activeRoomId)) {
            return;
        }
        SessionRoomId sessionRoomId = this.activeRoomId;
        this.activeRoomId = roomId;
        if (this.sessionRoomToAsrInfo.get(sessionRoomId) != null) {
            notifyAsrRecordStopped();
        }
        AsrInfo asrInfo = (AsrInfo) this.sessionRoomToAsrInfo.get(roomId);
        if (asrInfo != null) {
            notifyAsrRecordStarted(asrInfo);
        }
    }

    private final void notifyAsrRecordStarted(AsrInfo asrInfo) {
        Iterator it = this.listeners.iterator();
        if (it.hasNext()) {
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            throw null;
        }
    }

    private final void notifyAsrRecordStopped() {
        Iterator it = this.listeners.iterator();
        if (it.hasNext()) {
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            throw null;
        }
    }
}

package ru.ok.android.webrtc.listeners.proxy;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener;
import ru.ok.android.webrtc.listeners.collection.ActiveSessionRoomParticipantsListenersCollection;

/* JADX INFO: loaded from: classes5.dex */
public final class ActiveSessionRoomParticipantsListenerProxyImpl implements ActiveSessionRoomParticipantsListenersCollection, ActiveSessionRoomParticipantsListenerProxy {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // ru.ok.android.webrtc.listeners.collection.ActiveSessionRoomParticipantsListenersCollection
    public void addActiveSessionRoomParticipantsListener(CallActiveSessionRoomParticipantsListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantUpdated(CallActiveSessionRoomParticipantsListener.UpdatedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallActiveSessionRoomParticipantsListener) it.next()).onActiveParticipantUpdated(params);
        }
    }

    @Override // ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsAdded(CallActiveSessionRoomParticipantsListener.AddedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.getAddedParticipants().isEmpty()) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallActiveSessionRoomParticipantsListener) it.next()).onActiveParticipantsAdded(params);
        }
    }

    @Override // ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsChanged(CallActiveSessionRoomParticipantsListener.ChangedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.getChangedParticipants().isEmpty()) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallActiveSessionRoomParticipantsListener) it.next()).onActiveParticipantsChanged(params);
        }
    }

    @Override // ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsDeAnonimized(CallActiveSessionRoomParticipantsListener.DeAnonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.getDeAnonParticipants().isEmpty()) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallActiveSessionRoomParticipantsListener) it.next()).onActiveParticipantsDeAnonimized(params);
        }
    }

    @Override // ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsRemoved(CallActiveSessionRoomParticipantsListener.RemovedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.getRemovedParticipants().isEmpty()) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallActiveSessionRoomParticipantsListener) it.next()).onActiveParticipantsRemoved(params);
        }
    }

    @Override // ru.ok.android.webrtc.listeners.collection.ActiveSessionRoomParticipantsListenersCollection
    public void removeActiveSessionRoomParticipantsListener(CallActiveSessionRoomParticipantsListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.remove(listener);
    }
}

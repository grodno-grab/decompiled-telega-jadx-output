package ru.ok.android.webrtc.listeners.proxy;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.listeners.CallSessionRoomsListener;
import ru.ok.android.webrtc.listeners.collection.SessionRoomsListenersCollection;

/* JADX INFO: loaded from: classes5.dex */
public final class SessionRoomsListenerProxyImpl implements SessionRoomsListenersCollection, SessionRoomsListenerProxy {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // ru.ok.android.webrtc.listeners.collection.SessionRoomsListenersCollection
    public void addSessionRoomListener(CallSessionRoomsListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomsListener
    public void onCurrentParticipantActiveRoomChanged(CallSessionRoomsListener.ActiveRoomChangedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallSessionRoomsListener) it.next()).onCurrentParticipantActiveRoomChanged(params);
        }
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomsListener
    public void onCurrentParticipantInvitedToRoom(CallSessionRoomsListener.InvitedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallSessionRoomsListener) it.next()).onCurrentParticipantInvitedToRoom(params);
        }
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomsListener
    public void onRoomRemoved(CallSessionRoomsListener.RemovedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallSessionRoomsListener) it.next()).onRoomRemoved(params);
        }
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomsListener
    public void onRoomUpdated(CallSessionRoomsListener.UpdatedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallSessionRoomsListener) it.next()).onRoomUpdated(params);
        }
    }
}

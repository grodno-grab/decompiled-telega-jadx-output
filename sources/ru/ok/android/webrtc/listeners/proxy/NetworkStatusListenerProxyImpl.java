package ru.ok.android.webrtc.listeners.proxy;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.listeners.CallNetworkStatusListener;
import ru.ok.android.webrtc.listeners.collection.NetworkStatusListenersCollection;

/* JADX INFO: loaded from: classes5.dex */
public final class NetworkStatusListenerProxyImpl implements NetworkStatusListenersCollection, NetworkStatusListenerProxy {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // ru.ok.android.webrtc.listeners.collection.NetworkStatusListenersCollection
    public void addNetworkStatusListener(CallNetworkStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.CallNetworkStatusListener
    public void onCallParticipantNetworkStatusChanged(List participants) {
        Intrinsics.checkNotNullParameter(participants, "participants");
        if (participants.isEmpty()) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallNetworkStatusListener) it.next()).onCallParticipantNetworkStatusChanged(participants);
        }
    }
}

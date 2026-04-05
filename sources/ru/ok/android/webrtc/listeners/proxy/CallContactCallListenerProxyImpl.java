package ru.ok.android.webrtc.listeners.proxy;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.listeners.CallContactCallListener;
import ru.ok.android.webrtc.listeners.collection.ContactCallListenersCollection;

/* JADX INFO: loaded from: classes5.dex */
public final class CallContactCallListenerProxyImpl implements ContactCallListenersCollection, ContactCallListenerProxy {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // ru.ok.android.webrtc.listeners.collection.ContactCallListenersCollection
    public void addContactCallListener(CallContactCallListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.CallContactCallListener
    public void onDecorativeParticipantIdChanged(CallContactCallListener.DecorativeParticipantIdChanged info) {
        Intrinsics.checkNotNullParameter(info, "info");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallContactCallListener) it.next()).onDecorativeParticipantIdChanged(info);
        }
    }
}

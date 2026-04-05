package ru.ok.android.webrtc.listeners.proxy;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.listeners.CallUrlSharingListener;
import ru.ok.android.webrtc.listeners.collection.CallUrlSharingListenerCollection;

/* JADX INFO: loaded from: classes5.dex */
public final class UrlSharingListenerProxyImpl implements CallUrlSharingListenerCollection, UrlSharingListenerProxy {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // ru.ok.android.webrtc.listeners.collection.CallUrlSharingListenerCollection
    public void addUrlSharingListener(CallUrlSharingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.CallUrlSharingListener
    public void onUrlSharingInfoUpdated(CallUrlSharingListener.UrlSharingState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallUrlSharingListener) it.next()).onUrlSharingInfoUpdated(state);
        }
    }
}

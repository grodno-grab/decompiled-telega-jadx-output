package ru.ok.android.webrtc.listeners.proxy;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.listeners.CallStatsListener;
import ru.ok.android.webrtc.listeners.collection.StatsListenersCollection;

/* JADX INFO: loaded from: classes5.dex */
public final class StatsListenerProxyImpl implements StatsListenersCollection, StatsListenerProxy {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // ru.ok.android.webrtc.listeners.collection.StatsListenersCollection
    public void addStatsListener(CallStatsListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.CallStatsListener
    public void onMediaDataReceived(long j) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallStatsListener) it.next()).onMediaDataReceived(j);
        }
    }
}

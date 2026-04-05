package ru.ok.android.webrtc.listeners.proxy;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.listeners.CallAsrListener;
import ru.ok.android.webrtc.listeners.collection.AsrListenersCollection;

/* JADX INFO: loaded from: classes5.dex */
public final class AsrListenerProxyImpl implements AsrListenersCollection, AsrListenerProxy {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // ru.ok.android.webrtc.listeners.collection.AsrListenersCollection
    public void addAsrListener(CallAsrListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.CallAsrListener
    public void onAsrRecordStarted(CallAsrListener.AsrRecordStartInfo startInfo) {
        Intrinsics.checkNotNullParameter(startInfo, "startInfo");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallAsrListener) it.next()).onAsrRecordStarted(startInfo);
        }
    }

    @Override // ru.ok.android.webrtc.listeners.CallAsrListener
    public void onAsrRecordStopped(CallAsrListener.AsrRecordStopInfo stopInfo) {
        Intrinsics.checkNotNullParameter(stopInfo, "stopInfo");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallAsrListener) it.next()).onAsrRecordStopped(stopInfo);
        }
    }
}

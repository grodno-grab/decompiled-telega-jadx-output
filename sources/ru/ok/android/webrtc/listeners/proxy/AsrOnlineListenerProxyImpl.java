package ru.ok.android.webrtc.listeners.proxy;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.asr_online.data_channels.AsrRecvDataPackage;
import ru.ok.android.webrtc.listeners.CallAsrOnlineListener;
import ru.ok.android.webrtc.listeners.collection.AsrOnlineListenersCollection;

/* JADX INFO: loaded from: classes5.dex */
public final class AsrOnlineListenerProxyImpl implements AsrOnlineListenersCollection, AsrOnlineListenerProxy {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // ru.ok.android.webrtc.listeners.collection.AsrOnlineListenersCollection
    public void addAsrOnlineListener(CallAsrOnlineListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.CallAsrOnlineListener
    public void onAsrDataPackage(AsrRecvDataPackage asrRecvDataPackage) {
        Intrinsics.checkNotNullParameter(asrRecvDataPackage, "asrRecvDataPackage");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallAsrOnlineListener) it.next()).onAsrDataPackage(asrRecvDataPackage);
        }
    }
}

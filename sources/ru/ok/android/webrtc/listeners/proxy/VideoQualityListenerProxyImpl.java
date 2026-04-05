package ru.ok.android.webrtc.listeners.proxy;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.listeners.CallVideoQualityUpdateListener;
import ru.ok.android.webrtc.listeners.collection.VideoQualityListenersCollection;

/* JADX INFO: loaded from: classes5.dex */
public final class VideoQualityListenerProxyImpl implements VideoQualityListenersCollection, VideoQualityListenerProxy {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // ru.ok.android.webrtc.listeners.collection.VideoQualityListenersCollection
    public void addVideoQualityUpdateListener(CallVideoQualityUpdateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.CallVideoQualityUpdateListener
    public void onVideoQualityUpdate(CallVideoQualityUpdateListener.VideoQualityUpdateParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallVideoQualityUpdateListener) it.next()).onVideoQualityUpdate(params);
        }
    }
}

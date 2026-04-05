package ru.ok.android.webrtc.listeners.proxy;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.listeners.CallRecordListener;
import ru.ok.android.webrtc.listeners.collection.RecordListenersCollection;

/* JADX INFO: loaded from: classes5.dex */
public final class RecordListenerProxyImpl implements RecordListenersCollection, RecordListenerProxy {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // ru.ok.android.webrtc.listeners.collection.RecordListenersCollection
    public void addRecordListener(CallRecordListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.CallRecordListener
    public void onRecordStarted(CallRecordListener.RecordStartInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallRecordListener) it.next()).onRecordStarted(info);
        }
    }

    @Override // ru.ok.android.webrtc.listeners.CallRecordListener
    public void onRecordStopped(CallRecordListener.RecordStopInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallRecordListener) it.next()).onRecordStopped(info);
        }
    }
}

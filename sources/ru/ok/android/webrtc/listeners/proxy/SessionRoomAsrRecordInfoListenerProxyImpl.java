package ru.ok.android.webrtc.listeners.proxy;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.listeners.CallSessionRoomAsrRecordListener;
import ru.ok.android.webrtc.listeners.collection.SessionRoomAsrRecordInfoListenersCollection;

/* JADX INFO: loaded from: classes5.dex */
public final class SessionRoomAsrRecordInfoListenerProxyImpl implements SessionRoomAsrRecordInfoListenersCollection, SessionRoomAsrRecordListenerProxy {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // ru.ok.android.webrtc.listeners.collection.SessionRoomAsrRecordInfoListenersCollection
    public void addSessionRoomAsrRecordInfoListener(CallSessionRoomAsrRecordListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomAsrRecordListener
    public void onSessionRoomAsrRecordInfo(CallSessionRoomAsrRecordListener.SessionRoomAsrRecordState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallSessionRoomAsrRecordListener) it.next()).onSessionRoomAsrRecordInfo(state);
        }
    }
}

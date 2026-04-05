package ru.ok.android.webrtc.listeners.proxy;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.listeners.CallFingerprintListener;
import ru.ok.android.webrtc.listeners.collection.FingerprintListenersCollection;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public final class FingerprintListenerProxyImpl implements FingerprintListenersCollection, FingerprintListenerProxy {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // ru.ok.android.webrtc.listeners.collection.FingerprintListenersCollection
    public void addFingerprintListener(CallFingerprintListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.CallFingerprintListener
    public void onCallParticipantFingerprint(CallParticipant participant, long j) {
        Intrinsics.checkNotNullParameter(participant, "participant");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallFingerprintListener) it.next()).onCallParticipantFingerprint(participant, j);
        }
    }
}

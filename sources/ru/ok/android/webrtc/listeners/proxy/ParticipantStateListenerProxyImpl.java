package ru.ok.android.webrtc.listeners.proxy;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.listeners.CallParticipantStateListener;
import ru.ok.android.webrtc.listeners.collection.ParticipantStateListenersCollection;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public final class ParticipantStateListenerProxyImpl implements ParticipantStateListenersCollection, ParticipantStateListenerProxy {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // ru.ok.android.webrtc.listeners.collection.ParticipantStateListenersCollection
    public void addParticipantStateListener(CallParticipantStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.CallParticipantStateListener
    public void onStateChanged(CallParticipant.ParticipantId participantId, CallParticipant.ParticipantState newState) {
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        Intrinsics.checkNotNullParameter(newState, "newState");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallParticipantStateListener) it.next()).onStateChanged(participantId, newState);
        }
    }
}

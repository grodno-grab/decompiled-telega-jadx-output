package ru.ok.android.webrtc.listeners.collection;

import ru.ok.android.webrtc.listeners.CallParticipantsListener;

/* JADX INFO: loaded from: classes5.dex */
public interface ParticipantsListenersCollection {
    void addParticipantsListener(CallParticipantsListener callParticipantsListener);

    void removeParticipantsListener(CallParticipantsListener callParticipantsListener);
}

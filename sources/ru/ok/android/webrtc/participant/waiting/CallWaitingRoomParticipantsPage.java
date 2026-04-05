package ru.ok.android.webrtc.participant.waiting;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class CallWaitingRoomParticipantsPage {
    public final List a;
    public final boolean b;
    public final int c;

    public CallWaitingRoomParticipantsPage(List list, int i, boolean z) {
        this.a = list;
        this.c = i;
        this.b = z;
    }

    public List getParticipants() {
        return this.a;
    }

    public boolean hasMore() {
        return this.b;
    }
}

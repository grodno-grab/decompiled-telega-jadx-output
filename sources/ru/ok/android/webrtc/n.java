package ru.ok.android.webrtc;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class n {
    public final boolean a;
    public final List b;
    public final boolean c;

    public n(boolean z, List list, boolean z2) {
        this.a = z;
        this.b = list;
        this.c = z2;
    }

    public final String toString() {
        return "HandleConversationParticipantsResult{isMeRestricted=" + this.a + ", responders=" + this.b + ", callToGroup=" + this.c + '}';
    }
}

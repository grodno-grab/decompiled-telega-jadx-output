package ru.ok.android.webrtc.participant.visible;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class VisibleParticipants {
    public final Set a;
    public final Set b;
    public final Set c;

    public VisibleParticipants(Set set, Set set2, Set set3) {
        this.a = set;
        this.b = set2;
        this.c = set3;
    }

    public Set getParticipantsWithVisibleScreenShare() {
        return this.b;
    }
}

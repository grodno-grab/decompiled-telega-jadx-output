package ru.ok.android.webrtc.participant.media;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class MuteEvent {
    public final Map a;
    public final Set b;

    public MuteEvent(Map map, Set set) {
        this.a = map;
        this.b = set;
    }

    public Map getChangedMediaOptionsState() {
        return this.a;
    }

    public Set getRequestedMedia() {
        return this.b;
    }
}

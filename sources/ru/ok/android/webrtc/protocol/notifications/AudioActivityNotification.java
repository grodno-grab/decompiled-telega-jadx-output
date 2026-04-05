package ru.ok.android.webrtc.protocol.notifications;

import java.util.List;
import java.util.Objects;
import ru.ok.android.webrtc.protocol.RtcNotification;

/* JADX INFO: loaded from: classes5.dex */
public class AudioActivityNotification implements RtcNotification {
    public List participantIds;

    public AudioActivityNotification(List list) {
        if (list == null) {
            throw new IllegalArgumentException("Illegal 'participantIds' value: null");
        }
        this.participantIds = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.participantIds.equals(((AudioActivityNotification) obj).participantIds);
    }

    public int hashCode() {
        return Objects.hash(this.participantIds);
    }

    public String toString() {
        return "AudioActivityNotification{participantIds=" + this.participantIds + '}';
    }
}

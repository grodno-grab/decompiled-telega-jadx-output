package ru.ok.android.webrtc.protocol.notifications;

import java.util.List;
import java.util.Objects;
import ru.ok.android.webrtc.protocol.RtcNotification;

/* JADX INFO: loaded from: classes5.dex */
public class StalledParticipantsNotification implements RtcNotification {
    public List participantIds;

    public StalledParticipantsNotification(List list) {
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
        return this.participantIds.equals(((StalledParticipantsNotification) obj).participantIds);
    }

    public int hashCode() {
        return Objects.hash(this.participantIds);
    }

    public String toString() {
        return "StalledParticipantsNotification{participantIds=" + this.participantIds + '}';
    }
}

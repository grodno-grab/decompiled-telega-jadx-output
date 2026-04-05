package ru.ok.android.webrtc.protocol.notifications;

import java.util.Map;
import java.util.Objects;
import ru.ok.android.webrtc.protocol.RtcNotification;

/* JADX INFO: loaded from: classes5.dex */
public class NetworkStatusNotification implements RtcNotification {
    public final Map networkStatus;

    public NetworkStatusNotification(Map map) {
        if (map == null) {
            throw new IllegalArgumentException("Illegal 'networkStatus' value: null");
        }
        this.networkStatus = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.networkStatus.equals(((NetworkStatusNotification) obj).networkStatus);
    }

    public int hashCode() {
        return Objects.hash(this.networkStatus);
    }

    public String toString() {
        return "NetworkStatusNotification{networkStatus=" + this.networkStatus + '}';
    }
}

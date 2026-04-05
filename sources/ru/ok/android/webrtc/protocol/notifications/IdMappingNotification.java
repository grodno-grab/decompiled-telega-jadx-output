package ru.ok.android.webrtc.protocol.notifications;

import java.util.Map;
import java.util.Objects;
import ru.ok.android.webrtc.protocol.RtcNotification;

/* JADX INFO: loaded from: classes5.dex */
public class IdMappingNotification implements RtcNotification {
    public final Map mapping;

    public IdMappingNotification(Map map) {
        if (map == null) {
            throw new IllegalArgumentException("Illegal 'mapping' value: null");
        }
        this.mapping = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.mapping.equals(((IdMappingNotification) obj).mapping);
    }

    public int hashCode() {
        return Objects.hash(this.mapping);
    }

    public String toString() {
        return "IdMappingsNotification{mapping=" + this.mapping + '}';
    }
}

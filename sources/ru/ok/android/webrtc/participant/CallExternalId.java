package ru.ok.android.webrtc.participant;

import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class CallExternalId {
    public final String a;
    public final Type b;
    public final int c;

    public enum Type {
        UNKNOWN,
        VK,
        ANONYM
    }

    public CallExternalId(String str, Type type, int i) {
        this.a = str;
        this.b = type;
        this.c = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && CallExternalId.class == obj.getClass()) {
            CallExternalId callExternalId = (CallExternalId) obj;
            if (this.a.equals(callExternalId.a) && this.b == callExternalId.b && this.c == callExternalId.c) {
                return true;
            }
        }
        return false;
    }

    public int getDeviceIndex() {
        return this.c;
    }

    public String getId() {
        return this.a;
    }

    public Type getType() {
        return this.b;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, Integer.valueOf(this.c));
    }

    public String toString() {
        return "CallExternalId{id='" + this.a + "', type=" + this.b + ", deviceIndex=" + this.c + '}';
    }
}

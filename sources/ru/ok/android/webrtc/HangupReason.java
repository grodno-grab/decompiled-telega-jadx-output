package ru.ok.android.webrtc;

/* JADX INFO: loaded from: classes5.dex */
public enum HangupReason {
    TIMEOUT,
    BUSY,
    MISSED,
    REJECTED,
    FAILED,
    HUNGUP,
    CANCELED,
    CALL_TIMEOUT,
    REMOVED,
    SERVICE_UNAVAILABLE,
    OBSOLETE_CLIENT;

    public static HangupReason safeValueOf(String str) {
        try {
            return valueOf(str);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return null;
        }
    }
}

package ru.ok.android.webrtc.signaling.hangup;

import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class SignalingHangupReason {
    public static final SignalingHangupReason ANOTHER_DEVICE;
    public static final SignalingHangupReason BANNED;
    public static final SignalingHangupReason BUSY;
    public static final SignalingHangupReason CALL_TIMEOUT;
    public static final SignalingHangupReason CANCELED;
    public static final Companion Companion;
    public static final SignalingHangupReason FAILED;
    public static final SignalingHangupReason HUNGUP;
    public static final SignalingHangupReason KILLED;
    public static final SignalingHangupReason MISSED;
    public static final SignalingHangupReason REJECTED;
    public static final SignalingHangupReason REMOVED;
    public static final SignalingHangupReason TIMEOUT;
    public static final /* synthetic */ SignalingHangupReason[] b;
    public static final /* synthetic */ EnumEntries c;
    public final String a;

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final SignalingHangupReason getFromSignalingKey(String str) {
            Object next;
            Iterator<E> it = SignalingHangupReason.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((SignalingHangupReason) next).getKey(), str)) {
                    break;
                }
            }
            return (SignalingHangupReason) next;
        }
    }

    static {
        SignalingHangupReason signalingHangupReason = new SignalingHangupReason("CANCELED", 0, "CANCELED");
        CANCELED = signalingHangupReason;
        SignalingHangupReason signalingHangupReason2 = new SignalingHangupReason("REJECTED", 1, "REJECTED");
        REJECTED = signalingHangupReason2;
        SignalingHangupReason signalingHangupReason3 = new SignalingHangupReason("HUNGUP", 2, "HUNGUP");
        HUNGUP = signalingHangupReason3;
        SignalingHangupReason signalingHangupReason4 = new SignalingHangupReason("MISSED", 3, "MISSED");
        MISSED = signalingHangupReason4;
        SignalingHangupReason signalingHangupReason5 = new SignalingHangupReason("TIMEOUT", 4, "TIMEOUT");
        TIMEOUT = signalingHangupReason5;
        SignalingHangupReason signalingHangupReason6 = new SignalingHangupReason("BUSY", 5, "BUSY");
        BUSY = signalingHangupReason6;
        SignalingHangupReason signalingHangupReason7 = new SignalingHangupReason("FAILED", 6, "FAILED");
        FAILED = signalingHangupReason7;
        SignalingHangupReason signalingHangupReason8 = new SignalingHangupReason("REMOVED", 7, "REMOVED");
        REMOVED = signalingHangupReason8;
        SignalingHangupReason signalingHangupReason9 = new SignalingHangupReason("BANNED", 8, "BANNED");
        BANNED = signalingHangupReason9;
        SignalingHangupReason signalingHangupReason10 = new SignalingHangupReason("ANOTHER_DEVICE", 9, "ANOTHER_DEVICE");
        ANOTHER_DEVICE = signalingHangupReason10;
        SignalingHangupReason signalingHangupReason11 = new SignalingHangupReason("KILLED", 10, "KILLED");
        KILLED = signalingHangupReason11;
        SignalingHangupReason signalingHangupReason12 = new SignalingHangupReason("CALL_TIMEOUT", 11, "CALL_TIMEOUT");
        CALL_TIMEOUT = signalingHangupReason12;
        SignalingHangupReason[] signalingHangupReasonArr = {signalingHangupReason, signalingHangupReason2, signalingHangupReason3, signalingHangupReason4, signalingHangupReason5, signalingHangupReason6, signalingHangupReason7, signalingHangupReason8, signalingHangupReason9, signalingHangupReason10, signalingHangupReason11, signalingHangupReason12};
        b = signalingHangupReasonArr;
        c = EnumEntriesKt.enumEntries(signalingHangupReasonArr);
        Companion = new Companion(null);
    }

    public SignalingHangupReason(String str, int i, String str2) {
        this.a = str2;
    }

    public static EnumEntries getEntries() {
        return c;
    }

    public static final SignalingHangupReason getFromSignalingKey(String str) {
        return Companion.getFromSignalingKey(str);
    }

    public static SignalingHangupReason valueOf(String str) {
        return (SignalingHangupReason) Enum.valueOf(SignalingHangupReason.class, str);
    }

    public static SignalingHangupReason[] values() {
        return (SignalingHangupReason[]) b.clone();
    }

    public final String getKey() {
        return this.a;
    }
}

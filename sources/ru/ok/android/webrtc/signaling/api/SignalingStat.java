package ru.ok.android.webrtc.signaling.api;

import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public interface SignalingStat {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SignalingEventType {
        public static final SignalingEventType CONNECTED;
        public static final SignalingEventType FAILED_BY_EXCEPTION;
        public static final SignalingEventType FAILED_BY_PINGS;
        public static final SignalingEventType RECONNECTED;
        public static final SignalingEventType RESTART;
        public static final SignalingEventType TIMEOUT;
        public static final /* synthetic */ SignalingEventType[] a;
        public static final /* synthetic */ EnumEntries b;

        static {
            SignalingEventType signalingEventType = new SignalingEventType("RESTART", 0);
            RESTART = signalingEventType;
            SignalingEventType signalingEventType2 = new SignalingEventType("CONNECTED", 1);
            CONNECTED = signalingEventType2;
            SignalingEventType signalingEventType3 = new SignalingEventType("RECONNECTED", 2);
            RECONNECTED = signalingEventType3;
            SignalingEventType signalingEventType4 = new SignalingEventType("FAILED_BY_PINGS", 3);
            FAILED_BY_PINGS = signalingEventType4;
            SignalingEventType signalingEventType5 = new SignalingEventType("FAILED_BY_EXCEPTION", 4);
            FAILED_BY_EXCEPTION = signalingEventType5;
            SignalingEventType signalingEventType6 = new SignalingEventType("TIMEOUT", 5);
            TIMEOUT = signalingEventType6;
            SignalingEventType[] signalingEventTypeArr = {signalingEventType, signalingEventType2, signalingEventType3, signalingEventType4, signalingEventType5, signalingEventType6};
            a = signalingEventTypeArr;
            b = EnumEntriesKt.enumEntries(signalingEventTypeArr);
        }

        public SignalingEventType(String str, int i) {
        }

        public static SignalingEventType valueOf(String str) {
            return (SignalingEventType) Enum.valueOf(SignalingEventType.class, str);
        }

        public static SignalingEventType[] values() {
            return (SignalingEventType[]) a.clone();
        }
    }

    public static final class SignalingType {
        public final String a;
        public final String b;
        public final String c;
        public final String d;
        public final String e;
        public final String f;

        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[SignalingEventType.values().length];
                try {
                    iArr[SignalingEventType.RESTART.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SignalingEventType.CONNECTED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SignalingEventType.RECONNECTED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[SignalingEventType.FAILED_BY_PINGS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[SignalingEventType.FAILED_BY_EXCEPTION.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[SignalingEventType.TIMEOUT.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public SignalingType(String restart, String connected, String reconnected, String failedByPings, String failedByException, String timeout) {
            Intrinsics.checkNotNullParameter(restart, "restart");
            Intrinsics.checkNotNullParameter(connected, "connected");
            Intrinsics.checkNotNullParameter(reconnected, "reconnected");
            Intrinsics.checkNotNullParameter(failedByPings, "failedByPings");
            Intrinsics.checkNotNullParameter(failedByException, "failedByException");
            Intrinsics.checkNotNullParameter(timeout, "timeout");
            this.a = restart;
            this.b = connected;
            this.c = reconnected;
            this.d = failedByPings;
            this.e = failedByException;
            this.f = timeout;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SignalingType)) {
                return false;
            }
            SignalingType signalingType = (SignalingType) obj;
            return Intrinsics.areEqual(this.a, signalingType.a) && Intrinsics.areEqual(this.b, signalingType.b) && Intrinsics.areEqual(this.c, signalingType.c) && Intrinsics.areEqual(this.d, signalingType.d) && Intrinsics.areEqual(this.e, signalingType.e) && Intrinsics.areEqual(this.f, signalingType.f);
        }

        public final String getEventByType(SignalingEventType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
                case 1:
                    return this.a;
                case 2:
                    return this.b;
                case 3:
                    return this.c;
                case 4:
                    return this.d;
                case 5:
                    return this.e;
                case 6:
                    return this.f;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public int hashCode() {
            return this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
        }

        public String toString() {
            return "SignalingType(restart=" + this.a + ", connected=" + this.b + ", reconnected=" + this.c + ", failedByPings=" + this.d + ", failedByException=" + this.e + ", timeout=" + this.f + ")";
        }
    }

    void onCommandSent(SignalingType signalingType, String str, boolean z);

    void onConnect(SignalingType signalingType);

    void onConnected(SignalingType signalingType);

    void onDisconnectedSuccessfully(SignalingType signalingType);

    void onFailedByException(SignalingType signalingType, Throwable th);

    void onFailedByPings(SignalingType signalingType);

    void onMessageReceived(SignalingType signalingType, String str, boolean z);

    void onRestart(SignalingType signalingType);

    void onTimeout(SignalingType signalingType);
}

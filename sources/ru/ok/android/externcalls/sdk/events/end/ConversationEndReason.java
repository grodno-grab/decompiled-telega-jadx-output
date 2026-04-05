package ru.ok.android.externcalls.sdk.events.end;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.exception.CallTerminatingException;
import ru.ok.android.externcalls.sdk.exception.Domain;

/* JADX INFO: compiled from: ConversationEndReason.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface ConversationEndReason {
    String getKey();

    /* JADX INFO: compiled from: ConversationEndReason.kt */
    public static final class Hangup implements ConversationEndReason {
        public static final Hangup INSTANCE = new Hangup();
        private static final String key = "hangup";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Hangup);
        }

        public int hashCode() {
            return -1867725132;
        }

        public String toString() {
            return "Hangup";
        }

        private Hangup() {
        }

        @Override // ru.ok.android.externcalls.sdk.events.end.ConversationEndReason
        public String getKey() {
            return key;
        }
    }

    /* JADX INFO: compiled from: ConversationEndReason.kt */
    public static final class EndedForAll implements ConversationEndReason {
        public static final EndedForAll INSTANCE = new EndedForAll();
        private static final String key = "hangup";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof EndedForAll);
        }

        public int hashCode() {
            return 1468058539;
        }

        public String toString() {
            return "EndedForAll";
        }

        private EndedForAll() {
        }

        @Override // ru.ok.android.externcalls.sdk.events.end.ConversationEndReason
        public String getKey() {
            return key;
        }
    }

    /* JADX INFO: compiled from: ConversationEndReason.kt */
    public static final class Canceled implements ConversationEndReason {
        public static final Canceled INSTANCE = new Canceled();
        private static final String key = "canceled";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Canceled);
        }

        public int hashCode() {
            return 284189440;
        }

        public String toString() {
            return "Canceled";
        }

        private Canceled() {
        }

        @Override // ru.ok.android.externcalls.sdk.events.end.ConversationEndReason
        public String getKey() {
            return key;
        }
    }

    /* JADX INFO: compiled from: ConversationEndReason.kt */
    public static final class Rejected implements ConversationEndReason {
        public static final Rejected INSTANCE = new Rejected();
        private static final String key = "rejected";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Rejected);
        }

        public int hashCode() {
            return -201133339;
        }

        public String toString() {
            return "Rejected";
        }

        private Rejected() {
        }

        @Override // ru.ok.android.externcalls.sdk.events.end.ConversationEndReason
        public String getKey() {
            return key;
        }
    }

    /* JADX INFO: compiled from: ConversationEndReason.kt */
    public static final class Missed implements ConversationEndReason {
        public static final Missed INSTANCE = new Missed();
        private static final String key = "missed";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Missed);
        }

        public int hashCode() {
            return -1717031230;
        }

        public String toString() {
            return "Missed";
        }

        private Missed() {
        }

        @Override // ru.ok.android.externcalls.sdk.events.end.ConversationEndReason
        public String getKey() {
            return key;
        }
    }

    /* JADX INFO: compiled from: ConversationEndReason.kt */
    public static final class Busy implements ConversationEndReason {
        public static final Busy INSTANCE = new Busy();
        private static final String key = "busy";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Busy);
        }

        public int hashCode() {
            return -1199866912;
        }

        public String toString() {
            return "Busy";
        }

        private Busy() {
        }

        @Override // ru.ok.android.externcalls.sdk.events.end.ConversationEndReason
        public String getKey() {
            return key;
        }
    }

    /* JADX INFO: compiled from: ConversationEndReason.kt */
    public static final class RemovedFromCall implements ConversationEndReason {
        public static final RemovedFromCall INSTANCE = new RemovedFromCall();
        private static final String key = "removed";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof RemovedFromCall);
        }

        public int hashCode() {
            return 354659681;
        }

        public String toString() {
            return "RemovedFromCall";
        }

        private RemovedFromCall() {
        }

        @Override // ru.ok.android.externcalls.sdk.events.end.ConversationEndReason
        public String getKey() {
            return key;
        }
    }

    /* JADX INFO: compiled from: ConversationEndReason.kt */
    public static final class Banned implements ConversationEndReason {
        public static final Banned INSTANCE = new Banned();
        private static final String key = "banned";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Banned);
        }

        public int hashCode() {
            return -2039493819;
        }

        public String toString() {
            return "Banned";
        }

        private Banned() {
        }

        @Override // ru.ok.android.externcalls.sdk.events.end.ConversationEndReason
        public String getKey() {
            return key;
        }
    }

    /* JADX INFO: compiled from: ConversationEndReason.kt */
    public static final class AcceptedOnAnotherDevice implements ConversationEndReason {
        public static final AcceptedOnAnotherDevice INSTANCE = new AcceptedOnAnotherDevice();
        private static final String key = "another_device";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AcceptedOnAnotherDevice);
        }

        public int hashCode() {
            return 941556652;
        }

        public String toString() {
            return "AcceptedOnAnotherDevice";
        }

        private AcceptedOnAnotherDevice() {
        }

        @Override // ru.ok.android.externcalls.sdk.events.end.ConversationEndReason
        public String getKey() {
            return key;
        }
    }

    /* JADX INFO: compiled from: ConversationEndReason.kt */
    public static final class ConversationAlreadyEnded implements ConversationEndReason {
        public static final ConversationAlreadyEnded INSTANCE = new ConversationAlreadyEnded();
        private static final String key = "canceled";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ConversationAlreadyEnded);
        }

        public int hashCode() {
            return -513124916;
        }

        public String toString() {
            return "ConversationAlreadyEnded";
        }

        private ConversationAlreadyEnded() {
        }

        @Override // ru.ok.android.externcalls.sdk.events.end.ConversationEndReason
        public String getKey() {
            return key;
        }
    }

    /* JADX INFO: compiled from: ConversationEndReason.kt */
    public static final class CallTimeout implements ConversationEndReason {
        public static final CallTimeout INSTANCE = new CallTimeout();
        private static final String key = "timeout";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof CallTimeout);
        }

        public int hashCode() {
            return 746379612;
        }

        public String toString() {
            return "CallTimeout";
        }

        private CallTimeout() {
        }

        @Override // ru.ok.android.externcalls.sdk.events.end.ConversationEndReason
        public String getKey() {
            return key;
        }
    }

    /* JADX INFO: compiled from: ConversationEndReason.kt */
    public static final class Error implements ConversationEndReason {
        private final String key;
        private final Throwable throwable;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Error) && Intrinsics.areEqual(this.throwable, ((Error) obj).throwable);
        }

        public int hashCode() {
            return this.throwable.hashCode();
        }

        public String toString() {
            return "Error(throwable=" + this.throwable + ")";
        }

        public Error(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.throwable = throwable;
            this.key = "error";
        }

        @Override // ru.ok.android.externcalls.sdk.events.end.ConversationEndReason
        public String getKey() {
            return this.key;
        }

        public final String reasonAsStatString() {
            Throwable th = this.throwable;
            return th instanceof CallTerminatingException ? ((CallTerminatingException) th).asString() : new CallTerminatingException.Builder(Domain.UNKNOWN, th).build().asString();
        }
    }

    /* JADX INFO: compiled from: ConversationEndReason.kt */
    public static final class ObsoleteClient implements ConversationEndReason {
        private final String explanationHtml;
        private final String key = "failed";

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ObsoleteClient) && Intrinsics.areEqual(this.explanationHtml, ((ObsoleteClient) obj).explanationHtml);
        }

        public int hashCode() {
            String str = this.explanationHtml;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "ObsoleteClient(explanationHtml=" + this.explanationHtml + ")";
        }

        public ObsoleteClient(String str) {
            this.explanationHtml = str;
        }

        @Override // ru.ok.android.externcalls.sdk.events.end.ConversationEndReason
        public String getKey() {
            return this.key;
        }
    }

    /* JADX INFO: compiled from: ConversationEndReason.kt */
    public static final class SignalingTimeout implements ConversationEndReason {
        public static final SignalingTimeout INSTANCE = new SignalingTimeout();
        private static final String key = "timeout";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SignalingTimeout);
        }

        public int hashCode() {
            return -269234386;
        }

        public String toString() {
            return "SignalingTimeout";
        }

        private SignalingTimeout() {
        }

        @Override // ru.ok.android.externcalls.sdk.events.end.ConversationEndReason
        public String getKey() {
            return key;
        }
    }

    /* JADX INFO: compiled from: ConversationEndReason.kt */
    public static final class PeerConnectionTimeout implements ConversationEndReason {
        public static final PeerConnectionTimeout INSTANCE = new PeerConnectionTimeout();
        private static final String key = "timeout";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof PeerConnectionTimeout);
        }

        public int hashCode() {
            return -303820710;
        }

        public String toString() {
            return "PeerConnectionTimeout";
        }

        private PeerConnectionTimeout() {
        }

        @Override // ru.ok.android.externcalls.sdk.events.end.ConversationEndReason
        public String getKey() {
            return key;
        }
    }

    /* JADX INFO: compiled from: ConversationEndReason.kt */
    public static final class Unknown implements ConversationEndReason {
        public static final Unknown INSTANCE = new Unknown();
        private static final String key = "failed";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Unknown);
        }

        public int hashCode() {
            return 1252320515;
        }

        public String toString() {
            return "Unknown";
        }

        private Unknown() {
        }

        @Override // ru.ok.android.externcalls.sdk.events.end.ConversationEndReason
        public String getKey() {
            return key;
        }
    }
}

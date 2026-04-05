package ru.dahl.messenger;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TelegaException.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class TelegaException extends Exception {
    public /* synthetic */ TelegaException(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private TelegaException(String str) {
        super(str);
    }

    /* JADX INFO: compiled from: TelegaException.kt */
    public static final class UserNotFound extends TelegaException {
        /* JADX WARN: Multi-variable type inference failed */
        public UserNotFound() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public UserNotFound(String str) {
            super(str, null);
        }

        public /* synthetic */ UserNotFound(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: TelegaException.kt */
    public static final class OldAppVersion extends TelegaException {
        /* JADX WARN: Multi-variable type inference failed */
        public OldAppVersion() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public OldAppVersion(String str) {
            super(str, null);
        }

        public /* synthetic */ OldAppVersion(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: TelegaException.kt */
    public static final class CalleeUnreachable extends TelegaException {
        /* JADX WARN: Multi-variable type inference failed */
        public CalleeUnreachable() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public CalleeUnreachable(String str) {
            super(str, null);
        }

        public /* synthetic */ CalleeUnreachable(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: TelegaException.kt */
    public static final class RequestCanceled extends TelegaException {
        /* JADX WARN: Multi-variable type inference failed */
        public RequestCanceled() {
            super(null, 0 == true ? 1 : 0);
        }
    }
}

package ru.ok.android.externcalls.sdk.exception;

import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallTerminatingException.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallTerminatingException extends Throwable {
    private final Throwable cause;
    private final Integer code;
    private final Domain domain;
    private final String message;
    private final SubDomain subDomain;

    public /* synthetic */ CallTerminatingException(Domain domain, String str, SubDomain subDomain, Integer num, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(domain, str, subDomain, num, th);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    private CallTerminatingException(Domain domain, String str, SubDomain subDomain, Integer num, Throwable th) {
        super(str, th);
        this.domain = domain;
        this.message = str;
        this.subDomain = subDomain;
        this.code = num;
        this.cause = th;
    }

    /* JADX INFO: compiled from: CallTerminatingException.kt */
    public static final class Builder {
        private final Throwable cause;
        private Integer code;
        private final Domain domain;
        private final String message;
        private SubDomain subDomain;

        public Builder(Domain domain, Throwable th, String str) {
            Intrinsics.checkNotNullParameter(domain, "domain");
            this.domain = domain;
            this.cause = th;
            this.message = str;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(Domain domain, Throwable cause) {
            this(domain, cause, cause.getMessage());
            Intrinsics.checkNotNullParameter(domain, "domain");
            Intrinsics.checkNotNullParameter(cause, "cause");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(Domain domain, String message) {
            this(domain, null, message);
            Intrinsics.checkNotNullParameter(domain, "domain");
            Intrinsics.checkNotNullParameter(message, "message");
        }

        public final Builder setSubDomain(SubDomain subDomain) {
            Intrinsics.checkNotNullParameter(subDomain, "subDomain");
            this.subDomain = subDomain;
            return this;
        }

        public final Builder setCode(int i) {
            this.code = Integer.valueOf(i);
            return this;
        }

        public final CallTerminatingException build() {
            return new CallTerminatingException(this.domain, this.message, this.subDomain, this.code, this.cause, null);
        }
    }

    public final String asString() {
        StringBuilder sb = new StringBuilder();
        String strName = this.domain.name();
        Locale locale = Locale.ROOT;
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        appendSection(sb, lowerCase);
        SubDomain subDomain = this.subDomain;
        if (subDomain != null) {
            String lowerCase2 = subDomain.name().toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            appendSection(sb, lowerCase2);
        }
        Integer num = this.code;
        if (num != null) {
            appendSection(sb, Integer.valueOf(num.intValue()));
        }
        String message = getMessage();
        if (message == null) {
            message = String.valueOf(getCause());
        }
        sb.append(message);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final StringBuilder appendSection(StringBuilder sb, Object obj) {
        sb.append(obj);
        sb.append(':');
        return sb;
    }
}

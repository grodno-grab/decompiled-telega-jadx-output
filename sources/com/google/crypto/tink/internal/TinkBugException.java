package com.google.crypto.tink.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class TinkBugException extends RuntimeException {

    public interface ThrowingSupplier {
        Object get();
    }

    public TinkBugException(String str) {
        super(str);
    }

    public TinkBugException(String str, Throwable th) {
        super(str, th);
    }

    public TinkBugException(Throwable th) {
        super(th);
    }

    public static Object exceptionIsBug(ThrowingSupplier throwingSupplier) {
        try {
            return throwingSupplier.get();
        } catch (Exception e) {
            throw new TinkBugException(e);
        }
    }
}

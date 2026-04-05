package io.github.aakira.napier;

import io.github.aakira.napier.atomic.AtomicMutableList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Napier.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class Napier {
    public static final Napier INSTANCE = new Napier();
    private static final AtomicMutableList baseArray = new AtomicMutableList();

    private Napier() {
    }

    public final void base(Antilog antilog) {
        Intrinsics.checkNotNullParameter(antilog, "antilog");
        AtomicMutableList.add$default(baseArray, antilog, 0, 2, null);
    }

    public final boolean isEnable(LogLevel priority, String str) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        AtomicMutableList atomicMutableList = baseArray;
        if (atomicMutableList != null && atomicMutableList.isEmpty()) {
            return false;
        }
        Iterator<E> it = atomicMutableList.iterator();
        while (it.hasNext()) {
            if (((Antilog) it.next()).isEnable(priority, str)) {
                return true;
            }
        }
        return false;
    }

    public final void rawLog(LogLevel priority, String str, Throwable th, String str2) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        Iterator<E> it = baseArray.iterator();
        while (it.hasNext()) {
            ((Antilog) it.next()).rawLog$napier_release(priority, str, th, str2);
        }
    }

    public static /* synthetic */ void d$default(Napier napier, String str, Throwable th, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        napier.d(str, th, str2);
    }

    public final void d(String message, Throwable th, String str) {
        Intrinsics.checkNotNullParameter(message, "message");
        log(LogLevel.DEBUG, str, th, message);
    }

    public static /* synthetic */ void w$default(Napier napier, String str, Throwable th, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        napier.w(str, th, str2);
    }

    public final void w(String message, Throwable th, String str) {
        Intrinsics.checkNotNullParameter(message, "message");
        log(LogLevel.WARNING, str, th, message);
    }

    public static /* synthetic */ void e$default(Napier napier, String str, Throwable th, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        napier.e(str, th, str2);
    }

    public final void e(String message, Throwable th, String str) {
        Intrinsics.checkNotNullParameter(message, "message");
        log(LogLevel.ERROR, str, th, message);
    }

    public final void log(LogLevel priority, String str, Throwable th, String message) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(message, "message");
        if (isEnable(priority, str)) {
            rawLog(priority, str, th, message);
        }
    }
}

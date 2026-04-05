package ru.ok.tracer.base.stacktrace;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.util.IdentityHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThrowableUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ThrowableUtils {
    public static final void appendStackTraceTo(Throwable th, Appendable out) throws IOException {
        Intrinsics.checkNotNullParameter(th, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        StackTraceElement[] stackTrace = th.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "stackTrace");
        appendStackTraceTo$default(th, out, 0, null, stackTrace, 0, new IdentityHashMap(), 22, null);
    }

    static /* synthetic */ void appendStackTraceTo$default(Throwable th, Appendable appendable, int i, String str, StackTraceElement[] stackTraceElementArr, int i2, Map map, int i3, Object obj) throws IOException {
        appendStackTraceTo(th, appendable, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? "" : str, stackTraceElementArr, (i3 & 16) != 0 ? 0 : i2, map);
    }

    private static final void appendStackTraceTo(Throwable th, Appendable appendable, int i, String str, StackTraceElement[] stackTraceElementArr, int i2, Map map) throws IOException {
        if (map.containsKey(th)) {
            Appendable appendableAppend = appendIndent(appendable, 1).append("[CIRCULAR REFERENCE: ").append(th.toString()).append("]");
            Intrinsics.checkNotNullExpressionValue(appendableAppend, "out.appendIndent(1)\n    …s.toString()).append(\"]\")");
            Intrinsics.checkNotNullExpressionValue(appendableAppend.append('\n'), "append('\\n')");
            return;
        }
        plusAssign(map, th);
        Appendable appendableAppend2 = appendIndent(appendable, i).append(str).append(th.toString());
        Intrinsics.checkNotNullExpressionValue(appendableAppend2, "out.appendIndent(indent)…).append(this.toString())");
        Intrinsics.checkNotNullExpressionValue(appendableAppend2.append('\n'), "append('\\n')");
        int iFramesRepeat = framesRepeat(th, stackTraceElementArr);
        int length = iFramesRepeat > 0 ? iFramesRepeat : stackTraceElementArr.length - i2;
        for (int i3 = 0; i3 < length; i3++) {
            appendTo$default(stackTraceElementArr[i3], appendable, i + 1, null, 4, null);
        }
        if (iFramesRepeat > 0) {
            Appendable appendableAppend3 = appendIndent(appendable, i + 1).append("... ").append(String.valueOf(iFramesRepeat)).append(" calls repeat");
            Intrinsics.checkNotNullExpressionValue(appendableAppend3, "out.appendIndent(indent …).append(\" calls repeat\")");
            Intrinsics.checkNotNullExpressionValue(appendableAppend3.append('\n'), "append('\\n')");
        } else if (i2 != 0) {
            Appendable appendableAppend4 = appendIndent(appendable, i + 1).append("... ").append(String.valueOf(i2)).append(" more");
            Intrinsics.checkNotNullExpressionValue(appendableAppend4, "out.appendIndent(indent …String()).append(\" more\")");
            Intrinsics.checkNotNullExpressionValue(appendableAppend4.append('\n'), "append('\\n')");
        }
        Throwable[] suppressed = th.getSuppressed();
        Intrinsics.checkNotNullExpressionValue(suppressed, "suppressed");
        for (Throwable supp : suppressed) {
            StackTraceElement[] suppTrace = supp.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(supp, "supp");
            Intrinsics.checkNotNullExpressionValue(suppTrace, "suppTrace");
            appendStackTraceTo(supp, appendable, i + 1, "Suppressed: ", suppTrace, framesInCommon(stackTraceElementArr, suppTrace), map);
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            StackTraceElement[] causeTrace = cause.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(causeTrace, "causeTrace");
            appendStackTraceTo(cause, appendable, i, "Caused by: ", causeTrace, framesInCommon(stackTraceElementArr, causeTrace), map);
        }
    }

    private static final int framesRepeat(Throwable th, StackTraceElement[] stackTraceElementArr) {
        if (th instanceof StackOverflowError) {
            StackTraceElement stackTraceElement = stackTraceElementArr[0];
            int length = stackTraceElementArr.length;
            for (int i = 1; i < length; i++) {
                if (Intrinsics.areEqual(stackTraceElement, stackTraceElementArr[i])) {
                    return i;
                }
            }
        }
        return 0;
    }

    public static /* synthetic */ void appendTo$default(StackTraceElement stackTraceElement, Appendable appendable, int i, String str, int i2, Object obj) throws IOException {
        if ((i2 & 2) != 0) {
            i = 1;
        }
        if ((i2 & 4) != 0) {
            str = "at ";
        }
        appendTo(stackTraceElement, appendable, i, str);
    }

    public static final void appendTo(StackTraceElement stackTraceElement, Appendable out, int i, String prefix) throws IOException {
        String fileName;
        Intrinsics.checkNotNullParameter(stackTraceElement, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        appendIndent(out, i).append(prefix);
        if (stackTraceElement.isNativeMethod()) {
            fileName = "Native Method";
        } else {
            fileName = stackTraceElement.getFileName();
            if (fileName == null) {
                fileName = "Unknown Source";
            }
        }
        out.append(stackTraceElement.getClassName()).append(".").append(stackTraceElement.getMethodName()).append("(").append(fileName);
        if (stackTraceElement.getLineNumber() >= 0) {
            out.append(StringUtils.PROCESS_POSTFIX_DELIMITER).append(String.valueOf(stackTraceElement.getLineNumber()));
        }
        Appendable appendableAppend = out.append(")");
        Intrinsics.checkNotNullExpressionValue(appendableAppend, "out.append(\")\")");
        Intrinsics.checkNotNullExpressionValue(appendableAppend.append('\n'), "append('\\n')");
    }

    private static final Appendable appendIndent(Appendable appendable, int i) throws IOException {
        for (int i2 = 0; i2 < i; i2++) {
            appendable.append("\t");
        }
        return appendable;
    }

    private static final int framesInCommon(StackTraceElement[] stackTraceElementArr, StackTraceElement[] stackTraceElementArr2) {
        int lastIndex = ArraysKt.getLastIndex(stackTraceElementArr);
        for (int lastIndex2 = ArraysKt.getLastIndex(stackTraceElementArr2); lastIndex >= 0 && lastIndex2 >= 0 && Intrinsics.areEqual(stackTraceElementArr[lastIndex], stackTraceElementArr2[lastIndex2]); lastIndex2--) {
            lastIndex--;
        }
        return ArraysKt.getLastIndex(stackTraceElementArr) - lastIndex;
    }

    private static final void plusAssign(Map map, Object obj) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.put(obj, Unit.INSTANCE);
    }
}

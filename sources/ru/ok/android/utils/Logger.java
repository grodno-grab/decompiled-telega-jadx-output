package ru.ok.android.utils;

import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Logger {
    private static volatile boolean logToFile = false;
    private static volatile boolean loggingEnable = false;

    public static void d(String str, Object... objArr) {
        if (isLoggingEnable()) {
            try {
                d(String.format(str, objArr));
            } catch (Exception unused) {
                d(str);
            }
        }
    }

    public static void e(String str, Object... objArr) {
        if (isLoggingEnable()) {
            try {
                e(String.format(str, objArr));
            } catch (Exception unused) {
                e(str);
            }
        }
    }

    public static boolean isLoggingEnable() {
        return loggingEnable;
    }

    public static boolean isLogToFile() {
        if (logToFile) {
            Log.e(Logger.class.getSimpleName(), "Unable to write file log: fileLogger is null");
            return false;
        }
        return logToFile;
    }

    public static void e(String str) {
        if (isLoggingEnable()) {
            e((Throwable) null, str);
        }
    }

    public static void d(String str) {
        if (isLoggingEnable()) {
            Log.d(buildTag("d"), buildMessageString("d", str));
            if (isLogToFile()) {
                throw null;
            }
        }
    }

    public static void w(String str) {
        if (isLoggingEnable()) {
            Log.w(buildTag("w"), buildMessageString("w", str));
            if (isLogToFile()) {
                throw null;
            }
        }
    }

    public static void e(Throwable th, String str) {
        if (isLoggingEnable()) {
            Log.e(buildTag("e"), buildMessageString("e", str), th);
            if (isLogToFile()) {
                throw null;
            }
        }
    }

    public static void v(String str) {
        if (isLoggingEnable()) {
            Log.v(buildTag("v"), buildMessageString("v", str));
            if (isLogToFile()) {
                throw null;
            }
        }
    }

    public static void v(String str, Object... objArr) {
        if (isLoggingEnable()) {
            try {
                v(String.format(str, objArr));
            } catch (Exception unused) {
                v(str);
            }
        }
    }

    private static String buildTag(String str) {
        return Thread.currentThread().getName() + ": " + trace(str).getClassName();
    }

    private static String buildMessageString(String str, String str2) {
        StackTraceElement stackTraceElementTrace = trace(str);
        return stackTraceElementTrace.getMethodName() + " (" + stackTraceElementTrace.getLineNumber() + "): " + str2;
    }

    private static StackTraceElement trace(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int i = 0;
        boolean z = false;
        while (i < stackTrace.length) {
            boolean zEquals = stackTrace[i].getMethodName().equals(str);
            boolean z2 = "log".equals(stackTrace[i].getMethodName()) || "log$default".equals(stackTrace[i].getMethodName()) || "e".equals(stackTrace[i].getMethodName()) || "d".equals(stackTrace[i].getMethodName()) || "w".equals(stackTrace[i].getMethodName());
            if (z && !zEquals && !z2) {
                break;
            }
            z = zEquals || z2;
            i++;
        }
        return stackTrace[i];
    }
}

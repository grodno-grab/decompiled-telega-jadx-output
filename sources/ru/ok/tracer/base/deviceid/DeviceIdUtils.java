package ru.ok.tracer.base.deviceid;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceIdUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class DeviceIdUtils {
    private static volatile String cachedDeviceId;
    private static final Object deviceIdLock = new Object();

    public static final String getDeviceId(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = cachedDeviceId;
        if (str != null) {
            return str;
        }
        synchronized (deviceIdLock) {
            String str2 = cachedDeviceId;
            if (str2 != null) {
                return str2;
            }
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            String strLoadDeviceId = loadDeviceId(applicationContext);
            cachedDeviceId = strLoadDeviceId;
            return strLoadDeviceId;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final java.lang.String loadDeviceId(android.content.Context r8) {
        /*
            r0 = 0
            java.lang.String r1 = "tracer"
            android.content.SharedPreferences r0 = r8.getSharedPreferences(r1, r0)
            java.lang.String r2 = "device_id"
            r3 = 0
            java.lang.String r4 = r0.getString(r2, r3)
            if (r4 != 0) goto L13
            java.lang.String r5 = "00000000-0000-0000-0000-000000000000"
            goto L14
        L13:
            r5 = r4
        L14:
            java.io.File r8 = r8.getFilesDir()     // Catch: java.io.IOException -> L8e
            java.lang.String r6 = "context.filesDir"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r6)     // Catch: java.io.IOException -> L8e
            java.io.File r8 = kotlin.io.FilesKt.resolve(r8, r1)     // Catch: java.io.IOException -> L8e
            java.io.File r8 = ru.ok.tracer.base.io.FileUtils.mkdirsChecked(r8)     // Catch: java.io.IOException -> L8e
            java.lang.String r1 = "device_id.txt"
            java.io.File r8 = kotlin.io.FilesKt.resolve(r8, r1)
            boolean r1 = r8.exists()
            if (r1 != 0) goto L33
        L31:
            r1 = r3
            goto L46
        L33:
            r1 = 1
            java.lang.String r1 = kotlin.io.FilesKt.readText$default(r8, r3, r1, r3)     // Catch: java.io.IOException -> L31
            java.lang.CharSequence r1 = kotlin.text.StringsKt.trim(r1)     // Catch: java.io.IOException -> L31
            java.lang.String r1 = r1.toString()     // Catch: java.io.IOException -> L31
            int r6 = r1.length()     // Catch: java.io.IOException -> L31
            if (r6 <= 0) goto L31
        L46:
            if (r1 == 0) goto L49
            return r1
        L49:
            if (r4 != 0) goto L59
            java.util.UUID r1 = java.util.UUID.randomUUID()
            java.lang.String r1 = r1.toString()
            java.lang.String r6 = "randomUUID().toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r6)
            goto L5a
        L59:
            r1 = r4
        L5a:
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L8e
            r6.<init>(r8)     // Catch: java.io.IOException -> L8e
            java.nio.charset.Charset r8 = kotlin.text.Charsets.UTF_8     // Catch: java.lang.Throwable -> L87
            byte[] r8 = r1.getBytes(r8)     // Catch: java.lang.Throwable -> L87
            java.lang.String r7 = "this as java.lang.String).getBytes(charset)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r7)     // Catch: java.lang.Throwable -> L87
            r6.write(r8)     // Catch: java.lang.Throwable -> L87
            java.io.FileDescriptor r8 = r6.getFD()     // Catch: java.lang.Throwable -> L87
            r8.sync()     // Catch: java.lang.Throwable -> L87
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L87
            kotlin.io.CloseableKt.closeFinally(r6, r3)     // Catch: java.io.IOException -> L8e
            if (r4 == 0) goto L86
            android.content.SharedPreferences$Editor r8 = r0.edit()
            android.content.SharedPreferences$Editor r8 = r8.remove(r2)
            r8.apply()
        L86:
            return r1
        L87:
            r8 = move-exception
            throw r8     // Catch: java.lang.Throwable -> L89
        L89:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r6, r8)     // Catch: java.io.IOException -> L8e
            throw r0     // Catch: java.io.IOException -> L8e
        L8e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.tracer.base.deviceid.DeviceIdUtils.loadDeviceId(android.content.Context):java.lang.String");
    }
}

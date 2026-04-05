package ru.ok.tracer.base.compat;

import android.content.pm.PackageInfo;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageInfoCompat.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class PackageInfoCompat {
    public static final long getLongVersionCodeCompat(PackageInfo packageInfo) {
        Intrinsics.checkNotNullParameter(packageInfo, "<this>");
        return Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
    }
}

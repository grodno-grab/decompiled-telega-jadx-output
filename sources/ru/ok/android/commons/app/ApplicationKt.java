package ru.ok.android.commons.app;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Application.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ApplicationKt {
    public static final PackageInfo getPackageInfo(Application application, int i) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(application, "<this>");
        PackageInfo packageInfo = application.getPackageManager().getPackageInfo(application.getPackageName(), i);
        Intrinsics.checkNotNullExpressionValue(packageInfo, "packageManager.getPackageInfo(packageName, flags)");
        return packageInfo;
    }

    public static final String getInstallerPackageName(Application application) {
        Object objM829constructorimpl;
        String installerPackageName;
        Intrinsics.checkNotNullParameter(application, "<this>");
        PackageManager packageManager = application.getPackageManager();
        String packageName = application.getPackageName();
        try {
            Result.Companion companion = Result.Companion;
            if (Build.VERSION.SDK_INT >= 30) {
                installerPackageName = packageManager.getInstallSourceInfo(packageName).getInstallingPackageName();
            } else {
                installerPackageName = packageManager.getInstallerPackageName(packageName);
            }
            objM829constructorimpl = Result.m829constructorimpl(installerPackageName);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM829constructorimpl = Result.m829constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m833isFailureimpl(objM829constructorimpl)) {
            objM829constructorimpl = null;
        }
        return (String) objM829constructorimpl;
    }
}

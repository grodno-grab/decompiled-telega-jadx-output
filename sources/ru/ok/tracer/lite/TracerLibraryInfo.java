package ru.ok.tracer.lite;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TracerLibraryInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TracerLibraryInfo {
    private final String buildUuid;
    private final String environment;
    private final String packageName;
    private final String versionName;

    public TracerLibraryInfo(String packageName, String versionName, String str, String str2) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        this.packageName = packageName;
        this.versionName = versionName;
        this.buildUuid = str;
        this.environment = str2;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public final String getBuildUuid() {
        return this.buildUuid;
    }

    public final String getEnvironment() {
        return this.environment;
    }
}

package ru.ok.tracer.base.useragent;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserAgentUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class UserAgentUtils {
    public static final String createTracerLiteUserAgentString(String applicationId, String libraryPackageName, String tracerSdkVersion) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(libraryPackageName, "libraryPackageName");
        Intrinsics.checkNotNullParameter(tracerSdkVersion, "tracerSdkVersion");
        String str = "TracerSDK/" + tracerSdkVersion + " Lib/" + libraryPackageName + " App/" + applicationId + " " + getSystemUserAgentString();
        Intrinsics.checkNotNullExpressionValue(str, "StringBuilder().apply(builderAction).toString()");
        return str;
    }

    private static final String getSystemUserAgentString() {
        String property = System.getProperty("http.agent");
        return property != null ? property : "Dalvik/Unknown (Linux; U; Android Unknown; Device Unknown Build/Unknown)";
    }
}

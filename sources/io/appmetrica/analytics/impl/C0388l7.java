package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.services.FrameworkDetector;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.l7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0388l7 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;

    public C0388l7(C0238fb c0238fb) {
        this.a = c0238fb.b("dId");
        this.b = c0238fb.b("uId");
        this.c = c0238fb.b("analyticsSdkVersionName");
        this.d = c0238fb.b("kitBuildNumber");
        this.e = c0238fb.b("kitBuildType");
        this.f = c0238fb.b("appVer");
        this.g = c0238fb.optString("app_debuggable", CommonUrlParts.Values.FALSE_INTEGER);
        this.h = c0238fb.b("appBuild");
        this.i = c0238fb.b("osVer");
        this.k = c0238fb.b("lang");
        this.l = c0238fb.b("root");
        this.m = c0238fb.optString(CommonUrlParts.APP_FRAMEWORK, FrameworkDetector.framework());
        int iOptInt = c0238fb.optInt("osApiLev", -1);
        this.j = iOptInt == -1 ? null : String.valueOf(iOptInt);
        int iOptInt2 = c0238fb.optInt("attribution_id", 0);
        this.n = iOptInt2 > 0 ? String.valueOf(iOptInt2) : null;
    }

    public final String toString() {
        return "DbNetworkTaskConfig{deviceId='" + this.a + "', uuid='" + this.b + "', analyticsSdkVersionName='" + this.c + "', kitBuildNumber='" + this.d + "', kitBuildType='" + this.e + "', appVersion='" + this.f + "', appDebuggable='" + this.g + "', appBuildNumber='" + this.h + "', osVersion='" + this.i + "', osApiLevel='" + this.j + "', locale='" + this.k + "', deviceRootStatus='" + this.l + "', appFramework='" + this.m + "', attributionId='" + this.n + "'}";
    }

    public C0388l7() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = null;
        this.n = null;
    }
}

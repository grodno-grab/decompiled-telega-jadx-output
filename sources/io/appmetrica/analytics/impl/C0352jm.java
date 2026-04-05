package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.jm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0352jm {
    public final Map A;
    public final B9 B;
    public final String a;
    public final List b;
    public final String c;
    public final String d;
    public final String e;
    public final List f;
    public final List g;
    public final List h;
    public final Map i;
    public final String j;
    public final String k;
    public final String l;
    public final C0385l4 m;
    public final long n;
    public final boolean o;
    public final boolean p;
    public final String q;
    public final Gm r;
    public final C0694xe s;
    public final RetryPolicyConfig t;
    public final long u;
    public final long v;
    public final boolean w;
    public final C0179d3 x;
    public final C0408m2 y;
    public final Cm z;

    public C0352jm(C0326im c0326im) {
        this.a = c0326im.a;
        List list = c0326im.b;
        this.b = list == null ? null : CollectionUtils.unmodifiableListCopy(list);
        this.c = c0326im.c;
        this.d = c0326im.d;
        this.e = c0326im.e;
        List list2 = c0326im.f;
        this.f = list2 == null ? null : CollectionUtils.unmodifiableListCopy(list2);
        List list3 = c0326im.g;
        this.g = list3 == null ? null : CollectionUtils.unmodifiableListCopy(list3);
        List list4 = c0326im.h;
        this.h = list4 == null ? null : CollectionUtils.unmodifiableListCopy(list4);
        Map map = c0326im.i;
        this.i = map != null ? CollectionUtils.unmodifiableMapCopy(map) : null;
        this.j = c0326im.j;
        this.k = c0326im.k;
        this.m = c0326im.m;
        this.s = c0326im.n;
        this.n = c0326im.o;
        this.o = c0326im.p;
        this.l = c0326im.l;
        this.p = c0326im.q;
        this.q = c0326im.r;
        this.r = c0326im.s;
        this.u = c0326im.t;
        this.v = c0326im.u;
        this.w = c0326im.v;
        RetryPolicyConfig retryPolicyConfig = c0326im.w;
        if (retryPolicyConfig == null) {
            C0677wm c0677wm = new C0677wm();
            this.t = new RetryPolicyConfig(c0677wm.w, c0677wm.x);
        } else {
            this.t = retryPolicyConfig;
        }
        this.x = c0326im.x;
        this.y = c0326im.y;
        this.z = c0326im.z == null ? new Cm(I7.b.a) : c0326im.z;
        this.A = c0326im.A == null ? Collections.emptyMap() : c0326im.A;
        this.B = c0326im.B;
    }

    public final C0326im a(C0385l4 c0385l4) {
        C0326im c0326im = new C0326im(c0385l4);
        c0326im.a = this.a;
        c0326im.f = this.f;
        c0326im.g = this.g;
        c0326im.j = this.j;
        c0326im.b = this.b;
        c0326im.c = this.c;
        c0326im.d = this.d;
        c0326im.e = this.e;
        c0326im.h = this.h;
        c0326im.i = this.i;
        c0326im.k = this.k;
        c0326im.l = this.l;
        c0326im.q = this.p;
        c0326im.o = this.n;
        c0326im.p = this.o;
        c0326im.r = this.q;
        c0326im.n = this.s;
        c0326im.t = this.u;
        c0326im.u = this.v;
        c0326im.s = this.r;
        c0326im.v = this.w;
        c0326im.w = this.t;
        c0326im.x = this.x;
        c0326im.y = this.y;
        c0326im.z = this.z;
        c0326im.A = this.A;
        c0326im.B = this.B;
        return c0326im;
    }

    public final String toString() {
        return "StartupStateModel{uuid='" + this.a + "', reportUrls=" + this.b + ", getAdUrl='" + this.c + "', reportAdUrl='" + this.d + "', certificateUrl='" + this.e + "', hostUrlsFromStartup=" + this.f + ", hostUrlsFromClient=" + this.g + ", diagnosticUrls=" + this.h + ", customSdkHosts=" + this.i + ", encodedClidsFromResponse='" + this.j + "', lastClientClidsForStartupRequest='" + this.k + "', lastChosenForRequestClids='" + this.l + "', collectingFlags=" + this.m + ", obtainTime=" + this.n + ", hadFirstStartup=" + this.o + ", startupDidNotOverrideClids=" + this.p + ", countryInit='" + this.q + "', statSending=" + this.r + ", permissionsCollectingConfig=" + this.s + ", retryPolicyConfig=" + this.t + ", obtainServerTime=" + this.u + ", firstStartupServerTime=" + this.v + ", outdated=" + this.w + ", cacheControl=" + this.x + ", attributionConfig=" + this.y + ", startupUpdateConfig=" + this.z + ", modulesRemoteConfigs=" + this.A + ", externalAttributionConfig=" + this.B + '}';
    }
}

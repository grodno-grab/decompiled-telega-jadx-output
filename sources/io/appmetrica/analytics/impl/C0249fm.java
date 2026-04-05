package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.fm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0249fm {
    public final Map A;
    public final B9 B;
    public final String a;
    public final String b;
    public final C0352jm c;
    public final String d;
    public final List e;
    public final List f;
    public final List g;
    public final Map h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final C0385l4 n;
    public final long o;
    public final boolean p;
    public final boolean q;
    public final String r;
    public final C0694xe s;
    public final RetryPolicyConfig t;
    public final long u;
    public final long v;
    public final boolean w;
    public final C0179d3 x;
    public final C0408m2 y;
    public final Cm z;

    public C0249fm(String str, String str2, C0352jm c0352jm) {
        this.a = str;
        this.b = str2;
        this.c = c0352jm;
        this.d = c0352jm.a;
        this.e = c0352jm.b;
        this.f = c0352jm.f;
        this.g = c0352jm.g;
        this.h = c0352jm.i;
        this.i = c0352jm.c;
        this.j = c0352jm.d;
        this.k = c0352jm.j;
        this.l = c0352jm.k;
        this.m = c0352jm.l;
        this.n = c0352jm.m;
        this.o = c0352jm.n;
        this.p = c0352jm.o;
        this.q = c0352jm.p;
        this.r = c0352jm.q;
        this.s = c0352jm.s;
        this.t = c0352jm.t;
        this.u = c0352jm.u;
        this.v = c0352jm.v;
        this.w = c0352jm.w;
        this.x = c0352jm.x;
        this.y = c0352jm.y;
        this.z = c0352jm.z;
        this.A = c0352jm.A;
        this.B = c0352jm.B;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.d;
    }

    public final String toString() {
        return "StartupState(deviceId=" + this.a + ", deviceIdHash=" + this.b + ", startupStateModel=" + this.c + ')';
    }
}

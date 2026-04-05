package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.kh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0373kh extends N5 {
    public boolean d;
    public boolean e;
    public int f;
    public int g;
    public boolean h;
    public int i;
    public Boolean j;
    public InterfaceC0296hh k;
    public final InterfaceC0347jh l;
    public String m;
    public boolean n;
    public boolean o;
    public String p;
    public List q;
    public int r;
    public long s;
    public long t;
    public boolean u;
    public long v;
    public List w;
    public Set x = new HashSet();

    public C0373kh(X4 x4) {
        this.l = x4;
    }

    public final void a(int i) {
        this.r = i;
    }

    public final void b(List<String> list) {
        this.q = list;
    }

    public final String c() {
        return this.m;
    }

    public final void d(boolean z) {
        this.d = z;
    }

    public final void e(boolean z) {
        this.h = z;
    }

    public final void f(boolean z) {
        this.n = z;
    }

    public final boolean g() {
        return this.u;
    }

    public final String h() {
        return (String) WrapUtils.getOrDefault(this.p, "");
    }

    public final boolean i() {
        return this.k.a(this.j);
    }

    public final int j() {
        return this.g;
    }

    public final long k() {
        return this.v;
    }

    public final int l() {
        return this.i;
    }

    public final long m() {
        return this.s;
    }

    public final long n() {
        return this.t;
    }

    public final List<String> o() {
        return this.q;
    }

    public final int p() {
        return this.f;
    }

    public final boolean q() {
        return this.o;
    }

    public final boolean r() {
        return this.e;
    }

    public final boolean s() {
        return this.d;
    }

    public final boolean t() {
        return this.n;
    }

    @Override // io.appmetrica.analytics.impl.N5, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig
    public final String toString() {
        return "ReportRequestConfig{mLocationTracking=" + this.d + ", mFirstActivationAsUpdate=" + this.e + ", mSessionTimeout=" + this.f + ", mDispatchPeriod=" + this.g + ", mLogEnabled=" + this.h + ", mMaxReportsCount=" + this.i + ", dataSendingEnabledFromArguments=" + this.j + ", dataSendingStrategy=" + this.k + ", mPreloadInfoSendingStrategy=" + this.l + ", mApiKey='" + this.m + "', mPermissionsCollectingEnabled=" + this.n + ", mFeaturesCollectingEnabled=" + this.o + ", mClidsFromStartupResponse='" + this.p + "', mReportHosts=" + this.q + ", mAttributionId=" + this.r + ", mPermissionsCollectingIntervalSeconds=" + this.s + ", mPermissionsForceSendIntervalSeconds=" + this.t + ", mClidsFromClientMatchClidsFromStartupRequest=" + this.u + ", mMaxReportsInDbCount=" + this.v + ", mCertificates=" + this.w + "} " + super.toString();
    }

    public final boolean u() {
        return isIdentifiersValid() && !lo.a((Collection) this.q) && this.u;
    }

    public final boolean v() {
        return ((X4) this.l).B();
    }

    public final void a(long j) {
        this.v = j;
    }

    public final void b(long j) {
        this.s = j;
    }

    public final void c(long j) {
        this.t = j;
    }

    public final void d(int i) {
        this.f = i;
    }

    public final Set<String> e() {
        return this.x;
    }

    public final List<String> f() {
        return this.w;
    }

    public final void a(List<String> list) {
        this.w = list;
    }

    public final void b(boolean z) {
        this.o = z;
    }

    public final void c(boolean z) {
        this.e = z;
    }

    public final int d() {
        return this.r;
    }

    public final void a(Boolean bool, InterfaceC0296hh interfaceC0296hh) {
        this.j = bool;
        this.k = interfaceC0296hh;
    }

    public final void b(int i) {
        this.g = i;
    }

    public final void c(int i) {
        this.i = i;
    }

    public final void a(boolean z) {
        this.u = z;
    }

    public final void a(Set<String> set) {
        this.x = set;
    }
}

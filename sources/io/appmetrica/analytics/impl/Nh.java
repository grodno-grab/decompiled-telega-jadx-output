package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.profile.UserProfile;

/* JADX INFO: loaded from: classes4.dex */
public final class Nh implements Runnable {
    public final /* synthetic */ UserProfile a;
    public final /* synthetic */ C0271gi b;

    public Nh(C0271gi c0271gi, UserProfile userProfile) {
        this.b = c0271gi;
        this.a = userProfile;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0271gi c0271gi = this.b;
        C0271gi.a(c0271gi.a, c0271gi.d, c0271gi.e).reportUserProfile(this.a);
    }
}

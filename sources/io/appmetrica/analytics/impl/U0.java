package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.profile.UserProfile;

/* JADX INFO: loaded from: classes4.dex */
public final class U0 implements Runnable {
    public final /* synthetic */ UserProfile a;
    public final /* synthetic */ C0581t1 b;

    public U0(C0581t1 c0581t1, UserProfile userProfile) {
        this.b = c0581t1;
        this.a = userProfile;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0581t1.a(this.b).reportUserProfile(this.a);
    }
}

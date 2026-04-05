package io.appmetrica.analytics.impl;

import android.app.Activity;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0405m implements ActivityLifecycleListener {
    public final HashSet a = new HashSet();

    public C0405m(C0455o c0455o) {
        c0455o.registerListener(this, new ActivityEvent[0]);
    }

    public final synchronized void a(InterfaceC0380l interfaceC0380l) {
        this.a.add(interfaceC0380l);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener
    public final void onEvent(Activity activity, ActivityEvent activityEvent) {
        C0128b4.l().c.a().execute(new RunnableC0355k(this, activity));
    }

    public final void a(Activity activity) {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.a);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((C0143bj) ((InterfaceC0380l) it.next())).a(activity);
        }
    }
}

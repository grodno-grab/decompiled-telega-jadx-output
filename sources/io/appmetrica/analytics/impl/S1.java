package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class S1 implements ActivityLifecycleListener {
    public final ArrayList a = new ArrayList();
    public volatile C0712y7 b = null;

    public final void a(C0712y7 c0712y7) {
        ArrayList arrayListA;
        synchronized (this) {
            this.b = c0712y7;
            arrayListA = a();
        }
        Iterator it = arrayListA.iterator();
        while (it.hasNext()) {
            ((InterfaceC0112ae) it.next()).consume(c0712y7);
        }
    }

    public final void b() {
        C0128b4.l().e.registerListener(this, ActivityEvent.CREATED);
    }

    public final void c() {
        C0128b4.l().e.unregisterListener(this, ActivityEvent.CREATED);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener
    public final void onEvent(Activity activity, ActivityEvent activityEvent) {
        Intent intent = (Intent) SystemServiceUtils.accessSystemServiceSafely(activity, "getting intent", "activity", new Q1());
        String dataString = intent == null ? null : intent.getDataString();
        if (TextUtils.isEmpty(dataString)) {
            return;
        }
        R1 r1 = new R1(dataString);
        synchronized (this) {
            try {
                C0712y7 c0712y7 = this.b;
                if (c0712y7 == null) {
                    this.a.add(r1);
                } else {
                    ((C0739z9) C0128b4.l().c.a()).b.post(new P1(r1, c0712y7));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized ArrayList a() {
        ArrayList arrayList;
        arrayList = new ArrayList(this.a);
        this.a.clear();
        return arrayList;
    }
}

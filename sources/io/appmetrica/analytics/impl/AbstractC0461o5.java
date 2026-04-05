package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.ArgumentsMerger;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.o5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0461o5 implements InterfaceC0195dj {
    public BaseRequestConfig a;
    public final BaseRequestConfig.RequestConfigLoader b;
    public L5 c;

    public AbstractC0461o5(BaseRequestConfig.RequestConfigLoader<Object, L5> requestConfigLoader, C0249fm c0249fm, ArgumentsMerger<Object, Object> argumentsMerger) {
        this.b = requestConfigLoader;
        C0441na.k().v().a(this);
        a(new L5(c0249fm, C0441na.k().v(), C0441na.k().s(), argumentsMerger));
    }

    public final synchronized void a(L5 l5) {
        this.c = l5;
    }

    public final synchronized ArgumentsMerger<Object, Object> b() {
        return (ArgumentsMerger) this.c.componentArguments;
    }

    public final synchronized C0249fm c() {
        return this.c.a;
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }

    public final synchronized void e() {
        this.a = null;
    }

    public synchronized void a(Object obj) {
        if (!((ArgumentsMerger) this.c.componentArguments).compareWithOtherArguments(obj)) {
            a(new L5(c(), C0441na.I.v(), C0441na.I.s(), (ArgumentsMerger) ((ArgumentsMerger) this.c.componentArguments).mergeFrom(obj)));
            e();
        }
    }

    public final synchronized void a(C0249fm c0249fm) {
        a(new L5(c0249fm, C0441na.I.v(), C0441na.I.s(), b()));
        e();
    }

    public final synchronized BaseRequestConfig a() {
        try {
            if (this.a == null) {
                this.a = this.b.load(this.c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a;
    }
}

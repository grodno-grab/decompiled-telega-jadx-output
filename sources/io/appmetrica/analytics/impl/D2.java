package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences;

/* JADX INFO: loaded from: classes4.dex */
public abstract class D2 implements ModulePreferences {
    public final InterfaceC0626ul a;

    public D2(InterfaceC0626ul interfaceC0626ul) {
        this.a = interfaceC0626ul;
    }

    public abstract String a(String str);

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final boolean getBoolean(String str, boolean z) {
        return ((AbstractC0718yd) this.a).c(str, z);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final int getInt(String str, int i) {
        return ((AbstractC0718yd) this.a).c(str, i);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final long getLong(String str, long j) {
        return ((AbstractC0718yd) this.a).c(a(str), j);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final String getString(String str, String str2) {
        return ((AbstractC0718yd) this.a).c(a(str), str2);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final void putBoolean(String str, boolean z) {
        AbstractC0718yd abstractC0718yd = (AbstractC0718yd) this.a;
        ((Xe) ((InterfaceC0626ul) abstractC0718yd.b(abstractC0718yd.f(a(str)), z))).b();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final void putInt(String str, int i) {
        AbstractC0718yd abstractC0718yd = (AbstractC0718yd) this.a;
        ((Xe) ((InterfaceC0626ul) abstractC0718yd.b(abstractC0718yd.f(str), i))).b();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final void putLong(String str, long j) {
        AbstractC0718yd abstractC0718yd = (AbstractC0718yd) this.a;
        ((Xe) ((InterfaceC0626ul) abstractC0718yd.b(abstractC0718yd.f(a(str)), j))).b();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final void putString(String str, String str2) {
        AbstractC0718yd abstractC0718yd = (AbstractC0718yd) this.a;
        ((Xe) ((InterfaceC0626ul) abstractC0718yd.b(abstractC0718yd.f(a(str)), str2))).b();
    }
}

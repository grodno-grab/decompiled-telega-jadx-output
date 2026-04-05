package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* JADX INFO: loaded from: classes4.dex */
public final class Me implements Runnable {
    public final /* synthetic */ PluginErrorDetails a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Oe c;

    public Me(Oe oe, PluginErrorDetails pluginErrorDetails, String str) {
        this.c = oe;
        this.a = pluginErrorDetails;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((Ra) this.c.d.get()).getPluginExtension().reportError(this.a, this.b);
    }
}

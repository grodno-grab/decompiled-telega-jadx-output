package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* JADX INFO: loaded from: classes4.dex */
public final class Le implements Runnable {
    public final /* synthetic */ PluginErrorDetails a;
    public final /* synthetic */ Oe b;

    public Le(Oe oe, PluginErrorDetails pluginErrorDetails) {
        this.b = oe;
        this.a = pluginErrorDetails;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((Ra) this.b.d.get()).getPluginExtension().reportUnhandledException(this.a);
    }
}

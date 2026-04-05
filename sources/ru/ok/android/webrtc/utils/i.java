package ru.ok.android.webrtc.utils;

/* JADX INFO: loaded from: classes5.dex */
public final class i implements Runnable {
    public final String a;
    public final Runnable b;
    public volatile boolean c = false;
    public int d = 0;
    public final /* synthetic */ PCExecutor e;

    public i(PCExecutor pCExecutor, String str, Runnable runnable) {
        this.e = pCExecutor;
        this.a = str;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.getClass();
        this.b.run();
        this.c = true;
    }
}

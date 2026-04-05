package ru.ok.android.webrtc.signaling.api;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements Runnable {
    public final c a;
    public final /* synthetic */ Signaling b;

    public f(Signaling signaling, c cVar) {
        this.b = signaling;
        this.a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.b.log("OKSignaling", "<!> send retry -> " + this.a);
        this.b.g.send(this.a.a);
    }
}

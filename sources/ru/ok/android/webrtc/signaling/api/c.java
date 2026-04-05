package ru.ok.android.webrtc.signaling.api;

/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public final String a;
    public final long b;
    public long c = 200;
    public long d;

    public c(String str, long j) {
        this.a = str;
        this.b = j;
    }

    public final String toString() {
        return "Command{seq:" + this.b + "|retry count:" + this.d + "|retry timeout:" + this.c + '|' + this.a + '}';
    }
}

package ru.ok.android.webrtc.protocol.screenshare.recv;

import java.io.ByteArrayOutputStream;
import okcalls.j1;
import ru.ok.android.webrtc.protocol.screenshare.Codec;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public final Codec a;
    public final ByteArrayOutputStream b;
    public boolean c;
    public int d;
    public final /* synthetic */ c e;

    public b(c cVar, j1 j1Var) {
        this.e = cVar;
        this.a = j1Var.c;
        j1Var.isStart();
        j1Var.isEnd();
        j1Var.isEos();
        this.c |= j1Var.isKeyFrame();
        if (j1Var.isKeyFrame()) {
            this.b = new ByteArrayOutputStream(600000);
        } else {
            this.b = new ByteArrayOutputStream(34000);
        }
        while (true) {
            int iMin = Math.min(j1Var.e.remaining(), this.e.c.length);
            if (iMin == 0) {
                this.d = 1;
                return;
            } else {
                j1Var.e.get(this.e.c, 0, iMin);
                this.b.write(this.e.c, 0, iMin);
            }
        }
    }
}

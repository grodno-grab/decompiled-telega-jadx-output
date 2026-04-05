package ru.ok.android.webrtc.protocol.screenshare.send.impl;

import java.nio.ByteBuffer;
import org.webrtc.EncodedImage;
import ru.ok.android.webrtc.protocol.RtcTransport;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends Thread {
    public final Object a = new Object();
    public final Object b = new Object();
    public RtcTransport c;
    public volatile boolean d;
    public ByteBuffer e;
    public EncodedImage f;
    public final /* synthetic */ FrameSenderImpl g;

    public a(FrameSenderImpl frameSenderImpl, RtcTransport rtcTransport) {
        this.g = frameSenderImpl;
        this.c = rtcTransport;
        setName("SSFrameSender");
    }

    public final void a() {
        synchronized (this.b) {
            this.c = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x0127, code lost:
    
        r20.d = true;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.webrtc.protocol.screenshare.send.impl.a.run():void");
    }
}

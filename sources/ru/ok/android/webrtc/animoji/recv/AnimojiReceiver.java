package ru.ok.android.webrtc.animoji.recv;

import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.animoji.AnimojiCore;
import ru.ok.android.webrtc.animoji.stats.AnimojiStatHandle;
import ru.ok.android.webrtc.protocol.RtcFormat;
import ru.ok.android.webrtc.protocol.RtcTransport;

/* JADX INFO: loaded from: classes5.dex */
public final class AnimojiReceiver implements RtcTransport.DataListener {
    public final AnimojiCore a;
    public final AnimojiStatHandle b;
    public RtcTransport c;

    public AnimojiReceiver(AnimojiCore animojiCore, AnimojiStatHandle statHandle) {
        Intrinsics.checkNotNullParameter(animojiCore, "animojiCore");
        Intrinsics.checkNotNullParameter(statHandle, "statHandle");
        this.a = animojiCore;
        this.b = statHandle;
    }

    public final void clearTransport() {
        RtcTransport rtcTransport = this.c;
        if (rtcTransport != null) {
            rtcTransport.removeDataListener(this);
        }
        this.c = null;
    }

    @Override // ru.ok.android.webrtc.protocol.RtcTransport.DataListener
    public void onReceive(RtcTransport transport, byte[] response, RtcFormat format) {
        Intrinsics.checkNotNullParameter(transport, "transport");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(format, "format");
        SystemClock.elapsedRealtime();
        AnimojiRecvDataPackage animojiRecvDataPackageFromByteArray = AnimojiRecvDataPackage.Companion.fromByteArray(response);
        this.b.onReceiverPackageReceived();
        this.b.onReceiverBytesReceived(response.length);
        this.a.onRemoteAnimojiData(animojiRecvDataPackageFromByteArray);
    }

    public final void release() {
        clearTransport();
    }

    public final void setTransport(RtcTransport transport) {
        Intrinsics.checkNotNullParameter(transport, "transport");
        clearTransport();
        this.c = transport;
        this.b.onReceiverCreated();
        transport.addDataListener(this);
    }
}

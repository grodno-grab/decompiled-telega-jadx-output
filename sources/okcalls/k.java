package okcalls;

import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.animoji.send.AnimojiSender;
import ru.ok.android.webrtc.protocol.RtcTransport;
import ru.ok.android.webrtc.utils.ColorUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class k {
    public volatile Integer a;
    public volatile Double[] b;
    public final /* synthetic */ AnimojiSender c;

    public k(AnimojiSender animojiSender) {
        this.c = animojiSender;
    }

    public final boolean a() {
        RtcTransport rtcTransport;
        RTCLog logger$webrtc_android_sdk_release = this.c.a.getLogger$webrtc_android_sdk_release();
        AnimojiSender animojiSender = this.c;
        Integer num = animojiSender.c;
        Integer num2 = this.a;
        String strColorToHex = num2 != null ? ColorUtils.INSTANCE.colorToHex(num2.intValue()) : null;
        RtcTransport rtcTransport2 = this.c.d;
        Boolean boolValueOf = rtcTransport2 != null ? Boolean.valueOf(rtcTransport2.isConnected()) : null;
        logger$webrtc_android_sdk_release.log("AniSend", animojiSender + ": isReady: v=" + num + " bgColor=" + strColorToHex + "} connected=" + boolValueOf + " senderThread=" + this.c.e);
        Integer num3 = this.c.c;
        if (num3 == null) {
            return false;
        }
        if (num3.intValue() == 1) {
            return true;
        }
        return (this.a == null || this.c.e == null || (rtcTransport = this.c.d) == null || !rtcTransport.isConnected()) ? false : true;
    }

    public final void b() {
        if (a()) {
            this.c.g = null;
            Integer num = this.a;
            if (num != null) {
                this.c.onBgColor(num.intValue());
            }
            Double[] dArr = this.b;
            if (dArr != null) {
                this.c.onLandmarks(dArr);
            }
        }
    }
}

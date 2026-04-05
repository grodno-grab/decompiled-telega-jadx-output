package ru.ok.android.webrtc.animoji.send;

import android.os.SystemClock;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import okcalls.k;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.animoji.AnimojiCore;
import ru.ok.android.webrtc.animoji.AnimojiLandmarkConsumer;
import ru.ok.android.webrtc.animoji.stats.AnimojiStatHandle;
import ru.ok.android.webrtc.animoji.util.AnimojiDataPackagePayload;
import ru.ok.android.webrtc.animoji.util.DataChannelSenderThread;
import ru.ok.android.webrtc.protocol.RtcTransport;
import ru.ok.android.webrtc.utils.ColorUtils;

/* JADX INFO: loaded from: classes5.dex */
public final class AnimojiSender implements AnimojiLandmarkConsumer {
    public final AnimojiCore a;
    public final AnimojiStatHandle b;
    public volatile Integer c;
    public volatile RtcTransport d;
    public volatile DataChannelSenderThread e;
    public final RtcTransport.ConnectionStateListener f;
    public volatile k g;
    public volatile long h;

    public AnimojiSender(AnimojiCore animojiCore, AnimojiStatHandle statHandle, Integer num) {
        Intrinsics.checkNotNullParameter(animojiCore, "animojiCore");
        Intrinsics.checkNotNullParameter(statHandle, "statHandle");
        this.a = animojiCore;
        this.b = statHandle;
        this.c = num;
        this.f = new RtcTransport.ConnectionStateListener() { // from class: ru.ok.android.webrtc.animoji.send.AnimojiSender$$ExternalSyntheticLambda0
            @Override // ru.ok.android.webrtc.protocol.RtcTransport.ConnectionStateListener
            public final void onConnectionStateChanged(RtcTransport rtcTransport, boolean z) {
                AnimojiSender.a(this.f$0, rtcTransport, z);
            }
        };
        Integer num2 = this.c;
        this.g = (num2 != null && num2.intValue() == 1) ? null : new k(this);
        animojiCore.addLandmarkConsumer(this);
    }

    public static final void a(AnimojiSender this$0, RtcTransport rtcTransport, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(rtcTransport, "<anonymous parameter 0>");
        k kVar = this$0.g;
        if (kVar != null) {
            kVar.b();
        }
    }

    public final void clearTransport() {
        RtcTransport rtcTransport = this.d;
        if (rtcTransport != null) {
            rtcTransport.removeConnectionStateListener(this.f);
        }
        this.d = null;
        DataChannelSenderThread dataChannelSenderThread = this.e;
        if (dataChannelSenderThread != null) {
            dataChannelSenderThread.shutdown();
            dataChannelSenderThread.releaseTransport();
        }
        this.e = null;
    }

    public final boolean isVersionSpecified() {
        return this.c != null;
    }

    @Override // ru.ok.android.webrtc.animoji.AnimojiLandmarkConsumer
    public void onBgColor(int i) {
        k kVar = this.g;
        Integer num = this.c;
        if (kVar != null) {
            kVar.a = Integer.valueOf(i);
            kVar.b();
            return;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 2) {
                a(iIntValue, new AnimojiDataPackagePayload.BgColor(i));
                return;
            }
            return;
        }
        IllegalStateException illegalStateException = new IllegalStateException("AnimojiSender has neither version nor startup data");
        RTCLog logger$webrtc_android_sdk_release = this.a.getLogger$webrtc_android_sdk_release();
        String message = illegalStateException.getMessage();
        if (message == null) {
            message = "animoji error";
        }
        logger$webrtc_android_sdk_release.reportException("AniSend", message, illegalStateException);
        k kVar2 = new k(this);
        kVar2.a = Integer.valueOf(i);
        kVar2.b();
        this.g = kVar2;
    }

    @Override // ru.ok.android.webrtc.animoji.AnimojiLandmarkConsumer
    public void onEndOfStream() {
        k kVar = this.g;
        Integer num = this.c;
        if (kVar != null) {
            this.g = new k(this);
            return;
        }
        if (num != null) {
            a(num.intValue(), AnimojiDataPackagePayload.EOS.INSTANCE);
            return;
        }
        IllegalStateException illegalStateException = new IllegalStateException("AnimojiSender has neither version nor startup data");
        RTCLog logger$webrtc_android_sdk_release = this.a.getLogger$webrtc_android_sdk_release();
        String message = illegalStateException.getMessage();
        if (message == null) {
            message = "animoji error";
        }
        logger$webrtc_android_sdk_release.reportException("AniSend", message, illegalStateException);
        k kVar2 = new k(this);
        this.g = new k(this);
        this.g = kVar2;
    }

    @Override // ru.ok.android.webrtc.animoji.AnimojiLandmarkConsumer
    public void onLandmarks(Double[] lmarks) {
        Intrinsics.checkNotNullParameter(lmarks, "lmarks");
        k kVar = this.g;
        Integer num = this.c;
        if (kVar != null) {
            kVar.b = lmarks;
            return;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            int length = lmarks.length;
            float[] fArr = new float[length];
            for (int i = 0; i < length; i++) {
                fArr[i] = (float) lmarks[i].doubleValue();
            }
            a(iIntValue, new AnimojiDataPackagePayload.AnimojiData(fArr));
            return;
        }
        IllegalStateException illegalStateException = new IllegalStateException("AnimojiSender has neither version nor startup data");
        RTCLog logger$webrtc_android_sdk_release = this.a.getLogger$webrtc_android_sdk_release();
        String message = illegalStateException.getMessage();
        if (message == null) {
            message = "animoji error";
        }
        logger$webrtc_android_sdk_release.reportException("AniSend", message, illegalStateException);
        k kVar2 = new k(this);
        kVar2.b = lmarks;
        this.g = kVar2;
    }

    public final void release() {
        clearTransport();
        this.a.removeConsumer(this);
    }

    public final void setTransport(RtcTransport transport) {
        Intrinsics.checkNotNullParameter(transport, "transport");
        clearTransport();
        this.d = transport;
        transport.addConnectionStateListener(this.f);
        this.h = SystemClock.elapsedRealtime();
        this.b.onLandmarksSenderCreated();
        this.e = new DataChannelSenderThread(transport, this.b, 0, 4, null);
        DataChannelSenderThread dataChannelSenderThread = this.e;
        if (dataChannelSenderThread != null) {
            dataChannelSenderThread.start();
        }
        k kVar = this.g;
        if (kVar != null) {
            kVar.b();
        }
    }

    public final void setVersion(int i) {
        if (isVersionSpecified()) {
            Throwable th = new Throwable("Resetting animoji protocol version");
            RTCLog logger$webrtc_android_sdk_release = this.a.getLogger$webrtc_android_sdk_release();
            String message = th.getMessage();
            if (message == null) {
                message = "animoji error";
            }
            logger$webrtc_android_sdk_release.logException("AniSend", message, th);
        }
        this.c = Integer.valueOf(i);
        k kVar = this.g;
        if (kVar != null) {
            kVar.b();
        }
    }

    public final void a(int i, AnimojiDataPackagePayload.AnimojiSendPackagePayload animojiSendPackagePayload) {
        DataChannelSenderThread dataChannelSenderThread;
        AnimojiSendDataPackage animojiSendDataPackageCreate = AnimojiSendDataPackage.Companion.create(i, (int) (SystemClock.elapsedRealtime() - this.h), animojiSendPackagePayload);
        if (Intrinsics.areEqual((animojiSendDataPackageCreate == null || (dataChannelSenderThread = this.e) == null) ? null : Boolean.valueOf(dataChannelSenderThread.addPackage(animojiSendDataPackageCreate)), Boolean.TRUE)) {
            return;
        }
        String strA = a(animojiSendPackagePayload);
        this.a.getLogger$webrtc_android_sdk_release().log("AniSend", "package was not sent: " + strA);
    }

    public static String a(AnimojiDataPackagePayload.AnimojiSendPackagePayload animojiSendPackagePayload) {
        if (animojiSendPackagePayload instanceof AnimojiDataPackagePayload.AnimojiData) {
            AnimojiDataPackagePayload.AnimojiData animojiData = (AnimojiDataPackagePayload.AnimojiData) animojiSendPackagePayload;
            return "lmarks: (" + animojiData.getData().length + ") " + TextUtils.join(StringUtils.COMMA, SequencesKt.asIterable(SequencesKt.take(ArraysKt.asSequence(animojiData.getData()), 4))) + "...";
        }
        if (!(animojiSendPackagePayload instanceof AnimojiDataPackagePayload.BgColor)) {
            if (animojiSendPackagePayload instanceof AnimojiDataPackagePayload.EOS) {
                return "EOS";
            }
            throw new NoWhenBranchMatchedException();
        }
        return "bgColor: 0x" + ColorUtils.INSTANCE.colorToHex(((AnimojiDataPackagePayload.BgColor) animojiSendPackagePayload).getColor());
    }
}

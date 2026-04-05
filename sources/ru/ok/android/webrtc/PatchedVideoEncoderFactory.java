package ru.ok.android.webrtc;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.EglBase;
import org.webrtc.VideoCodecInfo;
import org.webrtc.VideoEncoder;
import org.webrtc.VideoEncoderFactory;
import org.webrtc.VideoEncoderFallback;
import ru.ok.android.webrtc.mediaadaptation.MediaAdaptation$EventListener;
import ru.ok.android.webrtc.mediaadaptation.MediaAdaptation$NetworkConditionChange;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;

/* JADX INFO: loaded from: classes5.dex */
public final class PatchedVideoEncoderFactory implements VideoEncoderFactory, MediaAdaptation$EventListener {
    public static final Companion Companion = new Companion(null);
    public static final String g;
    public final RTCLog a;
    public final PatchedVideoEncoderFactoryCodecSelector b;
    public VideoCodecInfo c;
    public final CopyOnWriteArraySet d;
    public final Lazy e;
    public final Lazy f;

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public interface Listener {
        void onNewCodecIsCreating(String str);
    }

    public static final class StubVideoEncoderFactory implements VideoEncoderFactory {
        public StubVideoEncoderFactory(RTCLog logger, Throwable cause) {
            Intrinsics.checkNotNullParameter(logger, "logger");
            Intrinsics.checkNotNullParameter(cause, "cause");
            logger.reportException(PatchedVideoEncoderFactory.g, "Video encoder factory init failed", cause);
        }

        @Override // org.webrtc.VideoEncoderFactory
        public VideoEncoder createEncoder(VideoCodecInfo videoCodecInfo) {
            return null;
        }

        @Override // org.webrtc.VideoEncoderFactory
        public VideoCodecInfo[] getSupportedCodecs() {
            return new VideoCodecInfo[0];
        }
    }

    static {
        Intrinsics.checkNotNullExpressionValue("PatchedVideoEncoderFactory", "getSimpleName(...)");
        g = "PatchedVideoEncoderFactory";
    }

    public PatchedVideoEncoderFactory(EglBase.Context eglContext, boolean z, CallEventualStatSender eventualStatSender, CallParams callParams, RTCLog logger) {
        Intrinsics.checkNotNullParameter(eglContext, "eglContext");
        Intrinsics.checkNotNullParameter(eventualStatSender, "eventualStatSender");
        Intrinsics.checkNotNullParameter(callParams, "callParams");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = logger;
        this.b = z ? new PatchedVideoEncoderFactoryCodecSelector(this, eventualStatSender, callParams, logger) : null;
        this.d = new CopyOnWriteArraySet();
        this.e = LazyKt.lazy(new u(eglContext, this));
        this.f = LazyKt.lazy(new v(this));
    }

    public final void addListener(Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.add(listener);
    }

    @Override // org.webrtc.VideoEncoderFactory
    public VideoEncoder createEncoder(VideoCodecInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        PatchedVideoEncoderFactoryCodecSelector patchedVideoEncoderFactoryCodecSelector = this.b;
        boolean zIsSoftwareCodecProhibited = patchedVideoEncoderFactoryCodecSelector != null ? patchedVideoEncoderFactoryCodecSelector.isSoftwareCodecProhibited(info) : false;
        VideoEncoder videoEncoderCreateEncoder = ((VideoEncoderFactory) this.e.getValue()).createEncoder(info);
        VideoEncoder videoEncoderCreateEncoder2 = (videoEncoderCreateEncoder == null || !zIsSoftwareCodecProhibited) ? ((VideoEncoderFactory) this.f.getValue()).createEncoder(info) : null;
        this.a.log(g, "Encoder is about to create: " + info.name + " hw=" + (videoEncoderCreateEncoder == null ? "false" : "true") + " sw=" + (videoEncoderCreateEncoder2 == null ? "false" : "true"));
        this.c = info;
        String name = info.name;
        Intrinsics.checkNotNullExpressionValue(name, "name");
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((Listener) it.next()).onNewCodecIsCreating(name);
        }
        return (videoEncoderCreateEncoder == null || videoEncoderCreateEncoder2 == null) ? videoEncoderCreateEncoder == null ? videoEncoderCreateEncoder2 : videoEncoderCreateEncoder : new VideoEncoderFallback(videoEncoderCreateEncoder2, videoEncoderCreateEncoder);
    }

    @Override // org.webrtc.VideoEncoderFactory
    public VideoEncoderFactory.VideoEncoderSelector getEncoderSelector() {
        return this.b;
    }

    public final String getLastSelectedEncoderName() {
        VideoCodecInfo videoCodecInfo = this.c;
        if (videoCodecInfo != null) {
            return videoCodecInfo.name;
        }
        return null;
    }

    @Override // org.webrtc.VideoEncoderFactory
    public VideoCodecInfo[] getSupportedCodecs() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        VideoCodecInfo[] supportedCodecs = ((VideoEncoderFactory) this.e.getValue()).getSupportedCodecs();
        Intrinsics.checkNotNullExpressionValue(supportedCodecs, "getSupportedCodecs(...)");
        CollectionsKt.addAll(linkedHashSet, supportedCodecs);
        VideoCodecInfo[] supportedCodecs2 = ((VideoEncoderFactory) this.f.getValue()).getSupportedCodecs();
        Intrinsics.checkNotNullExpressionValue(supportedCodecs2, "getSupportedCodecs(...)");
        CollectionsKt.addAll(linkedHashSet, supportedCodecs2);
        return (VideoCodecInfo[]) linkedHashSet.toArray(new VideoCodecInfo[0]);
    }

    public final VideoCodecInfo[] getSupportedHardwareCodecs() {
        VideoCodecInfo[] supportedCodecs = ((VideoEncoderFactory) this.e.getValue()).getSupportedCodecs();
        Intrinsics.checkNotNullExpressionValue(supportedCodecs, "getSupportedCodecs(...)");
        return supportedCodecs;
    }

    public final VideoCodecInfo[] getSupportedSoftwareCodecs() {
        VideoCodecInfo[] supportedCodecs = ((VideoEncoderFactory) this.f.getValue()).getSupportedCodecs();
        Intrinsics.checkNotNullExpressionValue(supportedCodecs, "getSupportedCodecs(...)");
        return supportedCodecs;
    }

    @Override // ru.ok.android.webrtc.mediaadaptation.MediaAdaptation$EventListener
    public void onNetworkConditionChanged(MediaAdaptation$NetworkConditionChange change) {
        Intrinsics.checkNotNullParameter(change, "change");
        PatchedVideoEncoderFactoryCodecSelector patchedVideoEncoderFactoryCodecSelector = this.b;
        if (patchedVideoEncoderFactoryCodecSelector != null) {
            patchedVideoEncoderFactoryCodecSelector.onNetworkConditionChanged(change);
        }
    }

    public final void removeListener(Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.remove(listener);
    }
}

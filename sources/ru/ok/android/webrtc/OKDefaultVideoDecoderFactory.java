package ru.ok.android.webrtc;

import android.media.MediaCodecInfo;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.EglBase;
import org.webrtc.EncodedImage;
import org.webrtc.HardwareVideoDecoderFactory;
import org.webrtc.Predicate;
import org.webrtc.VideoCodecInfo;
import org.webrtc.VideoCodecStatus;
import org.webrtc.VideoDecoder;
import org.webrtc.VideoDecoderFactory;
import org.webrtc.VideoDecoderFallback;
import ru.ok.android.webrtc.OKDefaultVideoDecoderFactory;

/* JADX INFO: loaded from: classes5.dex */
public final class OKDefaultVideoDecoderFactory implements VideoDecoderFactory {
    public final EglBase.Context a;
    public final RTCLog b;
    public final Lazy c;
    public final Lazy d;
    public volatile boolean e;

    public static final class MyHardwareVideoDecoderFactory extends HardwareVideoDecoderFactory {
        public MyHardwareVideoDecoderFactory(EglBase.Context context) {
            super(context, new Predicate() { // from class: ru.ok.android.webrtc.OKDefaultVideoDecoderFactory$MyHardwareVideoDecoderFactory$$ExternalSyntheticLambda0
                @Override // org.webrtc.Predicate
                public final boolean test(Object obj) {
                    return OKDefaultVideoDecoderFactory.MyHardwareVideoDecoderFactory.a((MediaCodecInfo) obj);
                }
            });
        }

        public static final boolean a(MediaCodecInfo mediaCodecInfo) {
            return true;
        }
    }

    public static final class StubVideoDecoderFactory implements VideoDecoderFactory {
        public StubVideoDecoderFactory(RTCLog logger, Throwable cause) {
            Intrinsics.checkNotNullParameter(logger, "logger");
            Intrinsics.checkNotNullParameter(cause, "cause");
            logger.reportException("OKDefaultVideoDecoderFactory", "Video decoder factory init failed", cause);
        }

        @Override // org.webrtc.VideoDecoderFactory
        public VideoDecoder createDecoder(VideoCodecInfo videoCodecInfo) {
            return null;
        }
    }

    public static final class VideoDecoderLifecycleLogger implements VideoDecoder {
        public final VideoDecoder a;
        public final RTCLog b;

        public VideoDecoderLifecycleLogger(VideoDecoder source, VideoCodecInfo videoCodecInfo, RTCLog logger) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(logger, "logger");
            this.a = source;
            this.b = logger;
            logger.log("VideoDecoderLifecycleLogger", "createDecoder(" + getImplementationName() + "), codec: " + videoCodecInfo);
        }

        @Override // org.webrtc.VideoDecoder
        public long createNative(long j) {
            try {
                return this.a.createNative(j);
            } catch (Throwable th) {
                this.b.reportException("VideoDecoderLifecycleLogger", "Decoder createNative failed", new IllegalStateException("Error on decoder createNative", th));
                return 0L;
            }
        }

        @Override // org.webrtc.VideoDecoder
        public VideoCodecStatus decode(EncodedImage encodedImage, VideoDecoder.DecodeInfo decodeInfo, long j) {
            try {
                VideoCodecStatus videoCodecStatusDecode = this.a.decode(encodedImage, decodeInfo, j);
                Intrinsics.checkNotNull(videoCodecStatusDecode);
                return videoCodecStatusDecode;
            } catch (Throwable unused) {
                return VideoCodecStatus.ERROR;
            }
        }

        @Override // org.webrtc.VideoDecoder
        public String getImplementationName() {
            try {
                VideoDecoder videoDecoder = this.a;
                String implementationName = videoDecoder instanceof VideoDecoderFallback ? "VideoDecoderFallVideoDecoderFallbackback" : videoDecoder.getImplementationName();
                Intrinsics.checkNotNull(implementationName);
                return implementationName;
            } catch (Throwable unused) {
                return "VideoDecoderLifecycleLogger";
            }
        }

        @Override // org.webrtc.VideoDecoder
        public VideoCodecStatus initDecode(VideoDecoder.Settings settings, VideoDecoder.Callback callback) {
            this.b.log("VideoDecoderLifecycleLogger", "initDecode(cores=" + (settings != null ? Integer.valueOf(settings.numberOfCores) : null) + ", size=" + (settings != null ? Integer.valueOf(settings.width) : null) + "x" + (settings != null ? Integer.valueOf(settings.height) : null) + ")");
            try {
                VideoCodecStatus videoCodecStatusInitDecode = this.a.initDecode(settings, callback);
                Intrinsics.checkNotNull(videoCodecStatusInitDecode);
                return videoCodecStatusInitDecode;
            } catch (Throwable th) {
                this.b.reportException("VideoDecoderLifecycleLogger", "Decoder init failed", new IllegalStateException("Error on init decoder", th));
                return VideoCodecStatus.ERROR;
            }
        }

        @Override // org.webrtc.VideoDecoder
        public VideoCodecStatus release() {
            this.b.log("VideoDecoderLifecycleLogger", "release()");
            try {
                VideoCodecStatus videoCodecStatusRelease = this.a.release();
                Intrinsics.checkNotNull(videoCodecStatusRelease);
                return videoCodecStatusRelease;
            } catch (Throwable th) {
                this.b.reportException("VideoDecoderLifecycleLogger", "Decoder release failed", new IllegalStateException("Error on release decoder", th));
                return VideoCodecStatus.ERROR;
            }
        }
    }

    public OKDefaultVideoDecoderFactory(EglBase.Context context, RTCLog logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = context;
        this.b = logger;
        this.c = LazyKt.lazy(new s(this));
        this.d = LazyKt.lazy(new t(this));
        this.e = true;
    }

    public final VideoCodecInfo[] a() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        VideoCodecInfo[] supportedCodecs = ((VideoDecoderFactory) this.d.getValue()).getSupportedCodecs();
        Collections.addAll(linkedHashSet, Arrays.copyOf(supportedCodecs, supportedCodecs.length));
        VideoCodecInfo[] supportedCodecs2 = ((VideoDecoderFactory) this.c.getValue()).getSupportedCodecs();
        Set of = this.e ? SetsKt.setOf("H265") : SetsKt.setOf((Object[]) new String[]{"H265", "VP8", "VP9"});
        if (of.isEmpty()) {
            Collections.addAll(linkedHashSet, Arrays.copyOf(supportedCodecs2, supportedCodecs2.length));
        } else {
            Intrinsics.checkNotNull(supportedCodecs2);
            for (VideoCodecInfo videoCodecInfo : supportedCodecs2) {
                if (!of.contains(videoCodecInfo.name)) {
                    linkedHashSet.add(videoCodecInfo);
                }
            }
        }
        return (VideoCodecInfo[]) linkedHashSet.toArray(new VideoCodecInfo[0]);
    }

    @Override // org.webrtc.VideoDecoderFactory
    public VideoDecoder createDecoder(VideoCodecInfo videoCodecInfo) {
        try {
            return a(videoCodecInfo);
        } catch (Throwable th) {
            this.b.reportException("OKDefaultVideoDecoderFactory", "Can't create video decoder", th);
            return null;
        }
    }

    public final void disableHWVPX() {
        this.e = false;
    }

    @Override // org.webrtc.VideoDecoderFactory
    public VideoCodecInfo[] getSupportedCodecs() {
        try {
            return a();
        } catch (Throwable th) {
            this.b.reportException("OKDefaultVideoDecoderFactory", "get.supported.codecs.failed", th);
            return new VideoCodecInfo[0];
        }
    }

    public final VideoDecoder a(VideoCodecInfo videoCodecInfo) {
        VideoDecoder videoDecoderFallback;
        if (videoCodecInfo == null) {
            return null;
        }
        String str = videoCodecInfo.name;
        if ((Intrinsics.areEqual(str, "VP8") || Intrinsics.areEqual(str, "VP9")) && !this.e) {
            VideoDecoder videoDecoderCreateDecoder = ((VideoDecoderFactory) this.d.getValue()).createDecoder(videoCodecInfo);
            if (videoDecoderCreateDecoder != null) {
                return new VideoDecoderLifecycleLogger(videoDecoderCreateDecoder, videoCodecInfo, this.b);
            }
            return null;
        }
        try {
            videoDecoderFallback = ((VideoDecoderFactory) this.c.getValue()).createDecoder(videoCodecInfo);
        } catch (Exception e) {
            this.b.log("OKDefaultVideoDecoderFactory", "Hardware encoder creating failed! Error=" + e.getMessage());
            videoDecoderFallback = null;
        }
        VideoDecoder videoDecoderCreateDecoder2 = ((VideoDecoderFactory) this.d.getValue()).createDecoder(videoCodecInfo);
        if (videoDecoderFallback != null && videoDecoderCreateDecoder2 != null) {
            videoDecoderFallback = new VideoDecoderFallback(videoDecoderCreateDecoder2, videoDecoderFallback);
        } else if (videoDecoderFallback == null) {
            if (videoDecoderCreateDecoder2 == null) {
                return null;
            }
            videoDecoderFallback = videoDecoderCreateDecoder2;
        }
        return new VideoDecoderLifecycleLogger(videoDecoderFallback, videoCodecInfo, this.b);
    }
}

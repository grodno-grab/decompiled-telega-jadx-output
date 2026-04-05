package org.webrtc.tg;

/* JADX INFO: loaded from: classes5.dex */
public class VideoDecoderFallback extends WrappedNativeVideoDecoder {
    private final VideoDecoder fallback;
    private final VideoDecoder primary;

    private static native long nativeCreate(long j, VideoDecoder videoDecoder, VideoDecoder videoDecoder2);

    public VideoDecoderFallback(VideoDecoder videoDecoder, VideoDecoder videoDecoder2) {
        this.fallback = videoDecoder;
        this.primary = videoDecoder2;
    }

    @Override // org.webrtc.tg.WrappedNativeVideoDecoder, org.webrtc.tg.VideoDecoder
    public long createNative(long j) {
        return nativeCreate(j, this.fallback, this.primary);
    }
}

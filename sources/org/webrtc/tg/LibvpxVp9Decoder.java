package org.webrtc.tg;

/* JADX INFO: loaded from: classes5.dex */
public class LibvpxVp9Decoder extends WrappedNativeVideoDecoder {
    static native long nativeCreateDecoder();

    static native boolean nativeIsSupported();

    @Override // org.webrtc.tg.WrappedNativeVideoDecoder, org.webrtc.tg.VideoDecoder
    public long createNative(long j) {
        return nativeCreateDecoder();
    }
}

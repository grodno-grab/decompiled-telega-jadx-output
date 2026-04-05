package org.webrtc.tg;

/* JADX INFO: loaded from: classes5.dex */
public class LibvpxVp8Decoder extends WrappedNativeVideoDecoder {
    static native long nativeCreateDecoder(long j);

    @Override // org.webrtc.tg.WrappedNativeVideoDecoder, org.webrtc.tg.VideoDecoder
    public long createNative(long j) {
        return nativeCreateDecoder(j);
    }
}

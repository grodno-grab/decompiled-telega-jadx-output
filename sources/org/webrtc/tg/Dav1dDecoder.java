package org.webrtc.tg;

/* JADX INFO: loaded from: classes5.dex */
public class Dav1dDecoder extends WrappedNativeVideoDecoder {
    static native long nativeCreateDecoder();

    @Override // org.webrtc.tg.WrappedNativeVideoDecoder, org.webrtc.tg.VideoDecoder
    public long createNative(long j) {
        return nativeCreateDecoder();
    }
}

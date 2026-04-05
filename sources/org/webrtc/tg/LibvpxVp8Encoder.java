package org.webrtc.tg;

/* JADX INFO: loaded from: classes5.dex */
public class LibvpxVp8Encoder extends WrappedNativeVideoEncoder {
    static native long nativeCreateEncoder();

    @Override // org.webrtc.tg.WrappedNativeVideoEncoder, org.webrtc.tg.VideoEncoder
    public boolean isHardwareEncoder() {
        return false;
    }

    @Override // org.webrtc.tg.WrappedNativeVideoEncoder, org.webrtc.tg.VideoEncoder
    public long createNativeVideoEncoder() {
        return nativeCreateEncoder();
    }
}

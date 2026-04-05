package org.webrtc.tg;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class SoftwareVideoEncoderFactory implements VideoEncoderFactory {
    private static final String TAG = "SoftwareVideoEncoderFactory";
    private final long nativeFactory = nativeCreateFactory();

    private static native long nativeCreateEncoder(long j, VideoCodecInfo videoCodecInfo);

    private static native long nativeCreateFactory();

    private static native List<VideoCodecInfo> nativeGetSupportedCodecs(long j);

    @Override // org.webrtc.tg.VideoEncoderFactory
    public VideoEncoder createEncoder(VideoCodecInfo videoCodecInfo) {
        final long jNativeCreateEncoder = nativeCreateEncoder(this.nativeFactory, videoCodecInfo);
        if (jNativeCreateEncoder == 0) {
            Logging.w(TAG, "Trying to create encoder for unsupported format. " + videoCodecInfo);
            return null;
        }
        return new WrappedNativeVideoEncoder(this) { // from class: org.webrtc.tg.SoftwareVideoEncoderFactory.1
            @Override // org.webrtc.tg.WrappedNativeVideoEncoder, org.webrtc.tg.VideoEncoder
            public boolean isHardwareEncoder() {
                return false;
            }

            @Override // org.webrtc.tg.WrappedNativeVideoEncoder, org.webrtc.tg.VideoEncoder
            public long createNativeVideoEncoder() {
                return jNativeCreateEncoder;
            }
        };
    }

    @Override // org.webrtc.tg.VideoEncoderFactory
    public VideoCodecInfo[] getSupportedCodecs() {
        return (VideoCodecInfo[]) nativeGetSupportedCodecs(this.nativeFactory).toArray(new VideoCodecInfo[0]);
    }
}

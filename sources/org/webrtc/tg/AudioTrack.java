package org.webrtc.tg;

/* JADX INFO: loaded from: classes5.dex */
public class AudioTrack extends MediaStreamTrack {
    private static native void nativeSetVolume(long j, double d);

    public AudioTrack(long j) {
        super(j);
    }

    public void setVolume(double d) {
        nativeSetVolume(getNativeAudioTrack(), d);
    }

    long getNativeAudioTrack() {
        return getNativeMediaStreamTrack();
    }
}

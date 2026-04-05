package org.webrtc.tg.audio;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class LegacyAudioDeviceModule implements AudioDeviceModule {
    @Override // org.webrtc.tg.audio.AudioDeviceModule
    public long getNativeAudioDeviceModulePointer() {
        return 0L;
    }

    @Override // org.webrtc.tg.audio.AudioDeviceModule
    public void release() {
    }

    @Override // org.webrtc.tg.audio.AudioDeviceModule
    public void setSpeakerMute(boolean z) {
        org.webrtc.tg.voiceengine.WebRtcAudioTrack.setSpeakerMute(z);
    }

    @Override // org.webrtc.tg.audio.AudioDeviceModule
    public void setMicrophoneMute(boolean z) {
        org.webrtc.tg.voiceengine.WebRtcAudioRecord.setMicrophoneMute(z);
    }
}

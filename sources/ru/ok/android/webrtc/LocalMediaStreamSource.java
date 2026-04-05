package ru.ok.android.webrtc;

import org.webrtc.AudioTrack;
import org.webrtc.RtpSender;
import org.webrtc.Size;
import org.webrtc.VideoTrack;
import ru.ok.android.webrtc.mediarecord.ScreenShareRecord;
import ru.ok.android.webrtc.mediarecord.VideoRecord;
import ru.ok.android.webrtc.protocol.RtcTransport;
import ru.ok.android.webrtc.screenshare.ScreenCapturePermissionProvider;

/* JADX INFO: loaded from: classes5.dex */
public interface LocalMediaStreamSource {

    public interface DataChannelScreenCaptureHolder {
        void onDataChannelScreenCapturerBound();

        void onDataChannelScreenCapturerUnbound();
    }

    public interface EventListener {
        void onLocalMediaStreamChanged(LocalMediaStream localMediaStream);
    }

    public interface LocalMediaStream {
        void addEventListener(EventListener eventListener);

        void applyDataChannelScreenShare(MutableMediaSettings mutableMediaSettings, ScreenCapturePermissionProvider screenCapturePermissionProvider);

        void applyFastScreenShare(MutableMediaSettings mutableMediaSettings, ScreenCapturePermissionProvider screenCapturePermissionProvider);

        void bindTracksWith(RtpSender rtpSender, RtpSender rtpSender2);

        AudioTrack getAudioShareTrack();

        AudioTrack getAudioTrack();

        VideoRecord getCameraRecord();

        VideoTrack getCameraTrack();

        Size getCameraVideoSize();

        ScreenShareRecord getScreenShareRecord();

        VideoTrack getScreenShareTrack();

        int getScreenShareVideoHeight();

        int getScreenShareVideoWidth();

        String getStreamId();

        void initDataChannelScreenShareSender(DataChannelScreenCaptureHolder dataChannelScreenCaptureHolder, RtcTransport rtcTransport);

        void releaseDataChannelScreenShareSender(DataChannelScreenCaptureHolder dataChannelScreenCaptureHolder);

        void removeEventListener(EventListener eventListener);

        void throttleVideoSource(Float f, Float f2);
    }

    public interface OnScreenSizeChangedListener {
        void onScreenSizeChanged(int i, int i2);
    }

    public interface ScreenCaptureStateListener {
        void onScreenCaptureStarted(boolean z);

        void onScreenCaptureStopped(boolean z);
    }

    LocalMediaStream getMediaStream();
}

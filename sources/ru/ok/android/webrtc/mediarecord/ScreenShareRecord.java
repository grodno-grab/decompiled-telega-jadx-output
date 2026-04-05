package ru.ok.android.webrtc.mediarecord;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.CapturerObserver;
import org.webrtc.EglBase;
import org.webrtc.MediaStream;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.VideoCapturer;
import org.webrtc.VideoSource;
import org.webrtc.VideoTrack;
import ru.ok.android.webrtc.LocalMediaStreamSource;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.rotation.RotationProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class ScreenShareRecord extends MediaRecord implements BaseVideoRecord {
    public final PeerConnectionFactory f;
    public SurfaceTextureHelper g;
    public final RtpScreenCapturerObserver h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenShareRecord(PeerConnectionFactory peerConnectionFactory, String trackId, MediaStream mediaStream, RTCLog log, LocalMediaStreamSource.ScreenCaptureStateListener screenCaptureListener, RotationProvider rotationProvider) {
        super(trackId, mediaStream, log);
        Intrinsics.checkNotNullParameter(peerConnectionFactory, "peerConnectionFactory");
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(screenCaptureListener, "screenCaptureListener");
        Intrinsics.checkNotNullParameter(rotationProvider, "rotationProvider");
        this.f = peerConnectionFactory;
        this.h = new RtpScreenCapturerObserver(rotationProvider, screenCaptureListener);
    }

    public final void setCapturer(Context context, EglBase.Context eglContext, VideoCapturer videoCapturer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eglContext, "eglContext");
        Intrinsics.checkNotNullParameter(videoCapturer, "videoCapturer");
        RtpScreenCapturerObserver rtpScreenCapturerObserver = this.h;
        VideoSource videoSource = (VideoSource) getSource();
        CapturerObserver capturerObserver = videoSource != null ? videoSource.getCapturerObserver() : null;
        if (capturerObserver == null) {
            throw new IllegalStateException("Can't set capture in absence of video source");
        }
        rtpScreenCapturerObserver.setCapturerObserver(capturerObserver);
        SurfaceTextureHelper surfaceTextureHelper = this.g;
        if (surfaceTextureHelper != null) {
            surfaceTextureHelper.dispose();
        }
        SurfaceTextureHelper surfaceTextureHelperCreate = SurfaceTextureHelper.create("ScreenCapturerThread", eglContext);
        this.g = surfaceTextureHelperCreate;
        videoCapturer.initialize(surfaceTextureHelperCreate, context.getApplicationContext(), this.h);
    }

    public final void setVideoMaxDimension(int i, int i2, int i3) {
        VideoDimension videoDimensionCalculateDimension = calculateDimension(i, i2, i3);
        if (videoDimensionCalculateDimension == null) {
            return;
        }
        VideoSource videoSource = (VideoSource) getSource();
        if (videoSource != null) {
            videoSource.adaptOutputFormat(videoDimensionCalculateDimension.getLandscapeWidth(), videoDimensionCalculateDimension.getLandscapeHeight(), videoDimensionCalculateDimension.getPortraitWidth(), videoDimensionCalculateDimension.getPortraitHeight(), i3);
        }
        RTCLog log = getLog();
        String logTag = getLogTag();
        Intrinsics.checkNotNullExpressionValue(logTag, "<get-logTag>(...)");
        log.log(logTag, "Set screenshare dimensions to " + videoDimensionCalculateDimension.getLandscapeWidth() + " x " + videoDimensionCalculateDimension.getLandscapeHeight() + " by requested " + i + " x " + i2 + " fps " + i3);
    }

    public String toString() {
        return "OkSdkScreenShareRecord";
    }

    @Override // ru.ok.android.webrtc.mediarecord.MediaRecord
    public void afterCreateTrack(MediaStream mediaStream, VideoTrack track) {
        Intrinsics.checkNotNullParameter(track, "track");
        if (mediaStream != null) {
            mediaStream.addTrack(track);
        }
    }

    @Override // ru.ok.android.webrtc.mediarecord.MediaRecord
    public void beforeRemoveTrack(MediaStream mediaStream, VideoTrack track) {
        Intrinsics.checkNotNullParameter(track, "track");
        if (mediaStream != null) {
            mediaStream.removeTrack(track);
        }
        SurfaceTextureHelper surfaceTextureHelper = this.g;
        if (surfaceTextureHelper != null) {
            surfaceTextureHelper.dispose();
        }
        this.g = null;
    }

    @Override // ru.ok.android.webrtc.mediarecord.MediaRecord
    public VideoSource createSource() {
        VideoSource videoSourceCreateVideoSource = this.f.createVideoSource(false);
        Intrinsics.checkNotNullExpressionValue(videoSourceCreateVideoSource, "createVideoSource(...)");
        return videoSourceCreateVideoSource;
    }

    @Override // ru.ok.android.webrtc.mediarecord.MediaRecord
    public VideoTrack createTrack(String trackId, VideoSource source) {
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(source, "source");
        VideoTrack videoTrackCreateVideoTrack = this.f.createVideoTrack(trackId, source);
        Intrinsics.checkNotNullExpressionValue(videoTrackCreateVideoTrack, "createVideoTrack(...)");
        return videoTrackCreateVideoTrack;
    }
}

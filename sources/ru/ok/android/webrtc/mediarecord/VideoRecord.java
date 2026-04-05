package ru.ok.android.webrtc.mediarecord;

import android.content.Context;
import android.graphics.Matrix;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.webrtc.CapturerObserver;
import org.webrtc.EglBase;
import org.webrtc.MediaStream;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.Size;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.VideoCapturer;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSource;
import org.webrtc.VideoTrack;
import org.webrtc.YuvConverter;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: loaded from: classes5.dex */
public final class VideoRecord extends MediaRecord implements BaseVideoRecord, SurfaceTextureHelper.FrameGeometryAdjuster {
    public final PeerConnectionFactory f;
    public final boolean g;
    public final EventListener h;
    public SurfaceTextureHelper i;
    public CameraObserver j;
    public final VideoFrameTransform k;
    public volatile Size l;
    public volatile float m;

    public final class CameraObserver implements CapturerObserver {
        public final CapturerObserver a;
        public final /* synthetic */ VideoRecord b;

        public CameraObserver(VideoRecord videoRecord, CapturerObserver delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.b = videoRecord;
            this.a = delegate;
        }

        @Override // org.webrtc.CapturerObserver
        public void onCapturerStarted(boolean z) {
            this.b.getLog().log("VideoRecord", "Capture started (success=" + z + "), notify listener");
            EventListener eventListener = this.b.h;
            if (eventListener != null) {
                eventListener.onCaptureStateChanged(z, !z);
            }
        }

        @Override // org.webrtc.CapturerObserver
        public void onCapturerStopped() {
            this.b.getLog().log("VideoRecord", "Capture stopped, notify listener");
            EventListener eventListener = this.b.h;
            if (eventListener != null) {
                eventListener.onCaptureStateChanged(false, false);
            }
        }

        @Override // org.webrtc.CapturerObserver
        public void onFrameCaptured(VideoFrame videoFrame) {
            this.a.onFrameCaptured(videoFrame);
        }
    }

    public interface EventListener {
        void onCaptureStateChanged(boolean z, boolean z2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoRecord(PeerConnectionFactory peerConnectionFactory, String trackId, MediaStream mediaStream, Integer num, boolean z, boolean z2, EventListener eventListener, RTCLog log) {
        super(trackId, mediaStream, log);
        Intrinsics.checkNotNullParameter(peerConnectionFactory, "peerConnectionFactory");
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(log, "log");
        this.f = peerConnectionFactory;
        this.g = z2;
        this.h = eventListener;
        this.k = new VideoFrameTransform(z, num != null ? num.intValue() : 960, new a(this));
        this.l = new Size(960, 540);
        this.m = 1.0f;
    }

    public final void a() {
        VideoSource videoSource = (VideoSource) getSource();
        if (videoSource == null) {
            getLog().log(getLogTag(), "No source while trying to update video format");
            return;
        }
        Size sizeTransformToSize = this.k.transformToSize(this.l.width, this.l.height);
        if (sizeTransformToSize == null) {
            sizeTransformToSize = new Size(960, 540);
        }
        getLog().log(getLogTag(), "Apply output format adaptation: size= " + sizeTransformToSize.width + "x" + sizeTransformToSize.height);
        videoSource.adaptOutputFormat(sizeTransformToSize.width, sizeTransformToSize.height, MathKt.roundToInt(this.m * 24.0f));
    }

    @Override // org.webrtc.SurfaceTextureHelper.FrameGeometryAdjuster
    public SurfaceTextureHelper.FrameGeometry adjustFrameGeometry(Matrix initialTransform, int i, int i2) {
        Intrinsics.checkNotNullParameter(initialTransform, "initialTransform");
        return this.k.transform(i, i2).apply(initialTransform, i, i2);
    }

    public final Size getCameraDimensions(Size videoAdapterVideoSize) {
        Intrinsics.checkNotNullParameter(videoAdapterVideoSize, "videoAdapterVideoSize");
        Size sizeTransformToSize = this.k.transformToSize(videoAdapterVideoSize.width, videoAdapterVideoSize.height);
        return sizeTransformToSize == null ? videoAdapterVideoSize : sizeTransformToSize;
    }

    @Override // ru.ok.android.webrtc.mediarecord.MediaRecord
    public String getLogTag() {
        return "VideoRecord";
    }

    public final void onCaptureFormatChanged(int i, int i2) {
        getLog().log(getLogTag(), "Camera capture dimensions were changed to " + i + "x" + i2);
        this.l.width = i;
        this.l.height = i2;
        a();
    }

    @Override // ru.ok.android.webrtc.mediarecord.MediaRecord
    public void release() {
        super.release();
        this.j = null;
    }

    public final void restrictMaxDimension(Integer num) {
        getLog().log(getLogTag(), "Set restriction to video frame max dimension: " + num);
        this.k.restrictMaxDimension(num);
        a();
    }

    public final void scaleCameraFrameRate(Float f) {
        this.m = (f == null || f.floatValue() <= 0.0f || ((double) f.floatValue()) >= 1.0d) ? 1.0f : f.floatValue();
        a();
    }

    public final void scaleCameraFrameSize(Float f) {
        this.k.setScaleRestriction(f);
        a();
    }

    public final void setCapturer(Context context, EglBase.Context eglContext, VideoCapturer videoCapturer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eglContext, "eglContext");
        Intrinsics.checkNotNullParameter(videoCapturer, "videoCapturer");
        VideoSource videoSource = (VideoSource) getSource();
        CapturerObserver capturerObserver = videoSource != null ? videoSource.getCapturerObserver() : null;
        if (capturerObserver == null) {
            throw new IllegalStateException("Can't set capture in absence of video source");
        }
        if (this.i == null) {
            this.i = SurfaceTextureHelper.create("VideoCapturerThread", eglContext, false, new YuvConverter(), null, this);
            this.j = new CameraObserver(this, capturerObserver);
            videoCapturer.initialize(this.i, context.getApplicationContext(), this.j);
        } else {
            throw new IllegalStateException("An attempt to create surface texture screencast=" + this.g + ", while got one");
        }
    }

    public String toString() {
        return "OkSdkVideoRecord(isScreenCast=" + this.g + ")";
    }

    @Override // ru.ok.android.webrtc.mediarecord.MediaRecord
    public void afterCreateTrack(MediaStream mediaStream, VideoTrack track) {
        Intrinsics.checkNotNullParameter(track, "track");
        track.setContentHint(this.g ? VideoTrack.ContentHint.TEXT : VideoTrack.ContentHint.NONE);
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
        SurfaceTextureHelper surfaceTextureHelper = this.i;
        if (surfaceTextureHelper != null) {
            surfaceTextureHelper.dispose();
        }
        this.i = null;
    }

    @Override // ru.ok.android.webrtc.mediarecord.MediaRecord
    public VideoSource createSource() {
        VideoSource videoSourceCreateVideoSource = this.f.createVideoSource(this.g);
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

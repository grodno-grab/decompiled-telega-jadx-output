package ru.ok.android.webrtc.camera;

import android.content.Context;
import android.media.MediaRecorder;
import android.os.Build;
import android.os.Handler;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.webrtc.CameraVideoCapturer;
import org.webrtc.CapturerObserver;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
import org.webrtc.YuvConverter;
import ru.ok.android.webrtc.CapturedFrameInterceptor;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.stat.camera.CameraStatCollector;

/* JADX INFO: loaded from: classes5.dex */
public final class PatchedVideoCapturer implements CameraVideoCapturer, CameraPreviewSupport {
    public final CameraVideoCapturer a;
    public final CameraStatCollector c;
    public final RTCLog d;
    public YuvConverter e;
    public SurfaceTextureHelper f;
    public volatile VideoSink g;

    public final class FrameProcessor implements CapturerObserver {
        public final CapturerObserver a;

        public FrameProcessor(CapturerObserver capturerObserver) {
            this.a = capturerObserver;
        }

        @Override // org.webrtc.CapturerObserver
        public void onCapturerStarted(boolean z) {
            PatchedVideoCapturer.this.d.log("PatchedVideoCapturer", "onCapturerStarted");
            CapturerObserver capturerObserver = this.a;
            if (capturerObserver != null) {
                capturerObserver.onCapturerStarted(z);
            }
            PatchedVideoCapturer.access$getFrameInterceptor$p(PatchedVideoCapturer.this);
        }

        @Override // org.webrtc.CapturerObserver
        public void onCapturerStopped() {
            PatchedVideoCapturer.this.d.log("PatchedVideoCapturer", "onCapturerStopped");
            CapturerObserver capturerObserver = this.a;
            if (capturerObserver != null) {
                capturerObserver.onCapturerStopped();
            }
            PatchedVideoCapturer.access$getFrameInterceptor$p(PatchedVideoCapturer.this);
        }

        @Override // org.webrtc.CapturerObserver
        public void onFrameCaptured(VideoFrame capturedFrame) {
            Intrinsics.checkNotNullParameter(capturedFrame, "capturedFrame");
            PatchedVideoCapturer.this.c.onCameraFrame$webrtc_android_sdk_release(capturedFrame);
            if (this.a == null) {
                return;
            }
            VideoSink previewRenderer = PatchedVideoCapturer.this.getPreviewRenderer();
            PatchedVideoCapturer.access$getFrameInterceptor$p(PatchedVideoCapturer.this);
            if (StringsKt.equals(Build.MANUFACTURER, "xiaomi", true) || !(capturedFrame.getBuffer() instanceof VideoFrame.TextureBuffer)) {
                if (previewRenderer != null) {
                    previewRenderer.onFrame(capturedFrame);
                }
                this.a.onFrameCaptured(capturedFrame);
                return;
            }
            VideoFrame.Buffer buffer = capturedFrame.getBuffer();
            Intrinsics.checkNotNull(buffer, "null cannot be cast to non-null type org.webrtc.VideoFrame.TextureBuffer");
            int rotation = capturedFrame.getRotation();
            SurfaceTextureHelper surfaceTextureHelper = PatchedVideoCapturer.this.f;
            Intrinsics.checkNotNull(surfaceTextureHelper);
            Handler handler = surfaceTextureHelper.getHandler();
            Intrinsics.checkNotNullExpressionValue(handler, "getHandler(...)");
            YuvConverter yuvConverter = PatchedVideoCapturer.this.e;
            Intrinsics.checkNotNull(yuvConverter);
            VideoFrame videoFrame = new VideoFrame(new RotatedTextureBufferWrapper((VideoFrame.TextureBuffer) buffer, rotation, handler, yuvConverter), 0, capturedFrame.getTimestampNs());
            if (previewRenderer != null) {
                previewRenderer.onFrame(videoFrame);
            }
            this.a.onFrameCaptured(videoFrame);
        }
    }

    public PatchedVideoCapturer(CameraVideoCapturer capturer, CapturedFrameInterceptor capturedFrameInterceptor, CameraStatCollector cameraStatCollector, RTCLog log) {
        Intrinsics.checkNotNullParameter(capturer, "capturer");
        Intrinsics.checkNotNullParameter(cameraStatCollector, "cameraStatCollector");
        Intrinsics.checkNotNullParameter(log, "log");
        this.a = capturer;
        this.c = cameraStatCollector;
        this.d = log;
    }

    public static final /* synthetic */ CapturedFrameInterceptor access$getFrameInterceptor$p(PatchedVideoCapturer patchedVideoCapturer) {
        patchedVideoCapturer.getClass();
        return null;
    }

    @Override // org.webrtc.CameraVideoCapturer
    public void addMediaRecorderToCamera(MediaRecorder mediaRecorder, CameraVideoCapturer.MediaRecorderHandler mediaRecorderHandler) {
        Intrinsics.checkNotNullParameter(mediaRecorder, "mediaRecorder");
        Intrinsics.checkNotNullParameter(mediaRecorderHandler, "mediaRecorderHandler");
        this.d.log("PatchedVideoCapturer", "addMediaRecorderToCamera");
    }

    @Override // org.webrtc.VideoCapturer
    public void changeCaptureFormat(int i, int i2, int i3) {
        this.a.changeCaptureFormat(i, i2, i3);
    }

    @Override // org.webrtc.VideoCapturer
    public void dispose() {
        this.a.dispose();
    }

    public VideoSink getPreviewRenderer() {
        return this.g;
    }

    @Override // org.webrtc.VideoCapturer
    public void initialize(SurfaceTextureHelper surfaceTextureHelper, Context context, CapturerObserver capturerObserver) {
        Intrinsics.checkNotNullParameter(surfaceTextureHelper, "surfaceTextureHelper");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(capturerObserver, "capturerObserver");
        this.d.log("PatchedVideoCapturer", "initialize");
        if (this.f != null) {
            throw new IllegalStateException("Repeated initialization");
        }
        this.f = surfaceTextureHelper;
        try {
            Field declaredField = SurfaceTextureHelper.class.getDeclaredField("yuvConverter");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(surfaceTextureHelper);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.webrtc.YuvConverter");
            this.e = (YuvConverter) obj;
        } catch (IllegalAccessException e) {
            this.d.logException("PatchedVideoCapturer", "Cant get yuv converter", e);
        } catch (NoSuchFieldException e2) {
            this.d.logException("PatchedVideoCapturer", "Cant get yuv converter", e2);
        }
        this.a.initialize(surfaceTextureHelper, context, new FrameProcessor(capturerObserver));
    }

    @Override // org.webrtc.VideoCapturer
    public boolean isScreencast() {
        this.d.log("PatchedVideoCapturer", "isScreencast");
        return this.a.isScreencast();
    }

    @Override // org.webrtc.CameraVideoCapturer
    public void removeMediaRecorderFromCamera(CameraVideoCapturer.MediaRecorderHandler mediaRecorderHandler) {
        Intrinsics.checkNotNullParameter(mediaRecorderHandler, "mediaRecorderHandler");
        this.d.log("PatchedVideoCapturer", "removeMediaRecorderFromCamera");
    }

    @Override // ru.ok.android.webrtc.camera.CameraPreviewSupport
    public void setPreviewRenderer(VideoSink videoSink) {
        this.g = videoSink;
    }

    @Override // org.webrtc.VideoCapturer
    public void startCapture(int i, int i2, int i3) {
        this.d.log("PatchedVideoCapturer", "startCapture");
        this.a.startCapture(i, i2, i3);
    }

    @Override // org.webrtc.VideoCapturer
    public void stopCapture() throws InterruptedException {
        this.d.log("PatchedVideoCapturer", "stopCapture");
        this.a.stopCapture();
    }

    @Override // org.webrtc.CameraVideoCapturer
    public void switchCamera(CameraVideoCapturer.CameraSwitchHandler cameraSwitchHandler) {
        Intrinsics.checkNotNullParameter(cameraSwitchHandler, "cameraSwitchHandler");
        this.d.log("PatchedVideoCapturer", "switchCamera");
        this.a.switchCamera(cameraSwitchHandler);
    }

    @Override // org.webrtc.CameraVideoCapturer
    public void switchCamera(CameraVideoCapturer.CameraSwitchHandler cameraSwitchHandler, String s) {
        Intrinsics.checkNotNullParameter(cameraSwitchHandler, "cameraSwitchHandler");
        Intrinsics.checkNotNullParameter(s, "s");
        this.d.log("PatchedVideoCapturer", "switchCamera");
        this.a.switchCamera(cameraSwitchHandler, s);
    }
}

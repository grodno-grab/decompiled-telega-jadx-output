package ru.ok.android.webrtc.utils;

import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
import org.webrtc.VideoTrack;

/* JADX INFO: loaded from: classes5.dex */
public final class VideoRendererProxy implements VideoSink {
    public volatile VideoSink a;
    public volatile boolean b;

    @Override // org.webrtc.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        if (this.b) {
            return;
        }
        onFrameForced(videoFrame);
    }

    public void onFrameForced(VideoFrame videoFrame) {
        VideoSink videoSink = this.a;
        if (videoSink != null) {
            videoSink.onFrame(videoFrame);
        }
    }

    public void safelyRemoveSelf(VideoTrack videoTrack) {
        try {
            videoTrack.removeSink(this);
        } catch (Exception unused) {
        }
    }

    public void setDelegate(VideoSink videoSink) {
        this.a = videoSink;
    }
}

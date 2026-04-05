package org.webrtc;

/* JADX INFO: loaded from: classes5.dex */
public interface VideoSink {
    @CalledByNative
    void onFrame(VideoFrame videoFrame);
}

package org.webrtc.tg;

/* JADX INFO: loaded from: classes5.dex */
public interface VideoSink {
    @CalledByNative
    void onFrame(VideoFrame videoFrame);

    default void setParentSink(VideoSink videoSink) {
    }
}

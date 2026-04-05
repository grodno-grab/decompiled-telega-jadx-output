package okcalls;

import org.webrtc.EncodedImage;

/* JADX INFO: loaded from: classes4.dex */
public interface k1 {
    String codec();

    int frameHeight();

    int frameWidth();

    void handleFrameDropStarted();

    String implName();

    boolean isReleased();

    void release();

    void submitFrame(EncodedImage encodedImage);
}

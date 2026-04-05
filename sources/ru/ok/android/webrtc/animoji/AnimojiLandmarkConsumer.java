package ru.ok.android.webrtc.animoji;

/* JADX INFO: loaded from: classes5.dex */
public interface AnimojiLandmarkConsumer {
    void onBgColor(int i);

    void onEndOfStream();

    void onLandmarks(Double[] dArr);
}

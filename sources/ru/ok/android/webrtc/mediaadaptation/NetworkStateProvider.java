package ru.ok.android.webrtc.mediaadaptation;

/* JADX INFO: loaded from: classes5.dex */
public interface NetworkStateProvider {
    void addListener(NetworkStateListener networkStateListener);

    void release();

    void removeListener(NetworkStateListener networkStateListener);
}

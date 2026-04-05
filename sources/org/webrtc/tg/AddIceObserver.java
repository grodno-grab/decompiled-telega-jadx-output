package org.webrtc.tg;

/* JADX INFO: loaded from: classes5.dex */
public interface AddIceObserver {
    @CalledByNative
    void onAddFailure(String str);

    @CalledByNative
    void onAddSuccess();
}

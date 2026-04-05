package org.webrtc.tg;

/* JADX INFO: loaded from: classes5.dex */
public interface RefCounted {
    @CalledByNative
    void release();

    @CalledByNative
    void retain();
}

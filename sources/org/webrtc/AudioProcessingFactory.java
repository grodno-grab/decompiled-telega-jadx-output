package org.webrtc;

/* JADX INFO: loaded from: classes5.dex */
public interface AudioProcessingFactory {
    @Deprecated
    default long createNative() {
        return 0L;
    }

    default long createNative(long j) {
        return createNative();
    }
}

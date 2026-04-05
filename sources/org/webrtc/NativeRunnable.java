package org.webrtc;

/* JADX INFO: loaded from: classes5.dex */
public class NativeRunnable {
    private final Runnable runnable;

    public NativeRunnable(Runnable runnable) {
        this.runnable = runnable;
    }

    @CalledByNative
    public void run() {
        this.runnable.run();
    }
}

package org.webrtc;

/* JADX INFO: loaded from: classes5.dex */
public class BreakpadBridge {
    private static native void nativeCrash();

    private static native void nativeInitBreakpad(String str);

    public static void initBreakpad(String str) {
        nativeInitBreakpad(str);
    }

    public static void crash() {
        nativeCrash();
    }
}

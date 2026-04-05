package org.webrtc.tg;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class ApplicationContextProvider {
    @CalledByNative
    public static Context getApplicationContext() {
        return ContextUtils.getApplicationContext();
    }
}

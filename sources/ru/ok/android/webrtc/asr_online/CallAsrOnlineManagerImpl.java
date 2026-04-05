package ru.ok.android.webrtc.asr_online;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.listeners.CallListeners;

/* JADX INFO: loaded from: classes5.dex */
public final class CallAsrOnlineManagerImpl implements CallAsrOnlineManager {
    public final CallListeners a;

    public CallAsrOnlineManagerImpl(CallListeners callListeners) {
        Intrinsics.checkNotNullParameter(callListeners, "callListeners");
        this.a = callListeners;
    }
}

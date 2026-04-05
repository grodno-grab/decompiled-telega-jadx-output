package ru.ok.android.externcalls.sdk.stat.icerestart;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;

/* JADX INFO: compiled from: IceRestartStat.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class IceRestartStat {
    private final Function0 getEventualStatSender;

    public IceRestartStat(Function0 getEventualStatSender) {
        Intrinsics.checkNotNullParameter(getEventualStatSender, "getEventualStatSender");
        this.getEventualStatSender = getEventualStatSender;
    }

    public final void onIceRestart() {
        CallEventualStatSender callEventualStatSender = (CallEventualStatSender) this.getEventualStatSender.invoke();
        if (callEventualStatSender != null) {
            CallEventualStatSender.send$default(callEventualStatSender, "ice_restart", null, null, 6, null);
        }
    }
}

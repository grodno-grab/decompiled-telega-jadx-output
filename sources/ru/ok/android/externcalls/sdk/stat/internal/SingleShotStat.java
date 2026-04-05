package ru.ok.android.externcalls.sdk.stat.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;

/* JADX INFO: compiled from: SingleShotStat.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class SingleShotStat {
    private final Function0 getEventualStatSender;
    private final AtomicBoolean isReported;

    public SingleShotStat(Function0 getEventualStatSender) {
        Intrinsics.checkNotNullParameter(getEventualStatSender, "getEventualStatSender");
        this.getEventualStatSender = getEventualStatSender;
        this.isReported = new AtomicBoolean(false);
    }

    public final void reportOnce(Function1 block) {
        CallEventualStatSender callEventualStatSender;
        Intrinsics.checkNotNullParameter(block, "block");
        if (!this.isReported.compareAndSet(false, true) || (callEventualStatSender = (CallEventualStatSender) this.getEventualStatSender.invoke()) == null) {
            return;
        }
        block.invoke(callEventualStatSender);
    }
}

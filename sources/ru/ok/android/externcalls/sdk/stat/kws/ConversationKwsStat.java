package ru.ok.android.externcalls.sdk.stat.kws;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;

/* JADX INFO: compiled from: ConversationKwsStat.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ConversationKwsStat {
    private final Function0 getEventualStatSender;

    public ConversationKwsStat(Function0 getEventualStatSender) {
        Intrinsics.checkNotNullParameter(getEventualStatSender, "getEventualStatSender");
        this.getEventualStatSender = getEventualStatSender;
    }

    public final void onKeyword(float f) {
        CallEventualStatSender callEventualStatSender = (CallEventualStatSender) this.getEventualStatSender.invoke();
        if (callEventualStatSender != null) {
            callEventualStatSender.send("bad_call_detected_by_audio_spotter", EventItemValueKt.toEventItemValue(MathKt.roundToInt(f * 100)), new EventItemsMap().set("string_value", "не слышу"));
        }
    }
}

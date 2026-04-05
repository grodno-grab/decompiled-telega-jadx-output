package ru.ok.android.externcalls.sdk.stat.candidateschanged;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.CandidatePairChangeEvent;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;

/* JADX INFO: compiled from: IceCandidatePairChangedStat.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class IceCandidatePairChangedStat {
    private static final Companion Companion = new Companion(null);
    private final Function0 getEventualStatSender;

    public IceCandidatePairChangedStat(Function0 getEventualStatSender) {
        Intrinsics.checkNotNullParameter(getEventualStatSender, "getEventualStatSender");
        this.getEventualStatSender = getEventualStatSender;
    }

    public final void onSelectedCandidatePairChanged(CandidatePairChangeEvent event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("lastDataReceivedMs", event.lastDataReceivedMs);
        jSONObject.put("reason", event.reason);
        jSONObject.put("local", new JSONObject().put("sdp", event.local.sdp));
        jSONObject.put("remote", new JSONObject().put("sdp", event.remote.sdp));
        CallEventualStatSender callEventualStatSender = (CallEventualStatSender) this.getEventualStatSender.invoke();
        if (callEventualStatSender != null) {
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            CallEventualStatSender.send$default(callEventualStatSender, "ice_candidates_changed", EventItemValueKt.toEventItemValue(string), null, 4, null);
        }
    }

    /* JADX INFO: compiled from: IceCandidatePairChangedStat.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

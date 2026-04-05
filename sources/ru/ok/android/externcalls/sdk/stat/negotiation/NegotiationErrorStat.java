package ru.ok.android.externcalls.sdk.stat.negotiation;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.SessionDescription;
import ru.dahl.messenger.utils.Tracker;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;
import ru.ok.android.webrtc.stat.NegotiationError;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;

/* JADX INFO: compiled from: NegotiationErrorStat.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class NegotiationErrorStat {
    private static final Companion Companion = new Companion(null);
    private final Function0 getEventualStatSender;

    /* JADX INFO: compiled from: NegotiationErrorStat.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NegotiationError.Type.values().length];
            try {
                iArr[NegotiationError.Type.CREATE_OFFER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NegotiationError.Type.CREATE_ANSWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NegotiationError.Type.SET_LOCAL_OFFER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NegotiationError.Type.SET_REMOTE_OFFER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NegotiationError.Type.SET_LOCAL_ANSWER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[NegotiationError.Type.SET_REMOTE_ANSWER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[NegotiationError.Type.SET_LOCAL_PRANSWER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[NegotiationError.Type.SET_REMOTE_PRANSWER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[NegotiationError.Type.SET_LOCAL_ROLLBACK.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[NegotiationError.Type.SET_REMOTE_ROLLBACK.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public NegotiationErrorStat(Function0 getEventualStatSender) {
        Intrinsics.checkNotNullParameter(getEventualStatSender, "getEventualStatSender");
        this.getEventualStatSender = getEventualStatSender;
    }

    public final void onError(NegotiationError error) throws JSONException {
        Intrinsics.checkNotNullParameter(error, "error");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error", error.getMessage());
        SessionDescription localSdp = error.getLocalSdp();
        if (localSdp != null) {
            jSONObject.put("local", sdpJson(localSdp));
        }
        SessionDescription remoteSdp = error.getRemoteSdp();
        if (remoteSdp != null) {
            jSONObject.put("remote", sdpJson(remoteSdp));
        }
        CallEventualStatSender callEventualStatSender = (CallEventualStatSender) this.getEventualStatSender.invoke();
        if (callEventualStatSender != null) {
            String statName = toStatName(error.getType());
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            CallEventualStatSender.send$default(callEventualStatSender, statName, EventItemValueKt.toEventItemValue(string), null, 4, null);
        }
    }

    private final JSONObject sdpJson(SessionDescription sessionDescription) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sdp", sessionDescription.description);
        jSONObject.put(Tracker.InviteAnalyticsConstants.PARAM_TYPE, sessionDescription.type);
        return jSONObject;
    }

    private final String toStatName(NegotiationError.Type type) {
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                return "sdp_create_offer";
            case 2:
                return "sdp_create_answer";
            case 3:
                return "sdp_set_local_offer";
            case 4:
                return "sdp_set_remote_offer";
            case 5:
                return "sdp_set_local_answer";
            case 6:
                return "sdp_set_remote_answer";
            case 7:
                return "sdp_set_local_pranswer";
            case 8:
                return "sdp_set_remote_pranswer";
            case 9:
                return "sdp_set_local_rollback";
            case 10:
                return "sdp_set_remote_rollback";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: NegotiationErrorStat.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

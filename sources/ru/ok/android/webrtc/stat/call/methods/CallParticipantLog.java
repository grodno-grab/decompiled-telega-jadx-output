package ru.ok.android.webrtc.stat.call.methods;

import android.net.ConnectivityManager;
import android.telephony.TelephonyManager;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.RTCStatistics;
import ru.ok.android.webrtc.media_options.MediaOptionState;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.stat.CallAnalytics;
import ru.ok.android.webrtc.stat.call.time.TimeDelta;
import ru.ok.android.webrtc.utils.MiscHelper;

/* JADX INFO: loaded from: classes5.dex */
public final class CallParticipantLog {
    public final CallAnalytics a;
    public final ConnectivityManager b;
    public final TelephonyManager c;
    public final TimeDelta d;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MediaOptionState.values().length];
            try {
                iArr[MediaOptionState.UNMUTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaOptionState.UNMUTED_BUT_MUTED_ONCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MediaOptionState.MUTED_PERMANENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MediaOptionState.MUTED_PERMANENT_BUT_UNMUTED_ONCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CallParticipantLog(CallAnalytics analytics, ConnectivityManager connectivityManager, TelephonyManager telephonyManager) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        Intrinsics.checkNotNullParameter(telephonyManager, "telephonyManager");
        this.a = analytics;
        this.b = connectivityManager;
        this.c = telephonyManager;
        this.d = new TimeDelta();
    }

    public static void a(CallParticipant.ParticipantId participantId, CallParticipant callParticipant, HashMap map) {
        String stringValue = participantId.toStringValue();
        Intrinsics.checkNotNullExpressionValue(stringValue, "toStringValue(...)");
        map.put("participant_id", stringValue);
        if (callParticipant != null) {
            if (callParticipant.isCallAccepted()) {
                map.put("participant_accept_peer_id", callParticipant.getAcceptedCallPeer().getId());
            }
            String string = Boolean.toString(callParticipant.isConnected());
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            map.put("participant_connected", string);
            MediaOptionState audioOptionState = callParticipant.getAudioOptionState();
            int[] iArr = WhenMappings.$EnumSwitchMapping$0;
            int i = iArr[audioOptionState.ordinal()];
            if (i == 1) {
                map.put("participant_audio_option_state", "UNMUTE");
            } else if (i == 2) {
                map.put("participant_audio_option_state", "MUTE");
            } else if (i == 3 || i == 4) {
                map.put("participant_audio_option_state", "MUTE_PERMANENT");
            }
            int i2 = iArr[callParticipant.getVideoOptionState().ordinal()];
            if (i2 == 1) {
                map.put("participant_video_option_state", "UNMUTE");
            } else if (i2 == 2) {
                map.put("participant_video_option_state", "MUTE");
            } else if (i2 == 3 || i2 == 4) {
                map.put("participant_video_option_state", "MUTE_PERMANENT");
            }
            int i3 = iArr[callParticipant.getScreenshareOptionState().ordinal()];
            if (i3 == 1) {
                map.put("participant_screenshare_option_state", "UNMUTE");
            } else if (i3 == 2) {
                map.put("participant_screenshare_option_state", "MUTE");
            } else if (i3 == 3 || i3 == 4) {
                map.put("participant_screenshare_option_state", "MUTE_PERMANENT");
            }
            map.put("participant_audio_enabled", String.valueOf(callParticipant.isAudioEnabled()));
            map.put("participant_video_enabled", String.valueOf(callParticipant.isVideoEnabled()));
            map.put("participant_screen_cast_enabled", String.valueOf(callParticipant.mediaSettings.isScreenCaptureEnabled()));
        }
    }

    public final void logRemoveParticipant(CallParticipant.ParticipantId participantId, CallParticipant callParticipant) {
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        Long timeDeltaMs = this.d.getTimeDeltaMs();
        if (timeDeltaMs != null) {
            long jLongValue = timeDeltaMs.longValue();
            HashMap map = new HashMap();
            String conversationId = this.a.getStat().conversationId;
            Intrinsics.checkNotNullExpressionValue(conversationId, "conversationId");
            map.put("vcid", conversationId);
            map.put("stat_time_delta", String.valueOf(jLongValue));
            String networkType = MiscHelper.getNetworkType(this.b, this.c);
            Intrinsics.checkNotNullExpressionValue(networkType, "getNetworkType(...)");
            map.put("network_type", networkType);
            a(participantId, callParticipant, map);
            this.a.getStat().log(RTCStatistics.COLLECTOR_WEBRTC, "callRemoveParticipant", map);
        }
    }

    public final void reset() {
        this.d.reset();
    }
}

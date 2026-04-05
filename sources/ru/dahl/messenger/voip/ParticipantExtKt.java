package ru.dahl.messenger.voip;

import android.os.SystemClock;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.TLRPC;
import ru.dahl.messenger.calls.entity.Participant;

/* JADX INFO: compiled from: ParticipantExt.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ParticipantExtKt {
    public static final TLRPC.GroupCallParticipant toGroupCallParticipant(Participant participant, int i, boolean z, boolean z2) {
        TLRPC.Peer tL_peerChat;
        Intrinsics.checkNotNullParameter(participant, "<this>");
        TLRPC.GroupCallParticipant groupCallParticipant = new TLRPC.GroupCallParticipant();
        Long longOrNull = StringsKt.toLongOrNull(participant.getId());
        long jLongValue = longOrNull != null ? longOrNull.longValue() : 0L;
        if (jLongValue >= 0) {
            tL_peerChat = new TLRPC.TL_peerUser();
            tL_peerChat.user_id = jLongValue;
        } else if (ChatObject.isChannel(jLongValue, i)) {
            tL_peerChat = new TLRPC.TL_peerChannel();
            tL_peerChat.channel_id = jLongValue;
        } else {
            tL_peerChat = new TLRPC.TL_peerChat();
            tL_peerChat.chat_id = jLongValue;
        }
        groupCallParticipant.tempId = participant.getId();
        groupCallParticipant.self = jLongValue == UserConfig.getInstance(i).clientUserId;
        groupCallParticipant.peer = tL_peerChat;
        groupCallParticipant.muted = !participant.getAudioEnabled();
        groupCallParticipant.hasVoice = participant.isTalking();
        groupCallParticipant.volume = participant.isTalking() ? AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_COUNT_UPPER_BOUND : 0;
        groupCallParticipant.can_self_unmute = true;
        groupCallParticipant.left = z;
        if (participant.isTalking()) {
            groupCallParticipant.lastSpeakTime = SystemClock.uptimeMillis();
        }
        if (participant.getScreenCaptureEnabled()) {
            TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo = new TLRPC.TL_groupCallParticipantVideo();
            tL_groupCallParticipantVideo.endpoint = "presentation_" + participant.getId();
            groupCallParticipant.presentation = tL_groupCallParticipantVideo;
            groupCallParticipant.presentationEndpoint = "presentation_" + participant.getId();
        } else if (participant.getVideoEnabled()) {
            TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo2 = new TLRPC.TL_groupCallParticipantVideo();
            tL_groupCallParticipantVideo2.endpoint = "video_" + participant.getId();
            groupCallParticipant.video = tL_groupCallParticipantVideo2;
            groupCallParticipant.videoEndpoint = "video_" + participant.getId();
        }
        groupCallParticipant.just_joined = z2;
        groupCallParticipant.displayName = participant.getDisplayName();
        return groupCallParticipant;
    }
}

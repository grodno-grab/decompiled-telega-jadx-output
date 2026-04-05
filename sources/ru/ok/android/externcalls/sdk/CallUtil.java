package ru.ok.android.externcalls.sdk;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.dc.DCAuthHelper;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.RTCLogConfiguration;
import ru.ok.android.webrtc.connection.BadNetworkIndicatorConfig;

/* JADX INFO: compiled from: CallUtil.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallUtil {
    public static final CallUtil INSTANCE = new CallUtil();
    public static final RTCLogConfiguration LOG_CONFIGURATION = new RTCLogConfiguration() { // from class: ru.ok.android.externcalls.sdk.CallUtil$LOG_CONFIGURATION$1
    };

    private CallUtil() {
    }

    public static final CallParams createCallParams(ConversationBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        CallParams.Bitrates bitratesCreateBitrates = builder.bitrates;
        if (bitratesCreateBitrates == null) {
            bitratesCreateBitrates = createBitrates();
        }
        CallParams.Bitrates bitrates = bitratesCreateBitrates;
        CallParams.Timeouts timeouts = builder.experiments.getTimeouts();
        if (timeouts == null) {
            timeouts = new CallParams.Timeouts(DCAuthHelper.LOAD_AND_APPLY_TIMEOUT_MS, 5, DCAuthHelper.LOAD_AND_APPLY_TIMEOUT_MS, 20000L, 10000L, 10000L, builder.mediaReceivingTimeoutMs, 12000L);
        }
        CallParams.Timeouts timeouts2 = timeouts;
        CallParams.MediaAdaptation mediaAdaptation = new CallParams.MediaAdaptation(new CallParams.MediaAdaptation.Settings(builder.isMediaAdaptationFeatureEnabledForP2PCall, builder.ptpCallMediaAdaptationConfig), new CallParams.MediaAdaptation.Settings(builder.isMediaAdaptationFeatureEnabledForGroupCall, builder.groupCallMediaAdaptationConfig));
        boolean z = builder.dnsResolverEnabled;
        boolean z2 = builder.isConsumerUpdateEnabled;
        boolean z3 = builder.isOnDemandTracksEnabled;
        boolean z4 = builder.enableLossRttBadConnectionHandling;
        List additionalWhitelistedCodecPrefixes = builder.additionalWhitelistedCodecPrefixes;
        Intrinsics.checkNotNullExpressionValue(additionalWhitelistedCodecPrefixes, "additionalWhitelistedCodecPrefixes");
        boolean z5 = builder.isDataChannelScreenshareRecvEnabled;
        boolean z6 = builder.isDataChannelScreenshareSendEnabled;
        int i = builder.videoTracksCount;
        boolean z7 = builder.fastRecoverEnabled;
        boolean z8 = builder.isWaitingRoomActivated;
        boolean z9 = builder.isSignalingDefaultValuesFilteringEnabled;
        boolean z10 = builder.isWebRTCCodecFilteringEnabled;
        String[] strArr = builder.audioCodecs;
        String[] strArr2 = builder.videoCodecs;
        boolean z11 = builder.showLocalVideoInOriginalQuality;
        boolean z12 = builder.isSessionRoomsFeatureEnabled;
        boolean z13 = builder.isAsrOnlineEnabled;
        CallParams.Experiments experiments = builder.experiments;
        boolean z14 = builder.isAudienceModeEnabled;
        boolean z15 = builder.serverTopologySuspendBelowMinBitrate;
        boolean z16 = builder.isFastScreenCaptureEnabled;
        boolean z17 = builder.isDeviceAudioShareEnabled;
        BadNetworkIndicatorConfig badNetworkIndicatorConfig = builder.badNetworkIndicatorConfig;
        Intrinsics.checkNotNullExpressionValue(badNetworkIndicatorConfig, "badNetworkIndicatorConfig");
        return new CallParams(bitrates, false, false, timeouts2, 1, z, z2, z3, z4, additionalWhitelistedCodecPrefixes, z5, z6, i, z7, z8, z9, z10, strArr, strArr2, z11, z12, mediaAdaptation, z13, experiments, z14, z15, z16, z17, badNetworkIndicatorConfig, true, builder.waitForAdminEnabled);
    }

    public static final CallParams.Bitrates createBitrates() {
        return new CallParams.Bitrates(204800, 512000, 2048000, 2048000, 8192, 16384, 32768, 65536, 65536);
    }
}

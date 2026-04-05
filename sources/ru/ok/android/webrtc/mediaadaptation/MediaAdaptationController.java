package ru.ok.android.webrtc.mediaadaptation;

import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.PeerVideoSettings;
import ru.ok.android.webrtc.PeerVideoSettingsBitrateTable;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class MediaAdaptationController implements NetworkStateListener, NetworkConditionProvider {
    public final NetworkStateProvider a;
    public final TimeProvider b;
    public final RTCLog c;
    public long d;
    public final MediaAdaptationConfig e;
    public PeerVideoSettings f;
    public MediaAdaptation$NetworkCondition g;
    public MediaAdaptation$NetworkState h;
    public final CopyOnWriteArrayList i;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MediaAdaptation$NetworkCondition.values().length];
            try {
                iArr[MediaAdaptation$NetworkCondition.BAD_LEVEL_1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaAdaptation$NetworkCondition.BAD_LEVEL_2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MediaAdaptationController(NetworkStateProvider networkStateProvider, MediaAdaptationConfig mediaAdaptationConfig, TimeProvider timeProvider, RTCLog logger) {
        Intrinsics.checkNotNullParameter(networkStateProvider, "networkStateProvider");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = networkStateProvider;
        this.b = timeProvider;
        this.c = logger;
        mediaAdaptationConfig = (mediaAdaptationConfig == null || !mediaAdaptationConfig.validate$webrtc_android_sdk_release(logger)) ? new MediaAdaptationConfig(null, null, 3, null) : mediaAdaptationConfig;
        this.e = mediaAdaptationConfig;
        this.g = MediaAdaptation$NetworkCondition.GOOD;
        this.h = new MediaAdaptation$NetworkState(0.0d, 0.0d);
        this.i = new CopyOnWriteArrayList();
        logger.log("MediaAdaptation", "Media adaptation control enabled. Configuration is " + mediaAdaptationConfig);
        networkStateProvider.addListener(this);
    }

    public final void a(MediaAdaptation$NetworkState mediaAdaptation$NetworkState) {
        this.c.log("MediaAdaptation", "Bad network detected. Current condition is " + this.g + ", state is " + mediaAdaptation$NetworkState);
        MediaAdaptation$NetworkCondition mediaAdaptation$NetworkCondition = mediaAdaptation$NetworkState.getRoundTripTimeMs() >= this.e.getBadNetwork().getRttEnterLevel2Mode() ? MediaAdaptation$NetworkCondition.BAD_LEVEL_2 : (this.g != MediaAdaptation$NetworkCondition.BAD_LEVEL_2 || mediaAdaptation$NetworkState.getRoundTripTimeMs() < this.e.getBadNetwork().getRttLeaveLevel2Mode()) ? MediaAdaptation$NetworkCondition.BAD_LEVEL_1 : this.g;
        this.d = this.b.getMsSinceBoot();
        if (this.g != mediaAdaptation$NetworkCondition) {
            a(mediaAdaptation$NetworkCondition, mediaAdaptation$NetworkState);
        }
    }

    @Override // ru.ok.android.webrtc.mediaadaptation.NetworkConditionProvider
    public void addEventListener(MediaAdaptation$EventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i.add(listener);
        MediaAdaptation$NetworkCondition mediaAdaptation$NetworkCondition = this.g;
        MediaAdaptation$NetworkConditionChange mediaAdaptation$NetworkConditionChange = new MediaAdaptation$NetworkConditionChange(mediaAdaptation$NetworkCondition, this.h, a(mediaAdaptation$NetworkCondition), this.g != MediaAdaptation$NetworkCondition.GOOD && this.e.getBadNetwork().getPreferHardwareVPXEncoder());
        this.c.log("MediaAdaptation", "Got new subscriber, trigger my state event: " + mediaAdaptation$NetworkConditionChange);
        listener.onNetworkConditionChanged(mediaAdaptation$NetworkConditionChange);
    }

    public final void b(MediaAdaptation$NetworkState mediaAdaptation$NetworkState) {
        this.c.log("MediaAdaptation", "Good network detected. Current condition is " + this.g + ", state is " + mediaAdaptation$NetworkState);
        if (this.e.getGoodNetwork().getRecoveryTimeoutMs() < 0) {
            this.c.log("MediaAdaptation", "Good network detected. Reconfiguring to good network mode is prohibited");
            return;
        }
        long msSinceBoot = this.b.getMsSinceBoot() - this.d;
        if (msSinceBoot <= this.e.getGoodNetwork().getRecoveryTimeoutMs()) {
            this.c.log("MediaAdaptation", "Good network detected. Do not update to good networks state because of " + msSinceBoot + " < " + this.e.getGoodNetwork().getRecoveryTimeoutMs());
            return;
        }
        MediaAdaptation$NetworkCondition mediaAdaptation$NetworkCondition = this.g;
        MediaAdaptation$NetworkCondition mediaAdaptation$NetworkCondition2 = MediaAdaptation$NetworkCondition.GOOD;
        if (mediaAdaptation$NetworkCondition != mediaAdaptation$NetworkCondition2) {
            this.c.log("MediaAdaptation", "Good network detected. Reconfigure to good network mode. Timeout " + msSinceBoot);
            a(mediaAdaptation$NetworkCondition2, mediaAdaptation$NetworkState);
        }
    }

    @Override // ru.ok.android.webrtc.mediaadaptation.NetworkStateListener
    public void onNetworkStateChanged(MediaAdaptation$NetworkState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        double lostPacketsFraction = state.getLostPacketsFraction();
        double roundTripTimeMs = state.getRoundTripTimeMs();
        if ((roundTripTimeMs <= this.e.getBadNetwork().getRttThreshold() && lostPacketsFraction >= this.e.getBadNetwork().getLostPacketsLimitForRttBelowLowBound()) || ((roundTripTimeMs > this.e.getBadNetwork().getRttThreshold() && lostPacketsFraction >= this.e.getBadNetwork().getLostPacketsLimitForRttAboveLowBound()) || roundTripTimeMs >= this.e.getBadNetwork().getRttEnterLevel2Mode())) {
            a(state);
            return;
        }
        if ((roundTripTimeMs < this.e.getGoodNetwork().getRttLowBound() && lostPacketsFraction <= this.e.getGoodNetwork().getLostPacketsLimitForRttLowBound()) || (roundTripTimeMs < this.e.getGoodNetwork().getRttHighBound() && lostPacketsFraction <= this.e.getGoodNetwork().getLostPacketsLimitForRttHighBound())) {
            b(state);
            return;
        }
        this.c.log("MediaAdaptation", "Ignore inbound state update " + state);
    }

    public final void onPeerVideoSettingsChange(PeerVideoSettings peerVideoSettings) {
        this.f = peerVideoSettings;
        a();
    }

    public final void release() {
        this.c.log("MediaAdaptation", "Releasing media adaptation controller");
        this.a.removeListener(this);
    }

    @Override // ru.ok.android.webrtc.mediaadaptation.NetworkConditionProvider
    public void removeEventListener(MediaAdaptation$EventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i.remove(listener);
    }

    public final void a(MediaAdaptation$NetworkCondition mediaAdaptation$NetworkCondition, MediaAdaptation$NetworkState mediaAdaptation$NetworkState) {
        this.c.log("MediaAdaptation", "Update network condition. Current condition is " + this.g + ", new one is " + mediaAdaptation$NetworkCondition + ", state is " + mediaAdaptation$NetworkState);
        this.g = mediaAdaptation$NetworkCondition;
        this.h = mediaAdaptation$NetworkState;
        a();
    }

    public final void a() {
        for (MediaAdaptation$EventListener mediaAdaptation$EventListener : this.i) {
            MediaAdaptation$NetworkCondition mediaAdaptation$NetworkCondition = this.g;
            mediaAdaptation$EventListener.onNetworkConditionChanged(new MediaAdaptation$NetworkConditionChange(mediaAdaptation$NetworkCondition, this.h, a(mediaAdaptation$NetworkCondition), this.g != MediaAdaptation$NetworkCondition.GOOD && this.e.getBadNetwork().getPreferHardwareVPXEncoder()));
        }
    }

    public final PeerVideoSettings a(MediaAdaptation$NetworkCondition mediaAdaptation$NetworkCondition) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        PeerVideoSettingsBitrateTable peerVideoSettingsBitrateTable;
        PeerVideoSettings peerVideoSettings = this.f;
        if (peerVideoSettings == null) {
            i = 1280;
            i2 = 1280;
            str = "maintain-framerate";
            i3 = 1000;
            i4 = 30;
            peerVideoSettingsBitrateTable = null;
        } else {
            int maxDimension = peerVideoSettings.getMaxDimension();
            int initialMaxDimension = peerVideoSettings.getInitialMaxDimension();
            int maxBitrateK = peerVideoSettings.getMaxBitrateK();
            int maxFrameRate = peerVideoSettings.getMaxFrameRate();
            PeerVideoSettingsBitrateTable bitrateTable = peerVideoSettings.getBitrateTable();
            String degradationPreference = peerVideoSettings.getDegradationPreference();
            str = degradationPreference == null ? "maintain-framerate" : degradationPreference;
            i = maxDimension;
            i2 = initialMaxDimension;
            i3 = maxBitrateK;
            i4 = maxFrameRate;
            peerVideoSettingsBitrateTable = bitrateTable;
        }
        int i5 = WhenMappings.$EnumSwitchMapping$0[mediaAdaptation$NetworkCondition.ordinal()];
        if (i5 == 1) {
            if (this.e.getBadNetwork().getLimitFrameSize()) {
                i = 640;
            }
            return new PeerVideoSettings(i, i2, this.e.getBadNetwork().getLimitBitrate() ? this.e.getBadNetwork().getVideoBitrateLevel1K() : i3, i4, str, peerVideoSettingsBitrateTable, 2, this.e.getBadNetwork().getSetTemporalLayers() ? 2 : 0, mediaAdaptation$NetworkCondition.name());
        }
        if (i5 != 2) {
            PeerVideoSettings peerVideoSettings2 = this.f;
            if (peerVideoSettings2 == null) {
                return new PeerVideoSettings(i, i2, i3, i4, str, peerVideoSettingsBitrateTable, 1, 0, mediaAdaptation$NetworkCondition.name());
            }
            return new PeerVideoSettings(peerVideoSettings2.getMaxDimension(), peerVideoSettings2.getInitialMaxDimension(), peerVideoSettings2.getMaxBitrateK(), peerVideoSettings2.getMaxFrameRate(), "maintain-framerate", peerVideoSettings2.getBitrateTable(), 1, peerVideoSettings2.getTemporalLayersCount(), mediaAdaptation$NetworkCondition.name());
        }
        if (this.e.getBadNetwork().getLimitFrameSize()) {
            i = 320;
        }
        return new PeerVideoSettings(i, i2, this.e.getBadNetwork().getLimitBitrate() ? this.e.getBadNetwork().getVideoBitrateLevel2K() : i3, i4, str, peerVideoSettingsBitrateTable, 4, this.e.getBadNetwork().getSetTemporalLayers() ? 3 : 0, mediaAdaptation$NetworkCondition.name());
    }
}

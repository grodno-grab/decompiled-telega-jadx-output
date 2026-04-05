package ru.ok.android.webrtc;

import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.ok.android.webrtc.PeerConnectionWebRtcParams;

/* JADX INFO: loaded from: classes5.dex */
public final class PeerConnectionParameters {
    public final PeerConnectionWebRtcParams a;
    public final RTCLog b;

    public static final class Builder {
        public PeerConnectionWebRtcParams a;
        public RTCLog b;

        public final PeerConnectionParameters build() {
            PeerConnectionWebRtcParams peerConnectionWebRtcParamsBuild = this.a;
            if (peerConnectionWebRtcParamsBuild == null) {
                peerConnectionWebRtcParamsBuild = new PeerConnectionWebRtcParams.Builder().build();
            }
            return new PeerConnectionParameters(peerConnectionWebRtcParamsBuild, this.b, null);
        }

        public final Builder setLogger(RTCLog rTCLog) {
            this.b = rTCLog;
            return this;
        }

        public final Builder setWebRtcParams(PeerConnectionWebRtcParams peerConnectionWebRtcParams) {
            this.a = peerConnectionWebRtcParams;
            return this;
        }
    }

    public PeerConnectionParameters(PeerConnectionWebRtcParams peerConnectionWebRtcParams, RTCLog rTCLog, DefaultConstructorMarker defaultConstructorMarker) {
        this.a = peerConnectionWebRtcParams;
        this.b = rTCLog;
    }

    public final RTCLog getLogger() {
        return this.b;
    }

    public final PeerConnectionWebRtcParams getWebRtcParams() {
        return this.a;
    }
}

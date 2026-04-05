package ru.ok.android.externcalls.sdk;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.NativeLibraryLoader;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: ConversationFactoryInitParams.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ConversationFactoryInitParams {
    private final Context context;
    private final PeerConnection peerConnection;

    public ConversationFactoryInitParams(Context context, PeerConnection peerConnection) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(peerConnection, "peerConnection");
        this.context = context;
        this.peerConnection = peerConnection;
    }

    public final Context getContext() {
        return this.context;
    }

    public final PeerConnection getPeerConnection() {
        return this.peerConnection;
    }

    /* JADX INFO: compiled from: ConversationFactoryInitParams.kt */
    public static final class Builder {
        private final Context context;
        private PeerConnection peerConnection;

        public Builder(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
        }

        public final Builder setPeerConnection(PeerConnection peerConnection) {
            Intrinsics.checkNotNullParameter(peerConnection, "peerConnection");
            this.peerConnection = peerConnection;
            return this;
        }

        public final ConversationFactoryInitParams build() {
            Context context = this.context;
            PeerConnection peerConnectionBuild = this.peerConnection;
            if (peerConnectionBuild == null) {
                peerConnectionBuild = new PeerConnection.Builder().build();
            }
            return new ConversationFactoryInitParams(context, peerConnectionBuild);
        }
    }

    /* JADX INFO: compiled from: ConversationFactoryInitParams.kt */
    public static final class PeerConnection {
        private final String bonusFieldTrials;
        private final boolean isAudioPipelineOffOnMuteEnabled;
        private final boolean isEarlyAudioPlayoutEnabled;
        private final boolean isEarlyAudioRecordingEnabled;
        private final boolean isOpusDREDEnabledP2p;
        private final boolean isOpusDREDEnabledServer;
        private final boolean isREDEnabledP2P;
        private final boolean isREDEnabledServer;
        private final boolean isSharedSocketDisabledForICE;
        private final NativeLibraryLoader libraryLoader;
        private final RTCLog logger;
        private final Integer rttMultCapMs;
        private final String tcpMarker;
        private final String udpMarker;

        public PeerConnection(String str, Integer num, boolean z, boolean z2, String str2, String str3, NativeLibraryLoader nativeLibraryLoader, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, RTCLog rTCLog) {
            this.bonusFieldTrials = str;
            this.rttMultCapMs = num;
            this.isREDEnabledP2P = z;
            this.isREDEnabledServer = z2;
            this.udpMarker = str2;
            this.tcpMarker = str3;
            this.libraryLoader = nativeLibraryLoader;
            this.isEarlyAudioPlayoutEnabled = z3;
            this.isEarlyAudioRecordingEnabled = z4;
            this.isOpusDREDEnabledP2p = z5;
            this.isOpusDREDEnabledServer = z6;
            this.isAudioPipelineOffOnMuteEnabled = z7;
            this.isSharedSocketDisabledForICE = z8;
            this.logger = rTCLog;
        }

        public final String getBonusFieldTrials() {
            return this.bonusFieldTrials;
        }

        public final Integer getRttMultCapMs() {
            return this.rttMultCapMs;
        }

        public final boolean isREDEnabledP2P() {
            return this.isREDEnabledP2P;
        }

        public final boolean isREDEnabledServer() {
            return this.isREDEnabledServer;
        }

        public final String getUdpMarker() {
            return this.udpMarker;
        }

        public final String getTcpMarker() {
            return this.tcpMarker;
        }

        public final NativeLibraryLoader getLibraryLoader() {
            return this.libraryLoader;
        }

        public final boolean isEarlyAudioPlayoutEnabled() {
            return this.isEarlyAudioPlayoutEnabled;
        }

        public final boolean isEarlyAudioRecordingEnabled() {
            return this.isEarlyAudioRecordingEnabled;
        }

        public final boolean isOpusDREDEnabledP2p() {
            return this.isOpusDREDEnabledP2p;
        }

        public final boolean isOpusDREDEnabledServer() {
            return this.isOpusDREDEnabledServer;
        }

        public final boolean isAudioPipelineOffOnMuteEnabled() {
            return this.isAudioPipelineOffOnMuteEnabled;
        }

        public final boolean isSharedSocketDisabledForICE() {
            return this.isSharedSocketDisabledForICE;
        }

        public final RTCLog getLogger() {
            return this.logger;
        }

        /* JADX INFO: compiled from: ConversationFactoryInitParams.kt */
        public static final class Builder {
            private String bonusFieldTrials;
            private boolean isSharedSocketDisabledForICE;
            private NativeLibraryLoader libraryLoader;
            private RTCLog logger;
            private Integer rttMultCapMs;
            private String tcpMarker;
            private String udpMarker;
            private boolean isREDEnabledP2P = true;
            private boolean isREDEnabledServer = true;
            private boolean isEarlyAudioPlayoutEnabled = true;
            private boolean isEarlyAudioRecordingEnabled = true;
            private boolean isOpusDREDEnabledP2p = true;
            private boolean isOpusDREDEnabledServer = true;
            private boolean isAudioPipelineOffOnMuteEnabled = true;

            public final Builder setLogger(RTCLog log) {
                Intrinsics.checkNotNullParameter(log, "log");
                this.logger = log;
                return this;
            }

            public final PeerConnection build() {
                return new PeerConnection(this.bonusFieldTrials, this.rttMultCapMs, this.isREDEnabledP2P, this.isREDEnabledServer, this.udpMarker, this.tcpMarker, this.libraryLoader, this.isEarlyAudioPlayoutEnabled, this.isEarlyAudioRecordingEnabled, this.isOpusDREDEnabledP2p, this.isOpusDREDEnabledServer, this.isAudioPipelineOffOnMuteEnabled, this.isSharedSocketDisabledForICE, this.logger);
            }
        }
    }
}

package ru.ok.android.externcalls.sdk.dev.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.dev.DebugManager;
import ru.ok.android.externcalls.sdk.log.ExtLogger;
import ru.ok.android.externcalls.sdk.signaling.SignalingProvider;
import ru.ok.android.webrtc.Call;
import ru.ok.android.webrtc.ConversationIdProvider;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: DebugManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DebugManagerImpl implements DebugManager {
    private static final Companion Companion = new Companion(null);
    private final ConversationIdProvider cidProvider;
    private final RTCLog log;
    private final MediaDumpManagerImpl mediaDumpManager;
    private final ExtLogger stat;
    private final Call underlyingCall;

    public DebugManagerImpl(Call underlyingCall, ExtLogger stat, ConversationIdProvider cidProvider, RTCLog log, SignalingProvider signalingProvider) {
        Intrinsics.checkNotNullParameter(underlyingCall, "underlyingCall");
        Intrinsics.checkNotNullParameter(stat, "stat");
        Intrinsics.checkNotNullParameter(cidProvider, "cidProvider");
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(signalingProvider, "signalingProvider");
        this.underlyingCall = underlyingCall;
        this.stat = stat;
        this.cidProvider = cidProvider;
        this.log = log;
        this.mediaDumpManager = new MediaDumpManagerImpl(getUnderlyingCall(), signalingProvider);
    }

    public Call getUnderlyingCall() {
        return this.underlyingCall;
    }

    /* JADX INFO: compiled from: DebugManagerImpl.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

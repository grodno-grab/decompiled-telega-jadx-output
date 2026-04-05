package ru.ok.android.webrtc.signaling.api;

import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.RTCLogConfiguration;
import ru.ok.android.webrtc.signaling.api.Signaling;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SignalingBuilder {
    public long a;
    public Runnable b;
    public SignalingStat c;
    public ExecutorService d;
    public RTCLog e;
    public RTCLogConfiguration f;
    public long g;
    public boolean h;
    public EndpointParameters i;
    public boolean j;
    public TimeProvider k;
    public boolean l;
    public boolean m;

    public abstract Signaling.Transport build();

    public final EndpointParameters getEndpointParameters() {
        return this.i;
    }

    public final ExecutorService getExecutor() {
        return this.d;
    }

    public final RTCLog getLog() {
        return this.e;
    }

    public final RTCLogConfiguration getLogConfiguration() {
        return this.f;
    }

    public final Runnable getReconnectTimeoutAction() {
        return this.b;
    }

    public final long getServerPingTimeoutMs() {
        return this.g;
    }

    public final SignalingStat getSignalingStat() {
        return this.c;
    }

    public final TimeProvider getTimeProvider() {
        return this.k;
    }

    public final long getTimeoutMS() {
        return this.a;
    }

    public final boolean isFastRecoverEnabled() {
        return this.h;
    }

    public final boolean isReplaceParametersInEndpointEnabled() {
        return this.j;
    }

    public final boolean isSignalingLogThrottlingEnabled() {
        return this.l;
    }

    public final boolean isSummaryStatsEnabled() {
        return this.m;
    }

    public final SignalingBuilder setIsReplaceParametersInEndpointEnabled(boolean z) {
        this.j = z;
        return this;
    }

    public final SignalingBuilder setIsSignalingLogThrottlingEnabled(boolean z) {
        this.l = z;
        return this;
    }

    public final SignalingBuilder setIsSummaryStatsEnabled(boolean z) {
        this.m = z;
        return this;
    }

    public final SignalingBuilder setEndpointParameters(EndpointParameters endpointParameters) {
        this.i = endpointParameters;
        return this;
    }

    public final SignalingBuilder setExecutor(ExecutorService executorService) {
        this.d = executorService;
        return this;
    }

    public final SignalingBuilder setFastRecoverEnabled(boolean z) {
        this.h = z;
        return this;
    }

    public final SignalingBuilder setLog(RTCLog rTCLog) {
        this.e = rTCLog;
        return this;
    }

    public final SignalingBuilder setLogConfiguration(RTCLogConfiguration rTCLogConfiguration) {
        this.f = rTCLogConfiguration;
        return this;
    }

    public final SignalingBuilder setReconnectTimeoutAction(Runnable runnable) {
        this.b = runnable;
        return this;
    }

    public final SignalingBuilder setServerPingTimeoutMs(long j) {
        this.g = j;
        return this;
    }

    public final SignalingBuilder setSignalingStat(SignalingStat signalingStat) {
        this.c = signalingStat;
        return this;
    }

    public final SignalingBuilder setTimeProvider(TimeProvider timeProvider) {
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.k = timeProvider;
        return this;
    }

    public final SignalingBuilder setTimeoutMS(long j) {
        this.a = j;
        return this;
    }
}

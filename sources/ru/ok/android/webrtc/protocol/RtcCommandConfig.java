package ru.ok.android.webrtc.protocol;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class RtcCommandConfig {
    public final RtcCommand command;
    public final RtcCommandOnErrorListener errorListener;
    public final long maxRetryCount;
    public final long maxRetryTimeoutMs;
    public final long minRetryTimeoutMs;
    public final float retryBackoffFactor;
    public final float retryBackoffJitter;
    public final RtcCommandOnSuccessListener successListener;

    public static class Builder {
        public final RtcCommand a;
        public RtcCommandOnSuccessListener c = null;
        public RtcCommandOnErrorListener d = null;
        public long e = 0;
        public long f = TimeUnit.MILLISECONDS.toMillis(200);
        public long g = TimeUnit.SECONDS.toMillis(4);
        public float h = 2.0f;
        public float i = 0.1f;

        public Builder(RtcCommand rtcCommand) {
            if (rtcCommand == null) {
                throw new IllegalArgumentException("Illegal 'command' value: null");
            }
            this.a = rtcCommand;
        }

        public RtcCommandConfig build() {
            return new RtcCommandConfig(this);
        }

        public Builder setErrorListener(RtcCommandOnErrorListener rtcCommandOnErrorListener) {
            this.d = rtcCommandOnErrorListener;
            return this;
        }

        public Builder setSuccessListener(RtcCommandOnSuccessListener rtcCommandOnSuccessListener) {
            this.c = rtcCommandOnSuccessListener;
            return this;
        }
    }

    public RtcCommandConfig(Builder builder) {
        RtcCommand rtcCommand = builder.a;
        if (rtcCommand == null) {
            throw new IllegalArgumentException("Illegal 'command' value: null");
        }
        long j = builder.e;
        if (j < 0) {
            throw new IllegalArgumentException("Illegal 'maxRetryCount' value: " + builder.e);
        }
        long j2 = builder.f;
        if (j2 < 0) {
            throw new IllegalArgumentException("Illegal 'minRetryTimeoutMs' value: " + builder.f);
        }
        long j3 = builder.g;
        if (j3 < 0) {
            throw new IllegalArgumentException("Illegal 'maxRetryTimeoutMs' value: " + builder.g);
        }
        float f = builder.h;
        if (f < 0.0f) {
            throw new IllegalArgumentException("Illegal 'retryBackoffFactor' value: " + builder.h);
        }
        float f2 = builder.i;
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Illegal 'retryBackoffJitter' value: " + builder.i);
        }
        this.command = rtcCommand;
        this.successListener = builder.c;
        this.errorListener = builder.d;
        this.maxRetryCount = j;
        this.minRetryTimeoutMs = j2;
        this.maxRetryTimeoutMs = j3;
        this.retryBackoffFactor = f;
        this.retryBackoffJitter = f2;
    }

    public String toString() {
        return "RtcCommandConfig{command=" + this.command + ", sentListener=" + ((Object) null) + ", successListener=" + this.successListener + ", errorListener=" + this.errorListener + ", maxRetryCount=" + this.maxRetryCount + ", minRetryTimeoutMs=" + this.minRetryTimeoutMs + ", maxRetryTimeoutMs=" + this.maxRetryTimeoutMs + ", retryBackoffFactor=" + this.retryBackoffFactor + ", retryBackoffJitter=" + this.retryBackoffJitter + '}';
    }
}

package ru.ok.android.webrtc.protocol.impl.utils;

import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public class RetryBackoffCalculator {
    public final Random a = new Random(System.currentTimeMillis());
    public long b = 0;
    public long c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public long f = 0;

    public long calculate() {
        float fMax = Math.max(this.b, Math.min((long) (this.f * this.d), this.c));
        return (long) (fMax + ((float) (this.a.nextGaussian() * ((double) fMax) * ((double) this.e))));
    }

    public void setLatestRetryTimeout(long j) {
        if (j >= 0) {
            this.f = j;
        } else {
            throw new IllegalArgumentException("Illegal 'latestRetryTimeout' value: " + j);
        }
    }

    public void setMaxRetryTimeoutMs(long j) {
        if (j >= 0) {
            this.c = j;
        } else {
            throw new IllegalArgumentException("Illegal 'maxRetryTimeoutMs' value: " + j);
        }
    }

    public void setMinRetryTimeoutMs(long j) {
        if (j >= 0) {
            this.b = j;
        } else {
            throw new IllegalArgumentException("Illegal 'minRetryTimeoutMs' value: " + j);
        }
    }

    public void setRetryBackoffFactor(float f) {
        if (f >= 0.0f) {
            this.d = f;
        } else {
            throw new IllegalArgumentException("Illegal 'retryBackoffFactor' value: " + f);
        }
    }

    public void setRetryBackoffJitter(float f) {
        if (f >= 0.0f) {
            this.e = f;
        } else {
            throw new IllegalArgumentException("Illegal 'retryBackoffJitter' value: " + f);
        }
    }
}

package ru.ok.android.webrtc.hangup;

import ru.ok.android.webrtc.HangupReason;

/* JADX INFO: loaded from: classes5.dex */
public class HangupParameters {
    public final HangupReason a;
    public final boolean b;

    public static class Builder {
        public HangupReason a;
        public boolean b;

        public HangupParameters build() {
            return new HangupParameters(this.a, this.b);
        }

        public Builder setReason(HangupReason hangupReason) {
            this.a = hangupReason;
            return this;
        }
    }

    public HangupParameters(HangupReason hangupReason, boolean z) {
        this.a = hangupReason;
        this.b = z;
    }

    public HangupReason getReason() {
        return this.a;
    }

    public boolean isEndCallForAllThroughExternalApiCalled() {
        return this.b;
    }
}

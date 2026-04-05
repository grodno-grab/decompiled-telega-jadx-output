package org.webrtc;

/* JADX INFO: loaded from: classes5.dex */
public final class Environment implements AutoCloseable {
    private final long webrtcEnv;

    private static native long nativeCreate(String str);

    private static native void nativeFree(long j);

    public static class Builder {
        private String fieldTrials;

        public Builder setFieldTrials(String str) {
            this.fieldTrials = str;
            return this;
        }

        public Environment build() {
            return new Environment(this.fieldTrials);
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public long ref() {
        return this.webrtcEnv;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        nativeFree(this.webrtcEnv);
    }

    private Environment(String str) {
        this.webrtcEnv = nativeCreate(str);
    }
}

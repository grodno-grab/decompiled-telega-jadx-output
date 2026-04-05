package org.webrtc;

/* JADX INFO: loaded from: classes5.dex */
public class RtcError {
    private final RtcException error;

    private RtcError(RtcException rtcException) {
        this.error = rtcException;
    }

    @CalledByNative
    public static RtcError success() {
        return new RtcError(null);
    }

    @CalledByNative
    public static RtcError error(String str) {
        return new RtcError(new RtcException(str));
    }

    public boolean isSuccess() {
        return this.error == null;
    }

    public boolean isError() {
        return this.error != null;
    }

    public RtcException error() {
        return this.error;
    }

    public void throwError() {
        RtcException rtcException = this.error;
        if (rtcException != null) {
            throw rtcException;
        }
    }
}

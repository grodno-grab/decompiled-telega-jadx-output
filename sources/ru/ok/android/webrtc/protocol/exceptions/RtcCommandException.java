package ru.ok.android.webrtc.protocol.exceptions;

import ru.ok.android.webrtc.protocol.RtcException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RtcCommandException extends RtcException {
    public final Long a;
    public final boolean b;

    public RtcCommandException(Long l, boolean z) {
        this(l, z, null);
    }

    public Long getCommandId() {
        return this.a;
    }

    public boolean isRecoverable() {
        return this.b;
    }

    public RtcCommandException(Long l, boolean z, Throwable th) {
        super(th);
        this.a = l;
        this.b = z;
    }
}

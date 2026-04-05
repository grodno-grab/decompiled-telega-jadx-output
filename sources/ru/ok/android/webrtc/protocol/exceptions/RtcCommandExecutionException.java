package ru.ok.android.webrtc.protocol.exceptions;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class RtcCommandExecutionException extends RtcCommandException {
    public final String c;
    public final Map d;

    public RtcCommandExecutionException(Long l, boolean z, String str, Map map) {
        super(l, z);
        this.c = str;
        this.d = map;
    }
}

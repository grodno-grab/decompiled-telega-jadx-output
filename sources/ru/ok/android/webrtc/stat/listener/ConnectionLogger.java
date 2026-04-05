package ru.ok.android.webrtc.stat.listener;

import kotlin.jvm.internal.Intrinsics;
import okcalls.h1;
import org.webrtc.CandidatePairChangeEvent;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: loaded from: classes5.dex */
public final class ConnectionLogger {
    public final RTCLog a;
    public h1 b;

    public ConnectionLogger(RTCLog logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = logger;
    }

    public final void onSelectedCandidatePairChanged(CandidatePairChangeEvent candidatePairChangeEvent) {
        if (candidatePairChangeEvent == null) {
            return;
        }
        h1 h1Var = new h1(candidatePairChangeEvent.local, candidatePairChangeEvent.remote);
        this.a.log("ConnectionLogger", "Active connection: " + this.b + "-> " + h1Var + ", reason=" + candidatePairChangeEvent.reason);
        this.b = h1Var;
    }
}

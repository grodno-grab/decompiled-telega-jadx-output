package okcalls;

import kotlin.jvm.internal.Intrinsics;
import org.webrtc.RTCStats;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class w2 {
    public static Object a(RTCStats rTCStats, String str, String str2) {
        Intrinsics.checkNotNullParameter(rTCStats, str);
        return rTCStats.getMembers().get(str2);
    }
}

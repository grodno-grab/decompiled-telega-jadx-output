package ru.ok.android.webrtc;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RTCStatistics {
    public static String COLLECTOR_VIDEO = "ok.mobile.apps.video";
    public static String COLLECTOR_WEBRTC = "webrtc.aggregation";
    public String conversationId = "";

    protected abstract void log(String str, long j, String str2, String str3);

    public abstract void log(String str, String str2, Map map);

    protected abstract long time();

    public final void log(StatKeys statKeys, String str, String str2) {
        log(statKeys.value, time(), str, str2);
    }
}

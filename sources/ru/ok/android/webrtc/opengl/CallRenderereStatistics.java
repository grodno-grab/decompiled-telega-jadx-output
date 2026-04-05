package ru.ok.android.webrtc.opengl;

import java.util.concurrent.TimeUnit;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: loaded from: classes5.dex */
public interface CallRenderereStatistics {
    public static final Companion Companion = Companion.a;

    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        public final String getAverageTimeAsString(long j, int i) {
            if (i <= 0) {
                return "-";
            }
            return TimeUnit.NANOSECONDS.toMicros(j / ((long) i)) + " us";
        }
    }

    void log(RTCLog rTCLog);
}

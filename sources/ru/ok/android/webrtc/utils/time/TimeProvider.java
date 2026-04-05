package ru.ok.android.webrtc.utils.time;

/* JADX INFO: loaded from: classes5.dex */
public interface TimeProvider {
    long getMsSinceBoot();

    Long getServerTimeMs();

    long localTimeMs();

    Long mapToLocalTimeMs(long j);

    long utcTimeMs();
}

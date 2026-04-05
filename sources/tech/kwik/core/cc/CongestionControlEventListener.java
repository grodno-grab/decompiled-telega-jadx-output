package tech.kwik.core.cc;

/* JADX INFO: loaded from: classes5.dex */
public interface CongestionControlEventListener {
    void bytesInFlightDecreased(long j);

    void bytesInFlightIncreased(long j);
}

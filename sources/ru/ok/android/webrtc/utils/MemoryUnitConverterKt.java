package ru.ok.android.webrtc.utils;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MemoryUnitConverterKt {
    public static final long byteToKb(long j) {
        return j / 1024;
    }

    public static final long kbToMb(long j) {
        return j / 1024;
    }

    public static final Long kbToMb(Long l) {
        if (l != null) {
            return Long.valueOf(kbToMb(l.longValue()));
        }
        return null;
    }
}

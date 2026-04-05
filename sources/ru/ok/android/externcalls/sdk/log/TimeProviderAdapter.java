package ru.ok.android.externcalls.sdk.log;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.log.ExtLogger;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: compiled from: TimeProviderAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TimeProviderAdapter implements TimeProvider {
    private final ExtLogger.TimeProvider loggerTimeProvider;

    @Override // ru.ok.android.webrtc.utils.time.TimeProvider
    public long getMsSinceBoot() {
        return 0L;
    }

    @Override // ru.ok.android.webrtc.utils.time.TimeProvider
    public Long getServerTimeMs() {
        return null;
    }

    @Override // ru.ok.android.webrtc.utils.time.TimeProvider
    public long localTimeMs() {
        return 0L;
    }

    @Override // ru.ok.android.webrtc.utils.time.TimeProvider
    public Long mapToLocalTimeMs(long j) {
        return null;
    }

    public TimeProviderAdapter(ExtLogger.TimeProvider loggerTimeProvider) {
        Intrinsics.checkNotNullParameter(loggerTimeProvider, "loggerTimeProvider");
        this.loggerTimeProvider = loggerTimeProvider;
    }

    @Override // ru.ok.android.webrtc.utils.time.TimeProvider
    public long utcTimeMs() {
        return this.loggerTimeProvider.getCurrentTimeMillis();
    }
}

package ru.ok.android.externcalls.sdk.log.stat;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.log.ItemToLogConverter;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: compiled from: ProductStatisticsManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ProductStatisticsManagerImpl extends BaseStatisticsManagerImpl {
    private final TimeProvider timeProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductStatisticsManagerImpl(TimeProvider timeProvider, ItemToLogConverter logConverter) {
        super(logConverter);
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(logConverter, "logConverter");
        this.timeProvider = timeProvider;
    }
}

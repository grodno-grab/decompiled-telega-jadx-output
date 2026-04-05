package ru.ok.android.externcalls.sdk.log.stat;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.log.ItemToLogConverter;

/* JADX INFO: compiled from: BaseStatisticsManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseStatisticsManagerImpl implements StatisticsManager {
    private final ItemToLogConverter itemToLogConverter;

    public BaseStatisticsManagerImpl(ItemToLogConverter itemToLogConverter) {
        Intrinsics.checkNotNullParameter(itemToLogConverter, "itemToLogConverter");
        this.itemToLogConverter = itemToLogConverter;
    }
}

package ru.ok.android.externcalls.sdk.rate;

import java.util.List;

/* JADX INFO: compiled from: RateManager.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface RateManager {
    List getRateHints();

    default boolean getShouldRateConversation() {
        return !getRateHints().isEmpty();
    }
}

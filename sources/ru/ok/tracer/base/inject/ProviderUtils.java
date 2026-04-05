package ru.ok.tracer.base.inject;

import javax.inject.Provider;

/* JADX INFO: compiled from: ProviderUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ProviderUtils {
    public static final Provider providerOf(Object obj) {
        return new SimpleProvider(obj);
    }
}

package com.google.firebase.sessions.settings;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SettingsCache.kt */
/* JADX INFO: loaded from: classes4.dex */
public interface SettingsCache {
    boolean hasCacheExpired();

    Integer sessionRestartTimeout();

    Double sessionSamplingRate();

    Boolean sessionsEnabled();

    Object updateConfigs(SessionConfigs sessionConfigs, Continuation continuation);
}

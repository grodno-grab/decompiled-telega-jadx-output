package com.google.firebase.sessions.settings;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.time.Duration;

/* JADX INFO: compiled from: SettingsProvider.kt */
/* JADX INFO: loaded from: classes4.dex */
public interface SettingsProvider {
    Double getSamplingRate();

    Boolean getSessionEnabled();

    /* JADX INFO: renamed from: getSessionRestartTimeout-FghU774 */
    Duration mo783getSessionRestartTimeoutFghU774();

    Object updateSettings(Continuation continuation);

    /* JADX INFO: compiled from: SettingsProvider.kt */
    public static final class DefaultImpls {
        public static Object updateSettings(SettingsProvider settingsProvider, Continuation continuation) {
            return Unit.INSTANCE;
        }
    }
}

package ru.dahl.messenger.settings;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.telegram.messenger.UserConfig;
import ru.dahl.messenger.utils.DahlUtils;

/* JADX INFO: compiled from: DahlProxySettings.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DahlProxySettings {
    public static final DahlProxySettings INSTANCE = new DahlProxySettings();

    public static /* synthetic */ void getEnableProxyButtonByDefault$annotations() {
    }

    public static /* synthetic */ void isRedirectCallsEnabled$annotations() {
    }

    public static /* synthetic */ void isStableCallsEnabled$annotations() {
    }

    private DahlProxySettings() {
    }

    public static final boolean getEnableProxyButtonByDefault() {
        return DahlSettings.INSTANCE.getBoolean("enable_proxy_button_by_default", true);
    }

    public static final void setEnableProxyButtonByDefault(boolean z) {
        DahlSettings.INSTANCE.putBoolean("enable_proxy_button_by_default", z);
    }

    public static final boolean isStableCallsEnabled() {
        return SettingsRepository.Companion.currentInstance().getBoolean("dahl_calls_turn_enabled", true);
    }

    public static final void setStableCallsEnabled(boolean z) {
        SettingsRepository.Companion.currentInstance().putBoolean("dahl_calls_turn_enabled", z);
    }

    public static final boolean isRedirectCallsEnabled() {
        return SettingsRepository.Companion.currentInstance().getBoolean("telega_calls_redirect_enabled", true);
    }

    public static final void setRedirectCallsEnabled(boolean z) {
        SettingsRepository.Companion.currentInstance().putBoolean("telega_calls_redirect_enabled", z);
        if (z) {
            DahlUtils.checkOtherSessions(UserConfig.selectedAccount, true);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: DahlProxySettings.kt */
    public static final class StableCallsStatus {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ StableCallsStatus[] $VALUES;
        public static final StableCallsStatus FullyEnabled = new StableCallsStatus("FullyEnabled", 0);
        public static final StableCallsStatus PartiallyEnabled = new StableCallsStatus("PartiallyEnabled", 1);
        public static final StableCallsStatus Disabled = new StableCallsStatus("Disabled", 2);

        private static final /* synthetic */ StableCallsStatus[] $values() {
            return new StableCallsStatus[]{FullyEnabled, PartiallyEnabled, Disabled};
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        private StableCallsStatus(String str, int i) {
        }

        static {
            StableCallsStatus[] stableCallsStatusArr$values = $values();
            $VALUES = stableCallsStatusArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(stableCallsStatusArr$values);
        }

        public static StableCallsStatus valueOf(String str) {
            return (StableCallsStatus) Enum.valueOf(StableCallsStatus.class, str);
        }

        public static StableCallsStatus[] values() {
            return (StableCallsStatus[]) $VALUES.clone();
        }
    }
}

package ru.dahl.messenger.remoteconfig;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.DahlInitializer;

/* JADX INFO: compiled from: FeatureManager.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class FeatureManager {
    public static final Companion Companion = new Companion(null);
    private static final ConcurrentHashMap<Long, FeatureManager> instances = new ConcurrentHashMap<>();
    private final RemoteConfig remoteConfig = new FirebaseRemoteConfigImpl(null, 1, 0 == true ? 1 : 0);
    private final long userId;

    public static final FeatureManager currentInstance() {
        return Companion.currentInstance();
    }

    public static final FeatureManager getInstance(long j) {
        return Companion.getInstance(j);
    }

    public final boolean isTelegramCallFallbackEnabled() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FeatureManager(long j) {
        this.userId = j;
    }

    /* JADX INFO: compiled from: FeatureManager.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FeatureManager currentInstance() {
            return getInstance(DahlInitializer.INSTANCE.getBridge().getCurrentUserId());
        }

        public final FeatureManager getInstance(long j) {
            Object objPutIfAbsent;
            ConcurrentHashMap concurrentHashMap = FeatureManager.instances;
            Long lValueOf = Long.valueOf(j);
            Object featureManager = concurrentHashMap.get(lValueOf);
            if (featureManager == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (featureManager = new FeatureManager(j)))) != null) {
                featureManager = objPutIfAbsent;
            }
            Intrinsics.checkNotNullExpressionValue(featureManager, "getOrPut(...)");
            return (FeatureManager) featureManager;
        }
    }

    public final void initialize() {
        this.remoteConfig.fetchAndActivate(3600L);
    }

    public final boolean isInviteSheetInChatEnabled() {
        return this.remoteConfig.getBoolean("chat_invite_friend_modal", false) && this.remoteConfig.getBoolean("invite_friend", true);
    }

    public final boolean isInviteStickyBannerInChatEnabled() {
        return this.remoteConfig.getBoolean("chat_invite_sticky_banner", false) && this.remoteConfig.getBoolean("invite_friend", true);
    }

    public final boolean isInviteInProfileEnabled() {
        return this.remoteConfig.getBoolean("profile_invite_friend_item", true) && this.remoteConfig.getBoolean("invite_friend", true);
    }

    public final boolean isInviteButtonInDialogsEnabled() {
        return this.remoteConfig.getBoolean("dialogs_invite_friend_button", true) && this.remoteConfig.getBoolean("invite_friend", true);
    }

    public final boolean isInviteInSettingsEnabled() {
        return this.remoteConfig.getBoolean("settings_invite_friend_item", true) && this.remoteConfig.getBoolean("invite_friend", true);
    }

    public final boolean isInviteInContactsEnabled() {
        return this.remoteConfig.getBoolean("contact_list_invite_friend", true) && this.remoteConfig.getBoolean("invite_friend", true);
    }

    public final boolean isInviteInSideMenuEnabled() {
        return this.remoteConfig.getBoolean("sidemenu_invite_friend", true) && this.remoteConfig.getBoolean("invite_friend", true);
    }

    public final boolean isSCEnabled() {
        return this.remoteConfig.getBoolean("enable_sc", true);
    }

    public final boolean isTelegaCallsEnabled() {
        return this.remoteConfig.getBoolean("telega_calls", true);
    }

    public final boolean isTelegaP2PCallsEnabled() {
        return isTelegaCallsEnabled() && this.remoteConfig.getBoolean("telega_p2p_calls", true);
    }

    public final boolean isP2PCallsVideoEnabled() {
        if (isTelegaCallsEnabled()) {
            return this.remoteConfig.getBoolean("p2p_video_calls", true);
        }
        return true;
    }

    public final boolean isGroupCallsVideoEnabled() {
        if (isTelegaCallsEnabled()) {
            return this.remoteConfig.getBoolean("group_video_calls", true);
        }
        return true;
    }

    public final boolean isTelegaGroupCallAttachEnabled() {
        return isTelegaCallsEnabled() && this.remoteConfig.getBoolean("telega_group_calls_attach", true);
    }

    public final boolean isTelegaGroupCallChatEnabled() {
        return isTelegaCallsEnabled() && this.remoteConfig.getBoolean("telega_group_calls_chat", true);
    }

    public final boolean isTelegaGroupCallsEnabled() {
        return isTelegaGroupCallAttachEnabled() || isTelegaGroupCallChatEnabled();
    }

    public final boolean isWallEnabled() {
        return this.remoteConfig.getBoolean("telega_wall", true);
    }

    public final boolean isParentalControlEnabled() {
        return this.remoteConfig.getBoolean("parental_control_core", true);
    }

    public final boolean isParentalControlMenuItemEnabled() {
        return this.remoteConfig.getBoolean("parental_control_menu_item", true);
    }

    private final boolean connectionSettingsEnabled() {
        return !isTelegaMode() && this.remoteConfig.getBoolean("connection_settings", true);
    }

    public final boolean isNoVPNModeEnabled() {
        return connectionSettingsEnabled() && this.remoteConfig.getBoolean("connection_no_vpn_mode", true);
    }

    public final boolean isStableCallsEnabled() {
        return connectionSettingsEnabled() && this.remoteConfig.getBoolean("connection_stable_calls", true);
    }

    public final boolean isConnectionSettingsEnabled() {
        return isNoVPNModeEnabled() || isStableCallsEnabled();
    }

    private final boolean isTelegaMode() {
        return DahlInitializer.INSTANCE.getBridge().isTelegaMode(this.userId);
    }

    public final boolean isAdsControlEnabled() {
        return this.remoteConfig.getBoolean("ads_control", true);
    }

    public final boolean isAutoSubscriptionEnabled() {
        return this.remoteConfig.getBoolean("autosubscribe_channel", true);
    }

    public final boolean isWaitlistEnabled() {
        return this.remoteConfig.getBoolean("waitlist_enabled", false);
    }
}

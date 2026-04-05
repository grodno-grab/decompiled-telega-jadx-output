package ru.dahl.messenger.settings;

import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import ru.dahl.messenger.remoteconfig.FeatureManager;

/* JADX INFO: compiled from: DahlPremiumSettings.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DahlPremiumSettings {
    public static final DahlPremiumSettings INSTANCE = new DahlPremiumSettings();

    public static /* synthetic */ void getHideAddStory$annotations() {
    }

    public static /* synthetic */ void getHideViewedStories$annotations() {
    }

    public static /* synthetic */ void getShowAds$annotations() {
    }

    public static /* synthetic */ void isAnimatedAvatars$annotations() {
    }

    public static /* synthetic */ void isAnimatedReactions$annotations() {
    }

    public static /* synthetic */ void isAnimatedStickers$annotations() {
    }

    public static /* synthetic */ void isEmojiStatus$annotations() {
    }

    public static /* synthetic */ void isHidePremium$annotations() {
    }

    public static /* synthetic */ void isHideStories$annotations() {
    }

    public static /* synthetic */ void isHideStoriesInArchive$annotations() {
    }

    private DahlPremiumSettings() {
    }

    private final SettingsRepository getSettingsRepository() {
        return SettingsRepository.Companion.currentInstance();
    }

    public static final boolean isHidePremium() {
        return INSTANCE.getSettingsRepository().getBoolean("premium_hide_block", false);
    }

    public static final void setHidePremium(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "premium_hide_block", Boolean.valueOf(z), false, 4, null);
    }

    public static final boolean isEmojiStatus() {
        return INSTANCE.getSettingsRepository().getBoolean("premium_show_emoji_status", true);
    }

    public static final void setEmojiStatus(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "premium_show_emoji_status", Boolean.valueOf(z), false, 4, null);
        LaunchActivity.getSafeLastFragment().getParentLayout().rebuildFragments(0);
    }

    public static final boolean isAnimatedAvatars() {
        return INSTANCE.getSettingsRepository().getBoolean("premium_show_animated_avatars", true);
    }

    public static final void setAnimatedAvatars(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "premium_show_animated_avatars", Boolean.valueOf(z), false, 4, null);
        LaunchActivity.getSafeLastFragment().getParentLayout().rebuildFragments(0);
    }

    public static final boolean isAnimatedReactions() {
        return INSTANCE.getSettingsRepository().getBoolean("premium_show_animated_reactions", true);
    }

    public static final void setAnimatedReactions(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "premium_show_animated_reactions", Boolean.valueOf(z), false, 4, null);
    }

    public static final boolean isAnimatedStickers() {
        return INSTANCE.getSettingsRepository().getBoolean("premium_show_animated_stickers", true);
    }

    public static final void setAnimatedStickers(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "premium_show_animated_stickers", Boolean.valueOf(z), false, 4, null);
    }

    public static final boolean isHideStories() {
        return INSTANCE.getSettingsRepository().getBoolean("hide_stories", false);
    }

    public static final void setHideStories(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "hide_stories", Boolean.valueOf(z), false, 4, null);
        AccountInstance.getInstance(UserConfig.selectedAccount).getNotificationCenter().lambda$postNotificationNameOnUIThread$1(NotificationCenter.storiesEnabledUpdate, new Object[0]);
    }

    public static final boolean isHideStoriesInArchive() {
        return INSTANCE.getSettingsRepository().getBoolean("hide_stories_in_archive", false);
    }

    public static final void setHideStoriesInArchive(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "hide_stories_in_archive", Boolean.valueOf(z), false, 4, null);
        LaunchActivity.getSafeLastFragment().getParentLayout().rebuildFragments(0);
    }

    public static final boolean getHideAddStory() {
        return INSTANCE.getSettingsRepository().getBoolean("hide_add_story", false);
    }

    public static final void setHideAddStory(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "hide_add_story", Boolean.valueOf(z), false, 4, null);
        LaunchActivity.getSafeLastFragment().getParentLayout().rebuildFragments(0);
    }

    public static final boolean getHideViewedStories() {
        return INSTANCE.getSettingsRepository().getBoolean("hide_viewed_stories", false);
    }

    public static final void setHideViewedStories(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "hide_viewed_stories", Boolean.valueOf(z), false, 4, null);
        AccountInstance.getInstance(UserConfig.selectedAccount).getMessagesController().storiesController.scheduleSort();
        LaunchActivity.getSafeLastFragment().getParentLayout().rebuildFragments(0);
    }

    public final boolean getCustomChannelsWallpapers() {
        return getSettingsRepository().getBoolean("custom_channels_wallpapers", true);
    }

    public final void setCustomChannelsWallpapers(boolean z) {
        SettingsRepository.applySettingChange$default(getSettingsRepository(), "custom_channels_wallpapers", Boolean.valueOf(z), false, 4, null);
    }

    public static final boolean getShowAds() {
        UserConfig userConfig = UserConfig.getInstance(UserConfig.selectedAccount);
        TLRPC.UserFull userFull = userConfig.isPremium() ? MessagesController.getInstance(UserConfig.selectedAccount).getUserFull(userConfig.getClientUserId()) : null;
        if ((userFull == null || true != userFull.sponsored_enabled) && FeatureManager.Companion.currentInstance().isAdsControlEnabled()) {
            return INSTANCE.getSettingsRepository().getBoolean("show_ads", false);
        }
        return true;
    }

    public static final void setShowAds(boolean z) {
        INSTANCE.getSettingsRepository().applySettingChange("show_ads", Boolean.valueOf(z), false);
    }
}

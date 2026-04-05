package ru.dahl.messenger.settings;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.ui.LaunchActivity;
import ru.dahl.messenger.settings.model.CameraType;
import ru.dahl.messenger.settings.model.QuickAction;

/* JADX INFO: compiled from: DahlChatsSettings.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DahlChatsSettings {
    public static final DahlChatsSettings INSTANCE = new DahlChatsSettings();

    public static /* synthetic */ void getFullscreenInputEnabled$annotations() {
    }

    public static /* synthetic */ void getQuickAction$annotations() {
    }

    public static /* synthetic */ void getShortActionsEnabled$annotations() {
    }

    public static /* synthetic */ void getVideoMessageCamera$annotations() {
    }

    public static /* synthetic */ void isConfirmAudioMessage$annotations() {
    }

    public static /* synthetic */ void isConfirmCall$annotations() {
    }

    public static /* synthetic */ void isKeyboardHidingEnabled$annotations() {
    }

    public static /* synthetic */ void isRecentChatsEnabled$annotations() {
    }

    private DahlChatsSettings() {
    }

    private final SettingsRepository getSettingsRepository() {
        return SettingsRepository.Companion.currentInstance();
    }

    public static final boolean isConfirmCall() {
        return INSTANCE.getSettingsRepository().getBoolean("confirm_call", false);
    }

    public static final void setConfirmCall(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "confirm_call", Boolean.valueOf(z), false, 4, null);
    }

    public static final boolean isConfirmAudioMessage() {
        return INSTANCE.getSettingsRepository().getBoolean("confirm_audio_message", false);
    }

    public static final void setConfirmAudioMessage(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "confirm_audio_message", Boolean.valueOf(z), false, 4, null);
    }

    public static final CameraType getVideoMessageCamera() {
        SettingsRepository settingsRepository = INSTANCE.getSettingsRepository();
        CameraType cameraType = CameraType.FRONT;
        CameraType cameraType2 = (CameraType) CollectionsKt.getOrNull(CameraType.getEntries(), settingsRepository.getInt("video_message_camera", cameraType.ordinal()));
        return cameraType2 == null ? cameraType : cameraType2;
    }

    public static final void setVideoMessageCamera(CameraType value) {
        Intrinsics.checkNotNullParameter(value, "value");
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "video_message_camera", Integer.valueOf(value.ordinal()), false, 4, null);
    }

    public static final boolean isRecentChatsEnabled() {
        return INSTANCE.getSettingsRepository().getInt(DahlSettingsKeys.RECENT_CHATS_ENABLED, 0) > 0;
    }

    public static final void setRecentChatsEnabled(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), DahlSettingsKeys.RECENT_CHATS_ENABLED, Integer.valueOf(z ? 1 : 0), false, 4, null);
        LaunchActivity.getSafeLastFragment().getParentLayout().rebuildFragments(0);
    }

    public static final boolean isKeyboardHidingEnabled() {
        return INSTANCE.getSettingsRepository().getBoolean("keyboard_hiding_enabled", false);
    }

    public static final void setKeyboardHidingEnabled(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "keyboard_hiding_enabled", Boolean.valueOf(z), false, 4, null);
    }

    public static final boolean getFullscreenInputEnabled() {
        return INSTANCE.getSettingsRepository().getBoolean("fullscreen_input_enabled", false);
    }

    public static final void setFullscreenInputEnabled(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "fullscreen_input_enabled", Boolean.valueOf(z), false, 4, null);
    }

    public static final QuickAction getQuickAction() {
        try {
            return QuickAction.valueOf(INSTANCE.getSettingsRepository().getString("quick_action", "REACTION"));
        } catch (Exception unused) {
            return QuickAction.REACTION;
        }
    }

    public static final void setQuickAction(QuickAction value) {
        Intrinsics.checkNotNullParameter(value, "value");
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "quick_action", value.name(), false, 4, null);
    }

    public static final boolean getShortActionsEnabled() {
        return INSTANCE.getSettingsRepository().getBoolean("short_actions_enabled", false);
    }

    public static final void setShortActionsEnabled(boolean z) {
        INSTANCE.getSettingsRepository().putBoolean("short_actions_enabled", z);
    }
}

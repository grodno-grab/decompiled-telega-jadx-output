package ru.dahl.messenger.settings;

import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.telegram.messenger.FileLog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.INavigationLayout;
import org.telegram.ui.LaunchActivity;
import ru.dahl.messenger.settings.model.NavDrawerSettings;
import ru.dahl.messenger.utils.Json;

/* JADX INFO: compiled from: DahlGeneralSettings.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DahlGeneralSettings {
    public static final DahlGeneralSettings INSTANCE = new DahlGeneralSettings();
    private static Boolean forwardOptionNoSender;

    public static /* synthetic */ void getForwardOptionNoSender$annotations() {
    }

    public static /* synthetic */ void getHideMessageReadStatus$annotations() {
    }

    public static /* synthetic */ void getNavigationDrawerItems$annotations() {
    }

    public static /* synthetic */ void isHiddenHelpBlock$annotations() {
    }

    public static /* synthetic */ void isOffline$annotations() {
    }

    private DahlGeneralSettings() {
    }

    private final SettingsRepository getSettingsRepository() {
        return SettingsRepository.Companion.currentInstance();
    }

    public static final boolean isHiddenHelpBlock() {
        return INSTANCE.getSettingsRepository().getBoolean("hide_help_block", false);
    }

    public static final void setHiddenHelpBlock(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "hide_help_block", Boolean.valueOf(z), false, 4, null);
    }

    public static final NavDrawerSettings getNavigationDrawerItems() {
        return new NavDrawerSettings(false, false, false, false, false, false, false, false, false, false, false, 2047, null).get();
    }

    public static final void setNavigationDrawerItems(NavDrawerSettings value) {
        INavigationLayout parentLayout;
        Intrinsics.checkNotNullParameter(value, "value");
        value.save();
        BaseFragment safeLastFragment = LaunchActivity.getSafeLastFragment();
        if (safeLastFragment == null || (parentLayout = safeLastFragment.getParentLayout()) == null) {
            return;
        }
        parentLayout.rebuildFragments(0);
    }

    public static final boolean isOffline() {
        return INSTANCE.getSettingsRepository().getBoolean("offline_mode", false);
    }

    public static final void setOffline(boolean z) {
        INavigationLayout parentLayout;
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "offline_mode", Boolean.valueOf(z), false, 4, null);
        BaseFragment safeLastFragment = LaunchActivity.getSafeLastFragment();
        if (safeLastFragment == null || (parentLayout = safeLastFragment.getParentLayout()) == null) {
            return;
        }
        parentLayout.rebuildFragments(0);
    }

    public static final void putToRecentChats(long j) {
        DahlGeneralSettings dahlGeneralSettings = INSTANCE;
        LinkedHashSet<Long> recentChats = dahlGeneralSettings.getRecentChats();
        recentChats.remove(Long.valueOf(j));
        recentChats.add(Long.valueOf(j));
        String json = Json.INSTANCE.getGson().toJson(CollectionsKt.drop(recentChats, recentChats.size() <= 100 ? 0 : recentChats.size() - 100));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        dahlGeneralSettings.getSettingsRepository().putString(DahlSettingsKeys.RECENT_CHATS_LIST, json);
    }

    public static final void removeFromRecentChats(long j) {
        DahlGeneralSettings dahlGeneralSettings = INSTANCE;
        LinkedHashSet<Long> recentChats = dahlGeneralSettings.getRecentChats();
        recentChats.remove(Long.valueOf(j));
        String json = Json.INSTANCE.getGson().toJson(recentChats);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        dahlGeneralSettings.getSettingsRepository().putString(DahlSettingsKeys.RECENT_CHATS_LIST, json);
    }

    public static final void clearRecentChats() {
        INSTANCE.getSettingsRepository().putString(DahlSettingsKeys.RECENT_CHATS_LIST, "");
    }

    public final LinkedHashSet<Long> getRecentChats() {
        LinkedHashSet<Long> linkedHashSet = new LinkedHashSet<>();
        try {
            String string = getSettingsRepository().getString(DahlSettingsKeys.RECENT_CHATS_LIST, "");
            if (StringsKt.isBlank(string)) {
                return linkedHashSet;
            }
            linkedHashSet.addAll((Collection) Json.INSTANCE.getGson().fromJson(string, new TypeToken<LinkedHashSet<Long>>() { // from class: ru.dahl.messenger.settings.DahlGeneralSettings$getRecentChats$type$1
            }.getType()));
        } catch (JsonSyntaxException e) {
            FileLog.e("Error parsing recent chats", e);
        }
        return linkedHashSet;
    }

    public static final boolean getHideMessageReadStatus() {
        return INSTANCE.getSettingsRepository().getBoolean("hide_message_read_status", false);
    }

    public static final void setHideMessageReadStatus(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "hide_message_read_status", Boolean.valueOf(z), false, 4, null);
    }

    public static final Boolean getForwardOptionNoSender() {
        return forwardOptionNoSender;
    }

    public static final void setForwardOptionNoSender(Boolean bool) {
        forwardOptionNoSender = bool;
    }
}

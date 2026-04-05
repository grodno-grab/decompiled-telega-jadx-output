package ru.dahl.messenger.settings;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.UserConfig;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.LaunchActivity;
import ru.dahl.messenger.DahlInitializer;
import ru.dahl.messenger.data.entity.DahlSettingsObject;
import ru.dahl.messenger.data.entity.TelegaConfigResponse;
import ru.dahl.messenger.data.entity.TelegaUserConfig;
import ru.dahl.messenger.data.rest.ApiCallbackKt;
import ru.dahl.messenger.data.rest.RestClient;
import ru.dahl.messenger.data.rest.SettingsService;
import ru.dahl.messenger.helpers.CallsPopupsHelper;
import ru.dahl.messenger.helpers.SettingsPopupsHelper;
import ru.dahl.messenger.settings.model.CameraType;
import ru.dahl.messenger.settings.model.NavDrawerSettings;
import ru.dahl.messenger.settings.model.QuickAction;
import ru.dahl.messenger.utils.ResultCompat;
import ru.dahl.messenger.wall.data.repository.WallRepository;

/* JADX INFO: compiled from: SettingsRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SettingsRepository implements NotificationCenter.NotificationCenterDelegate {
    public static final Companion Companion = new Companion(null);
    private static final ConcurrentHashMap<Long, SettingsRepository> instances = new ConcurrentHashMap<>();
    private SharedPreferences currentSharedPreferences;
    private final AtomicBoolean getPrivacySettingsIsRunning;
    private final AtomicBoolean getSettingsIsRunning;
    private final SharedPreferences legacySharedPreferences;
    private final boolean remoteSyncEnabled;
    private final long userId;

    public static final SettingsRepository currentInstance() {
        return Companion.currentInstance();
    }

    public static final SettingsRepository getInstance(long j) {
        return Companion.getInstance(j);
    }

    public final int mapToChatListLines(int i) {
        if (i != 0) {
            return i != 1 ? 3 : 2;
        }
        return 1;
    }

    public final int mapToChatListType(int i) {
        if (i != 1) {
            return i != 2 ? 2 : 1;
        }
        return 0;
    }

    public SettingsRepository(long j) {
        this.userId = j;
        SharedPreferences legacySharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("mainconfig", 0);
        this.legacySharedPreferences = legacySharedPreferences;
        if (getSettingsSynced() && j != 0) {
            legacySharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("mainconfig" + j, 0);
            Intrinsics.checkNotNullExpressionValue(legacySharedPreferences, "getSharedPreferences(...)");
        } else {
            Intrinsics.checkNotNullExpressionValue(legacySharedPreferences, "legacySharedPreferences");
        }
        this.currentSharedPreferences = legacySharedPreferences;
        this.getSettingsIsRunning = new AtomicBoolean(false);
        this.getPrivacySettingsIsRunning = new AtomicBoolean(false);
        this.remoteSyncEnabled = getSettingsSynced();
    }

    public final long getUserId() {
        return this.userId;
    }

    /* JADX INFO: compiled from: SettingsRepository.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SettingsRepository currentInstance() {
            return getInstance(DahlInitializer.INSTANCE.getBridge().getCurrentUserId());
        }

        public final SettingsRepository getInstance(long j) {
            Object objPutIfAbsent;
            ConcurrentHashMap concurrentHashMap = SettingsRepository.instances;
            Long lValueOf = Long.valueOf(j);
            Object settingsRepository = concurrentHashMap.get(lValueOf);
            if (settingsRepository == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (settingsRepository = new SettingsRepository(j)))) != null) {
                settingsRepository = objPutIfAbsent;
            }
            Intrinsics.checkNotNullExpressionValue(settingsRepository, "getOrPut(...)");
            return (SettingsRepository) settingsRepository;
        }
    }

    public final void putBoolean(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = this.currentSharedPreferences.edit();
        editorEdit.putBoolean(key, z);
        editorEdit.apply();
    }

    public final void putInt(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = this.currentSharedPreferences.edit();
        editorEdit.putInt(key, i);
        editorEdit.apply();
    }

    public final void putString(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences.Editor editorEdit = this.currentSharedPreferences.edit();
        editorEdit.putString(key, value);
        editorEdit.apply();
    }

    public final void putLong(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = this.currentSharedPreferences.edit();
        editorEdit.putLong(key, j);
        editorEdit.apply();
    }

    public final boolean getBoolean(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.currentSharedPreferences.getBoolean(key, z);
    }

    public final int getInt(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.currentSharedPreferences.getInt(key, i);
    }

    public final String getString(String key, String defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defValue, "defValue");
        String string = this.currentSharedPreferences.getString(key, defValue);
        return string == null ? defValue : string;
    }

    public final long getLong(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.currentSharedPreferences.getLong(key, j);
    }

    public static /* synthetic */ void applySettingChange$default(SettingsRepository settingsRepository, String str, Object obj, boolean z, int i, Object obj2) {
        if ((i & 4) != 0) {
            z = true;
        }
        settingsRepository.applySettingChange(str, obj, z);
    }

    public final void applySettingChange(String key, Object value, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof Boolean) {
            putBoolean(key, ((Boolean) value).booleanValue());
        } else if (value instanceof Integer) {
            putInt(key, ((Number) value).intValue());
        } else if (value instanceof String) {
            putString(key, (String) value);
        } else if (value instanceof Long) {
            putLong(key, ((Number) value).longValue());
        }
        if (this.remoteSyncEnabled && z) {
            saveSettingsRemote();
        }
    }

    public final void addListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.currentSharedPreferences.registerOnSharedPreferenceChangeListener(listener);
    }

    public final void removeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.currentSharedPreferences.unregisterOnSharedPreferenceChangeListener(listener);
    }

    public final void getSettings() {
        if (this.userId == 0) {
            return;
        }
        if (!getSettingsSynced()) {
            if (this.getSettingsIsRunning.compareAndSet(false, true)) {
                DahlSettingsRemoteManager.INSTANCE.getSettings(new Function1() { // from class: ru.dahl.messenger.settings.SettingsRepository$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsRepository.getSettings$lambda$5(this.f$0, (ResultCompat) obj);
                    }
                });
                return;
            }
            return;
        }
        updatePrivacySettings();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getSettings$lambda$5(SettingsRepository settingsRepository, ResultCompat response) {
        Intrinsics.checkNotNullParameter(response, "response");
        TelegaConfigResponse telegaConfigResponse = (TelegaConfigResponse) response.getOrNull();
        if (telegaConfigResponse != null) {
            settingsRepository.setSettingsSynced(true);
            if (!telegaConfigResponse.getSettingsConfig().isDefault()) {
                settingsRepository.askToRestoreSettings(telegaConfigResponse.getSettingsConfig().getSettings());
            } else {
                settingsRepository.saveLegacySettingsRemote();
            }
        } else {
            settingsRepository.updatePrivacySettings();
        }
        settingsRepository.getSettingsIsRunning.set(false);
        return Unit.INSTANCE;
    }

    public final void getUserSettings() {
        ApiCallbackKt.enqueueWith(SettingsService.DefaultImpls.getUserSettings$default(RestClient.INSTANCE.getSettingsService(UserConfig.getInstance(UserConfig.selectedAccount).clientUserId), null, 1, null), new Function1() { // from class: ru.dahl.messenger.settings.SettingsRepository$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SettingsRepository.getUserSettings$lambda$7(this.f$0, (ResultCompat) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getUserSettings$lambda$7(SettingsRepository settingsRepository, ResultCompat result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Object objM18302getResultd1pmJ48 = result.m18302getResultd1pmJ48();
        if (Result.m834isSuccessimpl(objM18302getResultd1pmJ48)) {
            TelegaConfigResponse telegaConfigResponse = (TelegaConfigResponse) objM18302getResultd1pmJ48;
            settingsRepository.putBoolean(DahlSettingsKeys.FILTER_ENABLED_KEY, telegaConfigResponse.getUserConfig().getBlacklistFilterEnabled());
            settingsRepository.putBoolean(DahlSettingsKeys.INVITE_FRIENDS_ENABLED_KEY, telegaConfigResponse.getUserConfig().getInviteFriendEnabled());
        }
        return Unit.INSTANCE;
    }

    public final TelegaUserConfig getUserConfig() {
        return new TelegaUserConfig(null, getBoolean(DahlSettingsKeys.FILTER_ENABLED_KEY, false), getBoolean(DahlSettingsKeys.INVITE_FRIENDS_ENABLED_KEY, true), 1, null);
    }

    private final void saveLegacySettingsRemote() {
        DahlSettingsObject dahlSettingsObjectMapSettingsToObject = mapSettingsToObject();
        DahlSettingsRemoteManager.INSTANCE.saveChange(dahlSettingsObjectMapSettingsToObject, new Function1() { // from class: ru.dahl.messenger.settings.SettingsRepository$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SettingsRepository.saveLegacySettingsRemote$lambda$8((ResultCompat) obj);
            }
        });
        moveToNewPrefs(dahlSettingsObjectMapSettingsToObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit saveLegacySettingsRemote$lambda$8(ResultCompat it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private final void moveToNewPrefs(DahlSettingsObject dahlSettingsObject) {
        this.currentSharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("mainconfig" + this.userId, 0);
        if (dahlSettingsObject != null) {
            saveReceivedSettings(dahlSettingsObject);
        }
        setSettingsSynced(true);
        updatePrivacySettings();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit saveSettingsRemote$lambda$10(ResultCompat it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final void saveSettingsRemote() {
        DahlSettingsRemoteManager.INSTANCE.saveChange(mapSettingsToObject(), new Function1() { // from class: ru.dahl.messenger.settings.SettingsRepository$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SettingsRepository.saveSettingsRemote$lambda$10((ResultCompat) obj);
            }
        });
    }

    public final void saveReceivedSettings(DahlSettingsObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        DahlChatsSettings.setRecentChatsEnabled(data.getShowRecentChats());
        DahlChatsSettings.setConfirmCall(data.getCallConfirmation());
        DahlChatsSettings.setFullscreenInputEnabled(data.getChatFullscreenInput());
        DahlChatsSettings.setVideoMessageCamera(mapToCameraType(data.getVideoMessageCamera()));
        DahlChatsSettings.setConfirmAudioMessage(data.getSendAudioConfirmation());
        DahlChatsSettings.setKeyboardHidingEnabled(data.getKeyboardHidingEnabled());
        DahlChatsSettings.setQuickAction(mapToQuickAction(data.getChatsMessageDoubleTapActionType()));
        DahlChatsSettings.setShortActionsEnabled(data.getChatsFormattingPanelEnabled());
        DahlCtxMenuSettings.setAllowForwardToSaved(data.getForwardToSaved());
        DahlCtxMenuSettings.setAllowReport(data.getAllowReport());
        DahlCtxMenuSettings.setAllowForward(data.getAllowForward());
        DahlCtxMenuSettings.setAllowReply(data.getAllowReply());
        DahlCtxMenuSettings.setAllowDownload(data.getAllowDownload());
        DahlCtxMenuSettings.setAllowForwardNoName(data.getForwardWithoutName());
        DahlCtxMenuSettings.setAllowReplyPersonally(data.getReplyPersonally());
        DahlGeneralSettings.setHiddenHelpBlock(data.getHideHelpBlock());
        DahlGeneralSettings.setNavigationDrawerItems(mapToNavDrawerItems(data));
        DahlPremiumSettings.setHidePremium(data.getHidePremiumBlock());
        DahlPremiumSettings.setEmojiStatus(data.getPremiumShowStatusIcon());
        DahlPremiumSettings.setAnimatedStickers(data.getPremiumShowAnimatedSticker());
        DahlPremiumSettings.setAnimatedAvatars(data.getPremiumShowAnimatedAvatar());
        DahlPremiumSettings.setAnimatedReactions(data.getPremiumShowAnimatedReactions());
        DahlPremiumSettings.setHideAddStory(data.getStoriesHidePublishButton());
        DahlPremiumSettings.setHideStories(data.getStoriesHideStories());
        DahlPremiumSettings.setHideViewedStories(data.getStoriesHideViewedStories());
        DahlPremiumSettings.setHideStoriesInArchive(data.getStoriesHideInArchive());
        WallRepository.Companion companion = WallRepository.Companion;
        companion.currentInstance().setExcludedChannels(data.getWallExcludedChannels());
        companion.currentInstance().setShowInChats(data.getWallShowInChats());
        companion.currentInstance().setArchivedChannels(data.getWallShowArchivedChannels());
    }

    private final QuickAction mapToQuickAction(int i) {
        if (i == 0) {
            return QuickAction.NONE;
        }
        if (i == 1) {
            return QuickAction.REACTION;
        }
        if (i == 2) {
            return QuickAction.FORWARD;
        }
        if (i == 3) {
            return QuickAction.FORWARD_TO_SAVED;
        }
        if (i == 4) {
            return QuickAction.EDIT;
        }
        return QuickAction.REACTION;
    }

    public final DahlSettingsObject mapSettingsToObject() {
        boolean proxy = DahlGeneralSettings.getNavigationDrawerItems().getProxy();
        boolean profile = DahlGeneralSettings.getNavigationDrawerItems().getProfile();
        boolean changeStatus = DahlGeneralSettings.getNavigationDrawerItems().getChangeStatus();
        boolean wallet = DahlGeneralSettings.getNavigationDrawerItems().getWallet();
        boolean newGroup = DahlGeneralSettings.getNavigationDrawerItems().getNewGroup();
        boolean contacts = DahlGeneralSettings.getNavigationDrawerItems().getContacts();
        boolean calls = DahlGeneralSettings.getNavigationDrawerItems().getCalls();
        boolean savedMessages = DahlGeneralSettings.getNavigationDrawerItems().getSavedMessages();
        boolean telegramFeatures = DahlGeneralSettings.getNavigationDrawerItems().getTelegramFeatures();
        boolean wall = DahlGeneralSettings.getNavigationDrawerItems().getWall();
        boolean zIsHiddenHelpBlock = DahlGeneralSettings.isHiddenHelpBlock();
        boolean zIsHidePremium = DahlPremiumSettings.isHidePremium();
        boolean zIsEmojiStatus = DahlPremiumSettings.isEmojiStatus();
        boolean zIsAnimatedAvatars = DahlPremiumSettings.isAnimatedAvatars();
        boolean zIsAnimatedReactions = DahlPremiumSettings.isAnimatedReactions();
        boolean zIsAnimatedStickers = DahlPremiumSettings.isAnimatedStickers();
        WallRepository.Companion companion = WallRepository.Companion;
        return new DahlSettingsObject(proxy, profile, changeStatus, wallet, newGroup, contacts, calls, savedMessages, telegramFeatures, wall, zIsHiddenHelpBlock, zIsHidePremium, zIsEmojiStatus, zIsAnimatedAvatars, zIsAnimatedReactions, zIsAnimatedStickers, true, companion.currentInstance().getArchivedChannels(), companion.currentInstance().getExcludedChannels(), companion.currentInstance().getShowInChats(), DahlCtxMenuSettings.getAllowDownload(), DahlCtxMenuSettings.getAllowReply(), DahlCtxMenuSettings.getAllowReport(), DahlCtxMenuSettings.getAllowForward(), DahlCtxMenuSettings.getAllowForwardNoName(), DahlCtxMenuSettings.getAllowForwardToSaved(), DahlCtxMenuSettings.getAllowReplyPersonally(), DahlPremiumSettings.getHideAddStory(), DahlPremiumSettings.isHideStories(), DahlPremiumSettings.getHideViewedStories(), DahlPremiumSettings.isHideStoriesInArchive(), DahlChatsSettings.getShortActionsEnabled(), DahlChatsSettings.getQuickAction().ordinal(), DahlChatsSettings.isConfirmAudioMessage(), DahlChatsSettings.isConfirmCall(), DahlChatsSettings.getVideoMessageCamera().ordinal(), DahlChatsSettings.isRecentChatsEnabled(), DahlChatsSettings.getFullscreenInputEnabled(), DahlChatsSettings.isKeyboardHidingEnabled());
    }

    private final CameraType mapToCameraType(int i) {
        if (i == 0) {
            return CameraType.ALWAYS_ASK;
        }
        if (i == 1) {
            return CameraType.BACK;
        }
        if (i == 2) {
            return CameraType.FRONT;
        }
        return CameraType.ALWAYS_ASK;
    }

    private final NavDrawerSettings mapToNavDrawerItems(DahlSettingsObject dahlSettingsObject) {
        return new NavDrawerSettings(dahlSettingsObject.getAndroidNavProxy(), dahlSettingsObject.getAndroidNavProfile(), dahlSettingsObject.getAndroidNavStatus(), dahlSettingsObject.getAndroidNavWallet(), dahlSettingsObject.getAndroidNavNewGroup(), dahlSettingsObject.getAndroidNavContacts(), dahlSettingsObject.getAndroidNavCalls(), dahlSettingsObject.getAndroidNavSavedMsgs(), false, dahlSettingsObject.getAndroidNavTgFeatures(), dahlSettingsObject.getAndroidNavWall(), 256, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reset$lambda$11(ResultCompat it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final void reset() {
        DahlSettingsRemoteManager.INSTANCE.reset(new Function1() { // from class: ru.dahl.messenger.settings.SettingsRepository$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SettingsRepository.reset$lambda$11((ResultCompat) obj);
            }
        });
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void askToRestoreSettings(final DahlSettingsObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (getSettingsRestoreShowed()) {
            return;
        }
        SettingsPopupsHelper.INSTANCE.showRestoreSettingsPopup(new Function0() { // from class: ru.dahl.messenger.settings.SettingsRepository$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SettingsRepository.askToRestoreSettings$lambda$12(this.f$0, data);
            }
        }, new Function0() { // from class: ru.dahl.messenger.settings.SettingsRepository$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SettingsRepository.askToRestoreSettings$lambda$14(this.f$0);
            }
        }, new Function0() { // from class: ru.dahl.messenger.settings.SettingsRepository$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SettingsRepository.askToRestoreSettings$lambda$15(this.f$0);
            }
        });
        setSettingsRestoreShowed(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit askToRestoreSettings$lambda$12(SettingsRepository settingsRepository, DahlSettingsObject dahlSettingsObject) {
        settingsRepository.moveToNewPrefs(dahlSettingsObject);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit askToRestoreSettings$lambda$14(SettingsRepository settingsRepository) {
        DahlSettingsRemoteManager.INSTANCE.reset(new Function1() { // from class: ru.dahl.messenger.settings.SettingsRepository$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SettingsRepository.askToRestoreSettings$lambda$14$lambda$13((ResultCompat) obj);
            }
        });
        settingsRepository.moveToNewPrefs(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit askToRestoreSettings$lambda$14$lambda$13(ResultCompat it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit askToRestoreSettings$lambda$15(SettingsRepository settingsRepository) {
        settingsRepository.updatePrivacySettings();
        return Unit.INSTANCE;
    }

    public final boolean getSettingsSynced() {
        if (this.currentSharedPreferences == null) {
            return this.legacySharedPreferences.getBoolean("settings_synced", false);
        }
        return getBoolean("settings_synced", false);
    }

    public final void setSettingsSynced(boolean z) {
        putBoolean("settings_synced", z);
    }

    public final boolean getSettingsRestoreShowed() {
        return getBoolean("settings_restore_showed", false);
    }

    public final void setSettingsRestoreShowed(boolean z) {
        putBoolean("settings_restore_showed", z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T get(String key, T t) {
        Intrinsics.checkNotNullParameter(key, "key");
        return t instanceof Boolean ? (T) Boolean.valueOf(getBoolean(key, ((Boolean) t).booleanValue())) : t instanceof Integer ? (T) Integer.valueOf(getInt(key, ((Number) t).intValue())) : t instanceof String ? (T) getString(key, (String) t) : t instanceof Long ? (T) Long.valueOf(getLong(key, ((Number) t).longValue())) : (T) getString(key, "");
    }

    public final void resetCallsPopupsSettings() {
        DahlSettings.INSTANCE.putBoolean("improve_calls_popups_shown_" + this.userId, false);
        this.getPrivacySettingsIsRunning.set(false);
    }

    private final void updatePrivacySettings() {
        if (this.getPrivacySettingsIsRunning.compareAndSet(true, true)) {
            return;
        }
        if (DahlSettings.INSTANCE.getBoolean("improve_calls_popups_shown_" + this.userId, false)) {
            return;
        }
        NotificationCenter.getInstance(UserConfig.selectedAccount).addObserver(this, NotificationCenter.privacyRulesUpdated);
        ContactsController.getInstance(UserConfig.selectedAccount).loadPrivacySettings();
    }

    @Override // org.telegram.messenger.NotificationCenter.NotificationCenterDelegate
    public void didReceivedNotification(int i, int i2, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        int i3 = NotificationCenter.privacyRulesUpdated;
        if (i == i3 && i2 == UserConfig.selectedAccount && !ContactsController.getInstance(i2).getLoadingPrivacyInfo(3)) {
            BaseFragment safeLastFragment = LaunchActivity.getSafeLastFragment();
            if ((safeLastFragment instanceof DialogsActivity ? (DialogsActivity) safeLastFragment : null) != null) {
                CallsPopupsHelper.showEnableStableCallAlertPostAuth();
                NotificationCenter.getInstance(i2).removeObserver(this, i3);
                DahlSettings.INSTANCE.putBoolean("improve_calls_popups_shown_" + this.userId, true);
            }
        }
    }

    public final void applySettingsChanges(List<? extends Pair> pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        for (Pair pair : pairs) {
            applySettingChange((String) pair.getFirst(), pair.getSecond(), false);
        }
        if (this.remoteSyncEnabled) {
            saveSettingsRemote();
        }
    }
}

package ru.dahl.messenger.settings;

import android.app.Application;
import android.content.SharedPreferences;
import io.github.aakira.napier.Napier;
import j$.time.Instant;
import j$.time.temporal.ChronoUnit;
import java.util.HashSet;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.dahl.messenger.DahlInitializer;
import ru.dahl.messenger.data.entity.DahlUser;
import ru.dahl.messenger.utils.Json;

/* JADX INFO: compiled from: DahlSettings.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DahlSettings {
    public static final DahlSettings INSTANCE = new DahlSettings();
    public static final String KEY_DAHL_PROFILE = "dahl_profile";
    private static SharedPreferences inviteSharedPreferences;
    private static SharedPreferences sharedPreferences;

    public static /* synthetic */ void getInviteShown$annotations() {
    }

    public static /* synthetic */ void isTestInviteCooldown$annotations() {
    }

    public final boolean isTestBaseUrl() {
        return false;
    }

    private DahlSettings() {
    }

    public final SharedPreferences getSharedPreferences() {
        SharedPreferences sharedPreferences2 = sharedPreferences;
        if (sharedPreferences2 != null) {
            return sharedPreferences2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
        return null;
    }

    public final SharedPreferences getInviteSharedPreferences() {
        SharedPreferences sharedPreferences2 = inviteSharedPreferences;
        if (sharedPreferences2 != null) {
            return sharedPreferences2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("inviteSharedPreferences");
        return null;
    }

    public final void init(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        inviteSharedPreferences = application.getSharedPreferences("invites", 0);
        sharedPreferences = application.getSharedPreferences("mainconfig", 0);
    }

    public final void putBoolean(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
        editorEdit.putBoolean(key, z);
        editorEdit.apply();
    }

    public final void putInt(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
        editorEdit.putInt(key, i);
        editorEdit.apply();
    }

    public final void putString(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
        editorEdit.putString(key, value);
        editorEdit.apply();
    }

    public final void putLong(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
        editorEdit.putLong(key, j);
        editorEdit.apply();
    }

    public final boolean getBoolean(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getSharedPreferences().getBoolean(key, z);
    }

    public final int getInt(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getSharedPreferences().getInt(key, i);
    }

    public final String getString(String key, String defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defValue, "defValue");
        String string = getSharedPreferences().getString(key, defValue);
        return string == null ? defValue : string;
    }

    public final long getLong(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getSharedPreferences().getLong(key, j);
    }

    public final void remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
        editorEdit.remove(key);
        editorEdit.apply();
    }

    public final void remove(String... keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
        for (String str : keys) {
            editorEdit.remove(str);
        }
        editorEdit.apply();
    }

    public static final boolean isJoinedToDahlChannel(long j) {
        return INSTANCE.getBoolean("joined_to_dahl_ch_" + j, false);
    }

    public static final void setJoinedToDahlChannel(long j, boolean z) {
        INSTANCE.putBoolean("joined_to_dahl_ch_" + j, z);
    }

    public static final DahlUser getProfile(long j) {
        try {
            String string = INSTANCE.getString("dahl_profile_" + j, "");
            return StringsKt.isBlank(string) ? DahlUser.Companion.getEmpty() : (DahlUser) Json.INSTANCE.getGson().fromJson(string, DahlUser.class);
        } catch (Exception e) {
            Napier.w$default(Napier.INSTANCE, "Dahl profile get error!", e, null, 4, null);
            return DahlUser.Companion.getEmpty();
        }
    }

    public final void setProfile(long j, DahlUser value) {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            String json = Json.INSTANCE.getGson().toJson(value);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            putString("dahl_profile_" + j, json);
        } catch (Exception e) {
            Napier.e$default(Napier.INSTANCE, "Dahl profile set error!", e, null, 4, null);
        }
    }

    public final void removeProfile(long j) {
        remove("dahl_profile_" + j);
    }

    public static final void setInviteSheetShown() {
        clearInvitePreferences();
        setTestInviteCooldown(false);
        setInviteShown(true);
        SharedPreferences.Editor editorEdit = INSTANCE.getSharedPreferences().edit();
        editorEdit.putString("lastInviteTimestamp", Instant.now().toString());
        editorEdit.apply();
    }

    public static final void setInChatInviteClosed(long j) {
        setTestInviteCooldown(false);
        SharedPreferences.Editor editorEdit = INSTANCE.getSharedPreferences().edit();
        editorEdit.putString("lastInChatInviteTimestamp" + j, Instant.now().toString());
        editorEdit.apply();
    }

    public static final void doNotShowInviteSheet(long j) {
        DahlSettings dahlSettings = INSTANCE;
        Set<String> stringSet = dahlSettings.getSharedPreferences().getStringSet("disabled", SetsKt.emptySet());
        HashSet hashSet = new HashSet();
        if (stringSet != null && !stringSet.isEmpty()) {
            hashSet.addAll(stringSet);
        }
        hashSet.add(String.valueOf(j));
        SharedPreferences.Editor editorEdit = dahlSettings.getSharedPreferences().edit();
        editorEdit.putStringSet("disabled", hashSet);
        editorEdit.apply();
    }

    public static final void doNotShowInChatInviteButton(long j) {
        DahlSettings dahlSettings = INSTANCE;
        Set<String> stringSet = dahlSettings.getSharedPreferences().getStringSet("disabledInChat", SetsKt.emptySet());
        HashSet hashSet = new HashSet();
        if (stringSet != null && !stringSet.isEmpty()) {
            hashSet.addAll(stringSet);
        }
        hashSet.add(String.valueOf(j));
        SharedPreferences.Editor editorEdit = dahlSettings.getSharedPreferences().edit();
        editorEdit.putStringSet("disabledInChat", hashSet);
        editorEdit.apply();
    }

    public final void clearInvitesSent() {
        SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
        editorEdit.putStringSet("disabledInChat", SetsKt.emptySet());
        editorEdit.apply();
    }

    public static final boolean shouldShowInviteSheet(long j) {
        return DahlInitializer.INSTANCE.getBridge().getFeatureManager().isInviteSheetInChatEnabled() && !isSetToNotShowInvite(j) && checkIsPastCooldown() && !getInviteShown() && INSTANCE.getMessagesCount(j) >= 3;
    }

    public static final boolean shouldShowInChatInviteButton(long j) {
        return DahlInitializer.INSTANCE.getBridge().getFeatureManager().isInviteStickyBannerInChatEnabled() && checkIsInChatInvitePastCooldown(j) && !isSetToNotShowInChatInviteButton(j);
    }

    private final int getMessagesCount(long j) {
        return getInviteSharedPreferences().getInt(String.valueOf(j), 0);
    }

    public static final void incrementMessagesCount(long j) {
        DahlSettings dahlSettings = INSTANCE;
        int messagesCount = dahlSettings.getMessagesCount(j);
        SharedPreferences.Editor editorEdit = dahlSettings.getInviteSharedPreferences().edit();
        editorEdit.putInt(String.valueOf(j), messagesCount + 1);
        editorEdit.apply();
    }

    public static final void clearInvitePreferences() {
        SharedPreferences.Editor editorEdit = INSTANCE.getInviteSharedPreferences().edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    public static final boolean isSetToNotShowInvite(long j) {
        Set<String> stringSet = INSTANCE.getSharedPreferences().getStringSet("disabled", SetsKt.emptySet());
        return stringSet != null && stringSet.contains(String.valueOf(j));
    }

    public static final boolean isSetToNotShowInChatInviteButton(long j) {
        Set<String> stringSet = INSTANCE.getSharedPreferences().getStringSet("disabledInChat", SetsKt.emptySet());
        return stringSet != null && stringSet.contains(String.valueOf(j));
    }

    public static final boolean getInviteShown() {
        return INSTANCE.getSharedPreferences().getBoolean("isShown", false);
    }

    public static final void setInviteShown(boolean z) {
        SharedPreferences.Editor editorEdit = INSTANCE.getSharedPreferences().edit();
        editorEdit.putBoolean("isShown", z);
        editorEdit.apply();
    }

    public static final boolean isTestInviteCooldown() {
        return INSTANCE.getSharedPreferences().getBoolean("isTestInviteCooldown", false);
    }

    public static final void setTestInviteCooldown(boolean z) {
        SharedPreferences.Editor editorEdit = INSTANCE.getSharedPreferences().edit();
        editorEdit.putBoolean("isTestInviteCooldown", z);
        editorEdit.apply();
    }

    public static final boolean checkIsPastCooldown() {
        String string = INSTANCE.getSharedPreferences().getString("lastInviteTimestamp", "");
        if (string == null || string.length() == 0) {
            return true;
        }
        Instant instant = Instant.parse(string);
        Instant instantF = Instant.now().f(3L, ChronoUnit.HOURS);
        Instant instantF2 = Instant.now().f(1L, ChronoUnit.MINUTES);
        if (isTestInviteCooldown()) {
            return instant.isBefore(instantF2);
        }
        return instant.isBefore(instantF);
    }

    public static final boolean checkIsInChatInvitePastCooldown(long j) {
        boolean zIsBefore;
        String str = "lastInChatInviteTimestamp" + j;
        DahlSettings dahlSettings = INSTANCE;
        String string = dahlSettings.getSharedPreferences().getString(str, "");
        if (string == null || string.length() == 0) {
            return true;
        }
        Instant instant = Instant.parse(string);
        Instant instantF = Instant.now().f(7L, ChronoUnit.DAYS);
        Instant instantF2 = Instant.now().f(1L, ChronoUnit.MINUTES);
        if (isTestInviteCooldown()) {
            zIsBefore = instant.isBefore(instantF2);
        } else {
            zIsBefore = instant.isBefore(instantF);
        }
        if (zIsBefore) {
            SharedPreferences.Editor editorEdit = dahlSettings.getSharedPreferences().edit();
            editorEdit.remove(str);
            editorEdit.apply();
        }
        return zIsBefore;
    }

    public final void setTestBaseUrl(boolean z) {
        SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
        editorEdit.putBoolean("telega_test_base_url", z);
        editorEdit.apply();
    }
}

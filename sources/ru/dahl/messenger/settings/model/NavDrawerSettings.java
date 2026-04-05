package ru.dahl.messenger.settings.model;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.ConnectionsManager;
import ru.dahl.messenger.remoteconfig.FeatureManager;
import ru.dahl.messenger.settings.SettingsRepository;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: compiled from: NavDrawerSettings.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class NavDrawerSettings {
    private final boolean calls;
    private final boolean changeStatus;
    private final ConnectionsManager connectionsManager;
    private final boolean contacts;
    private final FeatureManager featureManager;
    private final boolean inviteFriends;
    private final boolean newGroup;
    private final boolean profile;
    private final boolean proxy;
    private final boolean savedMessages;
    private final SettingsRepository settingsRepository;
    private final boolean telegramFeatures;
    private final boolean wall;
    private final boolean wallet;

    public NavDrawerSettings() {
        this(false, false, false, false, false, false, false, false, false, false, false, 2047, null);
    }

    public final boolean component1() {
        return this.proxy;
    }

    public final boolean component10() {
        return this.telegramFeatures;
    }

    public final boolean component11() {
        return this.wall;
    }

    public final boolean component2() {
        return this.profile;
    }

    public final boolean component3() {
        return this.changeStatus;
    }

    public final boolean component4() {
        return this.wallet;
    }

    public final boolean component5() {
        return this.newGroup;
    }

    public final boolean component6() {
        return this.contacts;
    }

    public final boolean component7() {
        return this.calls;
    }

    public final boolean component8() {
        return this.savedMessages;
    }

    public final boolean component9() {
        return this.inviteFriends;
    }

    public final NavDrawerSettings copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        return new NavDrawerSettings(z, z2, z3, z4, z5, z6, z7, z8, z9, z10, z11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NavDrawerSettings)) {
            return false;
        }
        NavDrawerSettings navDrawerSettings = (NavDrawerSettings) obj;
        return this.proxy == navDrawerSettings.proxy && this.profile == navDrawerSettings.profile && this.changeStatus == navDrawerSettings.changeStatus && this.wallet == navDrawerSettings.wallet && this.newGroup == navDrawerSettings.newGroup && this.contacts == navDrawerSettings.contacts && this.calls == navDrawerSettings.calls && this.savedMessages == navDrawerSettings.savedMessages && this.inviteFriends == navDrawerSettings.inviteFriends && this.telegramFeatures == navDrawerSettings.telegramFeatures && this.wall == navDrawerSettings.wall;
    }

    public int hashCode() {
        return (((((((((((((((((((Boolean.hashCode(this.proxy) * 31) + Boolean.hashCode(this.profile)) * 31) + Boolean.hashCode(this.changeStatus)) * 31) + Boolean.hashCode(this.wallet)) * 31) + Boolean.hashCode(this.newGroup)) * 31) + Boolean.hashCode(this.contacts)) * 31) + Boolean.hashCode(this.calls)) * 31) + Boolean.hashCode(this.savedMessages)) * 31) + Boolean.hashCode(this.inviteFriends)) * 31) + Boolean.hashCode(this.telegramFeatures)) * 31) + Boolean.hashCode(this.wall);
    }

    public String toString() {
        return "NavDrawerSettings(proxy=" + this.proxy + ", profile=" + this.profile + ", changeStatus=" + this.changeStatus + ", wallet=" + this.wallet + ", newGroup=" + this.newGroup + ", contacts=" + this.contacts + ", calls=" + this.calls + ", savedMessages=" + this.savedMessages + ", inviteFriends=" + this.inviteFriends + ", telegramFeatures=" + this.telegramFeatures + ", wall=" + this.wall + ")";
    }

    public NavDrawerSettings(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        this.proxy = z;
        this.profile = z2;
        this.changeStatus = z3;
        this.wallet = z4;
        this.newGroup = z5;
        this.contacts = z6;
        this.calls = z7;
        this.savedMessages = z8;
        this.inviteFriends = z9;
        this.telegramFeatures = z10;
        this.wall = z11;
        this.settingsRepository = SettingsRepository.Companion.currentInstance();
        this.featureManager = FeatureManager.Companion.currentInstance();
        this.connectionsManager = ConnectionsManager.getInstance(UserConfig.selectedAccount);
    }

    public /* synthetic */ NavDrawerSettings(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? true : z3, (i & 8) != 0 ? true : z4, (i & 16) != 0 ? true : z5, (i & 32) != 0 ? true : z6, (i & 64) != 0 ? true : z7, (i & 128) != 0 ? true : z8, (i & 256) != 0 ? true : z9, (i & 512) != 0 ? true : z10, (i & 1024) == 0 ? z11 : true);
    }

    public final boolean getProxy() {
        return this.proxy;
    }

    public final boolean getProfile() {
        return this.profile;
    }

    public final boolean getChangeStatus() {
        return this.changeStatus;
    }

    public final boolean getWallet() {
        return this.wallet;
    }

    public final boolean getNewGroup() {
        return this.newGroup;
    }

    public final boolean getContacts() {
        return this.contacts;
    }

    public final boolean getCalls() {
        return this.calls;
    }

    public final boolean getSavedMessages() {
        return this.savedMessages;
    }

    public final boolean getInviteFriends() {
        return this.inviteFriends;
    }

    public final boolean getTelegramFeatures() {
        return this.telegramFeatures;
    }

    public final boolean getWall() {
        return this.wall;
    }

    public final boolean isWallFeatureEnabled() {
        return this.featureManager.isWallEnabled();
    }

    public final boolean isParentalControlEnabled() {
        return this.featureManager.isParentalControlMenuItemEnabled();
    }

    public final NavDrawerSettings get() {
        return copy(this.settingsRepository.getBoolean("nav_drawer_proxy", true) && this.featureManager.isNoVPNModeEnabled() && !this.connectionsManager.isTelegaMode(), this.settingsRepository.getBoolean("nav_drawer_profile", true), this.settingsRepository.getBoolean("nav_drawer_change_status", true), this.settingsRepository.getBoolean("nav_drawer_wallet", true), this.settingsRepository.getBoolean("nav_drawer_new_group", true), this.settingsRepository.getBoolean("nav_drawer_contacts", true), this.settingsRepository.getBoolean("nav_drawer_calls", true), this.settingsRepository.getBoolean("nav_drawer_saved_messages", true), this.settingsRepository.getBoolean("nav_drawer_invite_friends", true), this.settingsRepository.getBoolean("nav_drawer_telegram_features", true), this.settingsRepository.getBoolean("nav_drawer_wall", true) && isWallFeatureEnabled());
    }

    public final void save() {
        if (this.wall != this.settingsRepository.getBoolean("nav_drawer_wall", true)) {
            Tracker.trackEvent(this.wall ? Tracker.EVENT_ENABLE_MENU_WALL : Tracker.EVENT_DISABLE_MENU_WALL);
        }
        this.settingsRepository.applySettingsChanges(CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("nav_drawer_proxy", Boolean.valueOf(this.proxy)), TuplesKt.to("nav_drawer_profile", Boolean.valueOf(this.profile)), TuplesKt.to("nav_drawer_change_status", Boolean.valueOf(this.changeStatus)), TuplesKt.to("nav_drawer_wallet", Boolean.valueOf(this.wallet)), TuplesKt.to("nav_drawer_new_group", Boolean.valueOf(this.newGroup)), TuplesKt.to("nav_drawer_contacts", Boolean.valueOf(this.contacts)), TuplesKt.to("nav_drawer_calls", Boolean.valueOf(this.calls)), TuplesKt.to("nav_drawer_saved_messages", Boolean.valueOf(this.savedMessages)), TuplesKt.to("nav_drawer_invite_friends", Boolean.valueOf(this.inviteFriends)), TuplesKt.to("nav_drawer_telegram_features", Boolean.valueOf(this.telegramFeatures)), TuplesKt.to("nav_drawer_wall", Boolean.valueOf(this.wall))}));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final String getInfoText(boolean z) {
        ?? r0 = this.proxy;
        int i = r0;
        if (this.profile) {
            i = r0 + 1;
        }
        if (z && this.changeStatus) {
            i++;
        }
        int i2 = i;
        if (this.wallet) {
            i2 = i + 1;
        }
        int i3 = i2;
        if (this.newGroup) {
            i3 = i2 + 1;
        }
        int i4 = i3;
        if (this.contacts) {
            i4 = i3 + 1;
        }
        int i5 = i4;
        if (this.calls) {
            i5 = i4 + 1;
        }
        int i6 = i5;
        if (this.savedMessages) {
            i6 = i5 + 1;
        }
        int i7 = i6;
        if (this.telegramFeatures) {
            i7 = i6 + 1;
        }
        int i8 = i7;
        if (this.wall) {
            i8 = i7 + 1;
        }
        String pluralString = LocaleController.formatPluralString("NavigationDrawerItems", i8, Integer.valueOf(i8));
        Intrinsics.checkNotNullExpressionValue(pluralString, "formatPluralString(...)");
        return pluralString;
    }
}

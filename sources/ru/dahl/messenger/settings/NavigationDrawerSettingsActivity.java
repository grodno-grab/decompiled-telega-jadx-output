package ru.dahl.messenger.settings;

import android.view.View;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalFragment;
import ru.dahl.messenger.settings.model.NavDrawerSettings;

/* JADX INFO: compiled from: NavigationDrawerSettingsActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class NavigationDrawerSettingsActivity extends UniversalFragment {
    public static final Companion Companion = new Companion(null);
    public static final int WALLET = -1;

    @Override // org.telegram.ui.Components.UniversalFragment
    protected boolean onLongClick(UItem uItem, View view, int i, float f, float f2) {
        return false;
    }

    /* JADX INFO: compiled from: NavigationDrawerSettingsActivity.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected CharSequence getTitle() {
        String string = LocaleController.getString(R.string.NavigationDrawer);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0010  */
    @Override // org.telegram.ui.Components.UniversalFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void fillItems(java.util.ArrayList<org.telegram.ui.Components.UItem> r5, org.telegram.ui.Components.UniversalAdapter r6) {
        /*
            Method dump skipped, instruction units count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.settings.NavigationDrawerSettingsActivity.fillItems(java.util.ArrayList, org.telegram.ui.Components.UniversalAdapter):void");
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected void onClick(UItem uItem, View view, int i, float f, float f2) {
        NavDrawerSettings navigationDrawerItems = DahlGeneralSettings.getNavigationDrawerItems();
        Integer numValueOf = uItem != null ? Integer.valueOf(uItem.id) : null;
        if (numValueOf != null && numValueOf.intValue() == 98) {
            DahlGeneralSettings.setNavigationDrawerItems(navigationDrawerItems.copy((2046 & 1) != 0 ? navigationDrawerItems.proxy : !navigationDrawerItems.getProxy(), (2046 & 2) != 0 ? navigationDrawerItems.profile : false, (2046 & 4) != 0 ? navigationDrawerItems.changeStatus : false, (2046 & 8) != 0 ? navigationDrawerItems.wallet : false, (2046 & 16) != 0 ? navigationDrawerItems.newGroup : false, (2046 & 32) != 0 ? navigationDrawerItems.contacts : false, (2046 & 64) != 0 ? navigationDrawerItems.calls : false, (2046 & 128) != 0 ? navigationDrawerItems.savedMessages : false, (2046 & 256) != 0 ? navigationDrawerItems.inviteFriends : false, (2046 & 512) != 0 ? navigationDrawerItems.telegramFeatures : false, (2046 & 1024) != 0 ? navigationDrawerItems.wall : false));
        } else if (numValueOf != null && numValueOf.intValue() == 16) {
            DahlGeneralSettings.setNavigationDrawerItems(navigationDrawerItems.copy((2046 & 1) != 0 ? navigationDrawerItems.proxy : false, (2046 & 2) != 0 ? navigationDrawerItems.profile : !navigationDrawerItems.getProfile(), (2046 & 4) != 0 ? navigationDrawerItems.changeStatus : false, (2046 & 8) != 0 ? navigationDrawerItems.wallet : false, (2046 & 16) != 0 ? navigationDrawerItems.newGroup : false, (2046 & 32) != 0 ? navigationDrawerItems.contacts : false, (2046 & 64) != 0 ? navigationDrawerItems.calls : false, (2046 & 128) != 0 ? navigationDrawerItems.savedMessages : false, (2046 & 256) != 0 ? navigationDrawerItems.inviteFriends : false, (2046 & 512) != 0 ? navigationDrawerItems.telegramFeatures : false, (2046 & 1024) != 0 ? navigationDrawerItems.wall : false));
        } else if (numValueOf != null && numValueOf.intValue() == 15) {
            DahlGeneralSettings.setNavigationDrawerItems(navigationDrawerItems.copy((2046 & 1) != 0 ? navigationDrawerItems.proxy : false, (2046 & 2) != 0 ? navigationDrawerItems.profile : false, (2046 & 4) != 0 ? navigationDrawerItems.changeStatus : !navigationDrawerItems.getChangeStatus(), (2046 & 8) != 0 ? navigationDrawerItems.wallet : false, (2046 & 16) != 0 ? navigationDrawerItems.newGroup : false, (2046 & 32) != 0 ? navigationDrawerItems.contacts : false, (2046 & 64) != 0 ? navigationDrawerItems.calls : false, (2046 & 128) != 0 ? navigationDrawerItems.savedMessages : false, (2046 & 256) != 0 ? navigationDrawerItems.inviteFriends : false, (2046 & 512) != 0 ? navigationDrawerItems.telegramFeatures : false, (2046 & 1024) != 0 ? navigationDrawerItems.wall : false));
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            DahlGeneralSettings.setNavigationDrawerItems(navigationDrawerItems.copy((2046 & 1) != 0 ? navigationDrawerItems.proxy : false, (2046 & 2) != 0 ? navigationDrawerItems.profile : false, (2046 & 4) != 0 ? navigationDrawerItems.changeStatus : false, (2046 & 8) != 0 ? navigationDrawerItems.wallet : false, (2046 & 16) != 0 ? navigationDrawerItems.newGroup : !navigationDrawerItems.getNewGroup(), (2046 & 32) != 0 ? navigationDrawerItems.contacts : false, (2046 & 64) != 0 ? navigationDrawerItems.calls : false, (2046 & 128) != 0 ? navigationDrawerItems.savedMessages : false, (2046 & 256) != 0 ? navigationDrawerItems.inviteFriends : false, (2046 & 512) != 0 ? navigationDrawerItems.telegramFeatures : false, (2046 & 1024) != 0 ? navigationDrawerItems.wall : false));
        } else if (numValueOf != null && numValueOf.intValue() == 6) {
            DahlGeneralSettings.setNavigationDrawerItems(navigationDrawerItems.copy((2046 & 1) != 0 ? navigationDrawerItems.proxy : false, (2046 & 2) != 0 ? navigationDrawerItems.profile : false, (2046 & 4) != 0 ? navigationDrawerItems.changeStatus : false, (2046 & 8) != 0 ? navigationDrawerItems.wallet : false, (2046 & 16) != 0 ? navigationDrawerItems.newGroup : false, (2046 & 32) != 0 ? navigationDrawerItems.contacts : !navigationDrawerItems.getContacts(), (2046 & 64) != 0 ? navigationDrawerItems.calls : false, (2046 & 128) != 0 ? navigationDrawerItems.savedMessages : false, (2046 & 256) != 0 ? navigationDrawerItems.inviteFriends : false, (2046 & 512) != 0 ? navigationDrawerItems.telegramFeatures : false, (2046 & 1024) != 0 ? navigationDrawerItems.wall : false));
        } else if (numValueOf != null && numValueOf.intValue() == 10) {
            DahlGeneralSettings.setNavigationDrawerItems(navigationDrawerItems.copy((2046 & 1) != 0 ? navigationDrawerItems.proxy : false, (2046 & 2) != 0 ? navigationDrawerItems.profile : false, (2046 & 4) != 0 ? navigationDrawerItems.changeStatus : false, (2046 & 8) != 0 ? navigationDrawerItems.wallet : false, (2046 & 16) != 0 ? navigationDrawerItems.newGroup : false, (2046 & 32) != 0 ? navigationDrawerItems.contacts : false, (2046 & 64) != 0 ? navigationDrawerItems.calls : !navigationDrawerItems.getCalls(), (2046 & 128) != 0 ? navigationDrawerItems.savedMessages : false, (2046 & 256) != 0 ? navigationDrawerItems.inviteFriends : false, (2046 & 512) != 0 ? navigationDrawerItems.telegramFeatures : false, (2046 & 1024) != 0 ? navigationDrawerItems.wall : false));
        } else if (numValueOf != null && numValueOf.intValue() == 11) {
            DahlGeneralSettings.setNavigationDrawerItems(navigationDrawerItems.copy((2046 & 1) != 0 ? navigationDrawerItems.proxy : false, (2046 & 2) != 0 ? navigationDrawerItems.profile : false, (2046 & 4) != 0 ? navigationDrawerItems.changeStatus : false, (2046 & 8) != 0 ? navigationDrawerItems.wallet : false, (2046 & 16) != 0 ? navigationDrawerItems.newGroup : false, (2046 & 32) != 0 ? navigationDrawerItems.contacts : false, (2046 & 64) != 0 ? navigationDrawerItems.calls : false, (2046 & 128) != 0 ? navigationDrawerItems.savedMessages : !navigationDrawerItems.getSavedMessages(), (2046 & 256) != 0 ? navigationDrawerItems.inviteFriends : false, (2046 & 512) != 0 ? navigationDrawerItems.telegramFeatures : false, (2046 & 1024) != 0 ? navigationDrawerItems.wall : false));
        } else if (numValueOf != null && numValueOf.intValue() == 13) {
            DahlGeneralSettings.setNavigationDrawerItems(navigationDrawerItems.copy((2046 & 1) != 0 ? navigationDrawerItems.proxy : false, (2046 & 2) != 0 ? navigationDrawerItems.profile : false, (2046 & 4) != 0 ? navigationDrawerItems.changeStatus : false, (2046 & 8) != 0 ? navigationDrawerItems.wallet : false, (2046 & 16) != 0 ? navigationDrawerItems.newGroup : false, (2046 & 32) != 0 ? navigationDrawerItems.contacts : false, (2046 & 64) != 0 ? navigationDrawerItems.calls : false, (2046 & 128) != 0 ? navigationDrawerItems.savedMessages : false, (2046 & 256) != 0 ? navigationDrawerItems.inviteFriends : false, (2046 & 512) != 0 ? navigationDrawerItems.telegramFeatures : !navigationDrawerItems.getTelegramFeatures(), (2046 & 1024) != 0 ? navigationDrawerItems.wall : false));
        } else if (numValueOf != null && numValueOf.intValue() == -1) {
            DahlGeneralSettings.setNavigationDrawerItems(navigationDrawerItems.copy((2046 & 1) != 0 ? navigationDrawerItems.proxy : false, (2046 & 2) != 0 ? navigationDrawerItems.profile : false, (2046 & 4) != 0 ? navigationDrawerItems.changeStatus : false, (2046 & 8) != 0 ? navigationDrawerItems.wallet : !navigationDrawerItems.getWallet(), (2046 & 16) != 0 ? navigationDrawerItems.newGroup : false, (2046 & 32) != 0 ? navigationDrawerItems.contacts : false, (2046 & 64) != 0 ? navigationDrawerItems.calls : false, (2046 & 128) != 0 ? navigationDrawerItems.savedMessages : false, (2046 & 256) != 0 ? navigationDrawerItems.inviteFriends : false, (2046 & 512) != 0 ? navigationDrawerItems.telegramFeatures : false, (2046 & 1024) != 0 ? navigationDrawerItems.wall : false));
        } else if (numValueOf != null && numValueOf.intValue() == 95) {
            DahlGeneralSettings.setNavigationDrawerItems(navigationDrawerItems.copy((2046 & 1) != 0 ? navigationDrawerItems.proxy : false, (2046 & 2) != 0 ? navigationDrawerItems.profile : false, (2046 & 4) != 0 ? navigationDrawerItems.changeStatus : false, (2046 & 8) != 0 ? navigationDrawerItems.wallet : false, (2046 & 16) != 0 ? navigationDrawerItems.newGroup : false, (2046 & 32) != 0 ? navigationDrawerItems.contacts : false, (2046 & 64) != 0 ? navigationDrawerItems.calls : false, (2046 & 128) != 0 ? navigationDrawerItems.savedMessages : false, (2046 & 256) != 0 ? navigationDrawerItems.inviteFriends : false, (2046 & 512) != 0 ? navigationDrawerItems.telegramFeatures : false, (2046 & 1024) != 0 ? navigationDrawerItems.wall : !navigationDrawerItems.getWall()));
        }
        this.listView.adapter.update(true);
    }
}

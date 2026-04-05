package ru.dahl.messenger.settings;

import android.view.View;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.TextDetailSettingsCell;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import ru.dahl.messenger.remoteconfig.FeatureManager;

/* JADX INFO: compiled from: GeneralSettingsActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class GeneralSettingsActivity extends UniversalFragment {
    public static final int CONTEXT_MENU = 8;
    public static final Companion Companion = new Companion(null);
    public static final int HIDE_HELP = 1;
    public static final int MESSAGE_READ_STATUS = 4;
    public static final int NAVIGATION_DRAWER = 2;
    public static final int OFFLINE_MODE = 5;
    public static final int PREMIUM = 6;
    public static final int SHOW_PHONE_NUMBER = 3;
    public static final int WALL_SETTINGS = 7;

    @Override // org.telegram.ui.Components.UniversalFragment
    protected boolean onLongClick(UItem uItem, View view, int i, float f, float f2) {
        return false;
    }

    /* JADX INFO: compiled from: GeneralSettingsActivity.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected CharSequence getTitle() {
        String string = LocaleController.getString(R.string.General);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected void fillItems(ArrayList<UItem> arrayList, UniversalAdapter universalAdapter) {
        if (arrayList != null) {
            arrayList.add(UItem.asHeader(LocaleController.getString(R.string.TgSettingsMenu)));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asCheck(1, LocaleController.getString(R.string.HideHelpBlock)).setChecked(DahlGeneralSettings.isHiddenHelpBlock()));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asShadow(-3, null));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asHeader(LocaleController.getString(R.string.NavigationDrawer)));
        }
        UserConfig userConfig = UserConfig.getInstance(UserConfig.selectedAccount);
        boolean z = userConfig != null && userConfig.isPremium();
        TextDetailSettingsCell textDetailSettingsCell = new TextDetailSettingsCell(getContext());
        textDetailSettingsCell.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
        textDetailSettingsCell.setMultilineDetail(true);
        textDetailSettingsCell.setTextAndValue(LocaleController.getString(R.string.NavigationDrawerItems), DahlGeneralSettings.getNavigationDrawerItems().getInfoText(z), false);
        if (arrayList != null) {
            arrayList.add(UItem.asCustom(2, textDetailSettingsCell));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asShadow(-3, null));
        }
        if (FeatureManager.Companion.currentInstance().isWallEnabled()) {
            if (arrayList != null) {
                arrayList.add(UItem.asButton(7, R.drawable.home_outline_24, LocaleController.getString(R.string.WallSettings)));
            }
            if (arrayList != null) {
                arrayList.add(UItem.asShadow(-3, null));
            }
        }
        if (arrayList != null) {
            arrayList.add(UItem.asButton(8, R.drawable.square_split_3_horizontal_outline, LocaleController.getString(R.string.ContextMenu)));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asShadow(-3, null));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asButton(6, R.drawable.premium_outline_28, LocaleController.getString(R.string.PremiumFeatures)).noFilter());
        }
        if (arrayList != null) {
            arrayList.add(UItem.asShadow(LocaleController.getString(R.string.PremiumFeaturesInfo)));
        }
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected void onClick(UItem item, View view, int i, float f, float f2) {
        Intrinsics.checkNotNullParameter(item, "item");
        switch (item.id) {
            case 1:
                DahlGeneralSettings.setHiddenHelpBlock(!DahlGeneralSettings.isHiddenHelpBlock());
                break;
            case 2:
                presentFragment(new NavigationDrawerSettingsActivity());
                break;
            case 4:
                DahlGeneralSettings.setHideMessageReadStatus(!DahlGeneralSettings.getHideMessageReadStatus());
                break;
            case 5:
                DahlGeneralSettings.setOffline(!DahlGeneralSettings.isOffline());
                break;
            case 6:
                presentFragment(new PremiumSettingsActivity());
                break;
            case 7:
                presentFragment(new WallSettingsActivity());
                break;
            case 8:
                presentFragment(new ContextMenuActivity());
                break;
        }
        this.listView.adapter.update(true);
    }
}

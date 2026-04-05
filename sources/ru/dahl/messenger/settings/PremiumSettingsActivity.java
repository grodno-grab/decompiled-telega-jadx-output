package ru.dahl.messenger.settings;

import android.view.View;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account$toggleSponsoredMessages;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import ru.dahl.messenger.remoteconfig.FeatureManager;

/* JADX INFO: compiled from: PremiumSettingsActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class PremiumSettingsActivity extends UniversalFragment {
    public static final Companion Companion = new Companion(null);
    public static final int SWITCH_ANIMATED_AVATARS = 3;
    public static final int SWITCH_ANIMATED_PREMIUM_STICKERS = 6;
    public static final int SWITCH_ANIMATED_REACTIONS = 5;
    public static final int SWITCH_CUSTOM_WALLPAPERS_IN_CHANNELS = 4;
    public static final int SWITCH_HIDE = 1;
    public static final int SWITCH_HIDE_ADD_STORY = 8;
    public static final int SWITCH_HIDE_STORIES = 7;
    public static final int SWITCH_HIDE_STORIES_IN_ARCHIVE = 10;
    public static final int SWITCH_HIDE_VIEWED_STORIES = 9;
    public static final int SWITCH_SHOW_ADS = 11;
    public static final int SWITCH_STATUSES_ICONS = 2;

    @Override // org.telegram.ui.Components.UniversalFragment
    protected boolean onLongClick(UItem uItem, View view, int i, float f, float f2) {
        return false;
    }

    /* JADX INFO: compiled from: PremiumSettingsActivity.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected CharSequence getTitle() {
        String string = LocaleController.getString(R.string.PremiumFeatures);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected void fillItems(ArrayList<UItem> arrayList, UniversalAdapter universalAdapter) {
        if (arrayList != null) {
            arrayList.add(UItem.asHeader(LocaleController.getString(R.string.BlockPremium)));
        }
        boolean z = true;
        if (arrayList != null) {
            arrayList.add(UItem.asCheck(1, LocaleController.getString(R.string.HideFromSettings)).setChecked(DahlPremiumSettings.isHidePremium()));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asShadow(LocaleController.getString(R.string.HidePremiumInfo)));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asHeader(LocaleController.getString(R.string.General)));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asCheck(2, LocaleController.getString(R.string.StatusIcons), LocaleController.getString(R.string.StatusIconsInfo)).setChecked(DahlPremiumSettings.isEmojiStatus()));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asCheck(3, LocaleController.getString(R.string.AnimatedAvatars)).setChecked(DahlPremiumSettings.isAnimatedAvatars()));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asCheck(5, LocaleController.getString(R.string.AnimatedReactions)).setChecked(DahlPremiumSettings.isAnimatedReactions()));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asCheck(6, LocaleController.getString(R.string.AnimatedPremiumStickers)).setChecked(DahlPremiumSettings.isAnimatedStickers()));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asShadow(-3, LocaleController.getString(R.string.PremiumFeaturesEnableInfo)));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asHeader(LocaleController.getString(R.string.Stories)));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asCheck(7, LocaleController.getString(R.string.HideStories)).setChecked(DahlPremiumSettings.isHideStories()));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asCheck(10, LocaleController.getString(R.string.HideArchiveStories)).setChecked(DahlPremiumSettings.isHideStoriesInArchive()));
        }
        if (arrayList != null) {
            UItem enabled = UItem.asCheck(8, LocaleController.getString(R.string.HideAddStory)).setEnabled(!DahlPremiumSettings.isHideStories());
            if (!DahlPremiumSettings.getHideAddStory() && !DahlPremiumSettings.isHideStories()) {
                z = false;
            }
            arrayList.add(enabled.setChecked(z));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asCheck(9, LocaleController.getString(R.string.HideViewedStories)).setChecked(DahlPremiumSettings.getHideViewedStories()));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asShadow(-3, null));
        }
        if (FeatureManager.Companion.currentInstance().isAdsControlEnabled()) {
            if (arrayList != null) {
                arrayList.add(UItem.asHeader(LocaleController.getString(R.string.AdsInChannels)));
            }
            if (arrayList != null) {
                arrayList.add(UItem.asCheck(11, LocaleController.getString(R.string.ShowAds)).setChecked(DahlPremiumSettings.getShowAds()));
            }
            if (arrayList != null) {
                arrayList.add(UItem.asShadow(-3, LocaleController.getString(R.string.ExperimentalFeature)));
            }
        }
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected void onClick(UItem uItem, View view, int i, float f, float f2) {
        Integer numValueOf = uItem != null ? Integer.valueOf(uItem.id) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            DahlPremiumSettings.setHidePremium(!DahlPremiumSettings.isHidePremium());
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            DahlPremiumSettings.setEmojiStatus(!DahlPremiumSettings.isEmojiStatus());
        } else if (numValueOf != null && numValueOf.intValue() == 3) {
            DahlPremiumSettings.setAnimatedAvatars(!DahlPremiumSettings.isAnimatedAvatars());
        } else if (numValueOf != null && numValueOf.intValue() == 4) {
            DahlPremiumSettings.INSTANCE.setCustomChannelsWallpapers(!r1.getCustomChannelsWallpapers());
        } else if (numValueOf != null && numValueOf.intValue() == 5) {
            DahlPremiumSettings.setAnimatedReactions(!DahlPremiumSettings.isAnimatedReactions());
        } else if (numValueOf != null && numValueOf.intValue() == 6) {
            DahlPremiumSettings.setAnimatedStickers(!DahlPremiumSettings.isAnimatedStickers());
        } else if (numValueOf != null && numValueOf.intValue() == 7) {
            DahlPremiumSettings.setHideStories(!DahlPremiumSettings.isHideStories());
        } else if (numValueOf != null && numValueOf.intValue() == 8) {
            if (!DahlPremiumSettings.isHideStories()) {
                DahlPremiumSettings.setHideAddStory(!DahlPremiumSettings.getHideAddStory());
            }
        } else if (numValueOf != null && numValueOf.intValue() == 9) {
            DahlPremiumSettings.setHideViewedStories(!DahlPremiumSettings.getHideViewedStories());
        } else if (numValueOf != null && numValueOf.intValue() == 10) {
            DahlPremiumSettings.setHideStoriesInArchive(!DahlPremiumSettings.isHideStoriesInArchive());
        } else if (numValueOf != null && numValueOf.intValue() == 11) {
            toggleShowAds();
        }
        this.listView.adapter.update(true);
    }

    private final void toggleShowAds() {
        if (!getUserConfig().isPremium()) {
            DahlPremiumSettings.setShowAds(!DahlPremiumSettings.getShowAds());
            return;
        }
        TLRPC.UserFull userFull = getMessagesController().getUserFull(getUserConfig().getClientUserId());
        if (userFull == null) {
            return;
        }
        userFull.sponsored_enabled = !userFull.sponsored_enabled;
        TL_account$toggleSponsoredMessages tL_account$toggleSponsoredMessages = new TL_account$toggleSponsoredMessages();
        tL_account$toggleSponsoredMessages.enabled = userFull.sponsored_enabled;
        getConnectionsManager().sendRequest(tL_account$toggleSponsoredMessages, new RequestDelegate() { // from class: ru.dahl.messenger.settings.PremiumSettingsActivity$$ExternalSyntheticLambda0
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                PremiumSettingsActivity.toggleShowAds$lambda$1(this.f$0, tLObject, tL_error);
            }
        });
        getMessagesStorage().updateUserInfo(userFull, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toggleShowAds$lambda$1(final PremiumSettingsActivity premiumSettingsActivity, final TLObject tLObject, final TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: ru.dahl.messenger.settings.PremiumSettingsActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                PremiumSettingsActivity.toggleShowAds$lambda$1$lambda$0(tL_error, tLObject, premiumSettingsActivity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toggleShowAds$lambda$1$lambda$0(TLRPC.TL_error tL_error, TLObject tLObject, PremiumSettingsActivity premiumSettingsActivity) {
        if (tL_error != null) {
            BulletinFactory.showError(tL_error);
            return;
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            DahlPremiumSettings.setShowAds(true);
        } else if (tLObject instanceof TLRPC.TL_boolFalse) {
            DahlPremiumSettings.setShowAds(false);
        } else {
            BulletinFactory.of(premiumSettingsActivity).createErrorBulletin(LocaleController.getString(R.string.UnknownError)).show();
        }
    }
}

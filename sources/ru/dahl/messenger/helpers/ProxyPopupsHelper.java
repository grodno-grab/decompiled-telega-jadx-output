package ru.dahl.messenger.helpers;

import android.content.Context;
import android.text.Layout;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import io.github.aakira.napier.Napier;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.TextHelper;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.Stories.recorder.HintView2;
import ru.dahl.messenger.DahlInitializer;
import ru.dahl.messenger.proxy.ProxyRepository;
import ru.dahl.messenger.remoteconfig.FeatureManager;
import ru.dahl.messenger.settings.DahlSettings;
import ru.dahl.messenger.utils.DahlUtils;

/* JADX INFO: compiled from: ProxyPopupsHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ProxyPopupsHelper {
    public static final ProxyPopupsHelper INSTANCE = new ProxyPopupsHelper();
    private static boolean bulletinShown;
    private static boolean vpnBulletInShown;

    private ProxyPopupsHelper() {
    }

    public static final void showHint(FrameLayout parentLayout, FrameLayout bulletinContainer, Theme.ResourcesProvider resourcesProvider, View anchor, String tag, int i) {
        Intrinsics.checkNotNullParameter(parentLayout, "parentLayout");
        Intrinsics.checkNotNullParameter(bulletinContainer, "bulletinContainer");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (ConnectionsManager.getInstance(UserConfig.selectedAccount).isTelegaMode()) {
            return;
        }
        showHint(parentLayout, bulletinContainer, resourcesProvider, anchor, tag, i, null, null);
    }

    public static final void showHint(final FrameLayout parentLayout, FrameLayout bulletinContainer, Theme.ResourcesProvider resourcesProvider, final View anchor, String tag, final int i, final Function1 function1, final Function0 function0) {
        Intrinsics.checkNotNullParameter(parentLayout, "parentLayout");
        Intrinsics.checkNotNullParameter(bulletinContainer, "bulletinContainer");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(tag, "tag");
        final String str = "dahl_proxy_hint_shown_" + tag;
        boolean zIsTelegaMode = ConnectionsManager.getInstance(UserConfig.selectedAccount).isTelegaMode();
        boolean z = false;
        if (FeatureManager.Companion.currentInstance().isNoVPNModeEnabled() && DahlSettings.INSTANCE.getBoolean(str, false)) {
            z = true;
        }
        LaunchActivity launchActivity = LaunchActivity.instance;
        if (launchActivity == null) {
            return;
        }
        final HintView2 bgColor = new HintView2(launchActivity, 1).setMultilineText(true).setTextAlign(Layout.Alignment.ALIGN_NORMAL).setDuration(5000L).setHideByTouch(true).useScale(true).setRounding(12.0f).setBgColor(Theme.getColor(Theme.key_undo_background));
        bgColor.setOnHiddenListener(new Runnable() { // from class: ru.dahl.messenger.helpers.ProxyPopupsHelper$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ProxyPopupsHelper.showHint$lambda$0(parentLayout, bgColor, function0);
            }
        });
        bgColor.setText(AndroidUtilities.replaceTags(LocaleController.getString(R.string.DahlProxyHint)));
        parentLayout.addView(bgColor, LayoutHelper.createFrame(-2, 60.0f, 55, 0.0f, 0.0f, 13.0f, 0.0f));
        if (Intrinsics.areEqual(tag, "LoginActivity") && DahlInitializer.INSTANCE.getBridge().isVpnEnabled() && !vpnBulletInShown) {
            vpnBulletInShown = true;
            final boolean z2 = z;
            BulletinFactory.of(bulletinContainer, resourcesProvider).createSimpleDarkBulletin(R.raw.hexagonal_info, LocaleController.getString(R.string.TurnOffVpn), LocaleController.getString(R.string.TurnOffVpnInfo)).setDuration(5000).setOnHideListener(new Runnable() { // from class: ru.dahl.messenger.helpers.ProxyPopupsHelper$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyPopupsHelper.showHint$lambda$2(z2, str, anchor, bgColor, i, parentLayout, function1);
                }
            }).show();
            return;
        }
        if (zIsTelegaMode || z) {
            return;
        }
        DahlSettings.INSTANCE.putBoolean(str, true);
        anchor.postDelayed(new Runnable() { // from class: ru.dahl.messenger.helpers.ProxyPopupsHelper$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                ProxyPopupsHelper.showHint$lambda$3(anchor, parentLayout, bgColor, i, function1);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showHint$lambda$0(FrameLayout frameLayout, HintView2 hintView2, Function0 function0) {
        frameLayout.removeView(hintView2);
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showHint$lambda$2(boolean z, String str, final View view, final HintView2 hintView2, final int i, final FrameLayout frameLayout, final Function1 function1) {
        if (!ConnectionsManager.getInstance(UserConfig.selectedAccount).isTelegaMode() && z) {
            DahlSettings.INSTANCE.putBoolean(str, true);
            view.post(new Runnable() { // from class: ru.dahl.messenger.helpers.ProxyPopupsHelper$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ProxyPopupsHelper.showHint$lambda$2$lambda$1(view, hintView2, i, frameLayout, function1);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showHint$lambda$2$lambda$1(View view, HintView2 hintView2, int i, FrameLayout frameLayout, Function1 function1) {
        view.getLocationInWindow(new int[2]);
        hintView2.setTranslationY((r0[1] - hintView2.getTop()) + AndroidUtilities.dp(i + 32.0f));
        hintView2.setJointPx(1.0f, ((r0[0] + (view.getWidth() / 2.0f)) - frameLayout.getWidth()) + AndroidUtilities.dp(13.0f));
        hintView2.show();
        if (function1 != null) {
            Intrinsics.checkNotNull(hintView2);
            function1.invoke(hintView2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showHint$lambda$3(View view, FrameLayout frameLayout, HintView2 hintView2, int i, Function1 function1) {
        if (ConnectionsManager.getInstance(UserConfig.selectedAccount).isTelegaMode()) {
            return;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationInWindow(iArr);
        frameLayout.getLocationInWindow(iArr2);
        int i2 = iArr[0] - iArr2[0];
        hintView2.setTranslationY(((iArr[1] - iArr2[1]) - hintView2.getTop()) + AndroidUtilities.dp(i + 32.0f));
        hintView2.setJointPx(1.0f, ((i2 + (view.getWidth() / 2.0f)) - frameLayout.getWidth()) + AndroidUtilities.dp(13.0f));
        hintView2.show();
        if (function1 != null) {
            Intrinsics.checkNotNull(hintView2);
            function1.invoke(hintView2);
        }
    }

    public static final void showBottomSheet(BaseFragment fragment, Theme.ResourcesProvider resourcesProvider) {
        Context context;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (ConnectionsManager.getInstance(UserConfig.selectedAccount).isTelegaMode() || !FeatureManager.Companion.currentInstance().isNoVPNModeEnabled() || (context = fragment.getContext()) == null) {
            return;
        }
        DahlSettings dahlSettings = DahlSettings.INSTANCE;
        if (dahlSettings.getBoolean("dahl_proxy_bottom_sheet_shown_" + UserConfig.selectedAccount, false)) {
            showUnableConnectBulletin(fragment);
            return;
        }
        dahlSettings.putBoolean("dahl_proxy_bottom_sheet_shown_" + UserConfig.selectedAccount, true);
        BottomSheet.Builder builder = new BottomSheet.Builder(context, false, resourcesProvider);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, 0, 0, AndroidUtilities.dp(16.0f));
        ImageButton imageButton = new ImageButton(context);
        imageButton.setBackground(null);
        if (Theme.isCurrentThemeDark()) {
            imageButton.setImageResource(R.drawable.close_fill_24_grey);
        } else {
            imageButton.setImageResource(R.drawable.close_fill_24_bright);
        }
        linearLayout.addView(imageButton, LayoutHelper.createLinear(24, 24, 8388613, 16, 16, 16, 0));
        AppCompatImageView appCompatImageView = new AppCompatImageView(context);
        appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        linearLayout.addView(appCompatImageView, LayoutHelper.createLinear(-1, 212, 1, 0, 16, 0, 0));
        int i = Theme.key_windowBackgroundWhiteBlackText;
        TextView textViewMakeTextView = TextHelper.makeTextView(context, 22.0f, i, true, resourcesProvider);
        textViewMakeTextView.setText(LocaleController.getString(R.string.DahlUnstableConnection));
        textViewMakeTextView.setGravity(17);
        linearLayout.addView(textViewMakeTextView, LayoutHelper.createLinear(-1, -2, 1, 12, 28, 12, 0));
        TextView textViewMakeTextView2 = TextHelper.makeTextView(context, 14.0f, i, false, resourcesProvider);
        textViewMakeTextView2.setText(LocaleController.getString(R.string.DahlUnstableConnectionInfo));
        textViewMakeTextView2.setGravity(17);
        linearLayout.addView(textViewMakeTextView2, LayoutHelper.createLinear(-1, -2, 1, 12, 4, 12, 0));
        Button button = new Button(context);
        button.setText(LocaleController.getString(R.string.DahlEnableVPNFreeMode));
        button.setPadding(AndroidUtilities.dp(34.0f), 0, AndroidUtilities.dp(34.0f), 0);
        button.setGravity(17);
        button.setTextSize(1, 16.0f);
        button.setTypeface(AndroidUtilities.bold());
        button.setAllCaps(false);
        button.setTextColor(Theme.getColor(Theme.key_featuredStickers_buttonText));
        int iDp = AndroidUtilities.dp(6.0f);
        int i2 = Theme.key_dialogButton;
        button.setBackgroundDrawable(Theme.createSimpleSelectorRoundRectDrawable(iDp, Theme.getColor(i2), Theme.getColor(Theme.key_featuredStickers_addButtonPressed)));
        linearLayout.addView(button, LayoutHelper.createLinear(-1, 48, 16.0f, 32.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setText(LocaleController.getString(R.string.DahlGotToSettings));
        textView.setPadding(AndroidUtilities.dp(34.0f), AndroidUtilities.dp(12.0f), AndroidUtilities.dp(34.0f), 0);
        textView.setGravity(17);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(AndroidUtilities.bold());
        textView.setTextColor(Theme.getColor(i2));
        linearLayout.addView(textView, LayoutHelper.createLinear(-1, 48, 16.0f, 10.0f, 16.0f, 0.0f));
        builder.setCustomView(linearLayout);
        final BottomSheet bottomSheetCreate = builder.create();
        Intrinsics.checkNotNullExpressionValue(bottomSheetCreate, "create(...)");
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.helpers.ProxyPopupsHelper$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bottomSheetCreate.lambda$new$0();
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.helpers.ProxyPopupsHelper$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProxyPopupsHelper.showBottomSheet$lambda$5(bottomSheetCreate, view);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.helpers.ProxyPopupsHelper$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProxyPopupsHelper.showBottomSheet$lambda$6(bottomSheetCreate, view);
            }
        });
        try {
            RequestBuilder requestBuilderLoad = Glide.with(context).load(context.getString(R.string.ProxyGifIntroLink));
            int i3 = R.drawable.telega_proxy_intro_placeholder;
            ((RequestBuilder) ((RequestBuilder) requestBuilderLoad.placeholder(i3)).error(i3)).into(appCompatImageView);
            bottomSheetCreate.show();
        } catch (Exception e) {
            Napier napier = Napier.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            Napier.e$default(napier, message, e, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showBottomSheet$lambda$5(BottomSheet bottomSheet, View view) {
        bulletinShown = false;
        ProxyRepository.setProxyEnabled(true);
        NotificationCenter.getGlobalInstance().lambda$postNotificationNameOnUIThread$1(NotificationCenter.proxySettingsChanged, new Object[0]);
        LaunchActivity launchActivity = LaunchActivity.instance;
        if (launchActivity != null) {
            launchActivity.startConnectionCheck();
        }
        bottomSheet.lambda$new$0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showBottomSheet$lambda$6(BottomSheet bottomSheet, View view) {
        LaunchActivity launchActivity = LaunchActivity.instance;
        if (launchActivity != null) {
            launchActivity.lambda$runLinkRequest$107(new ProxyListActivity(Boolean.TRUE));
        }
        bottomSheet.lambda$new$0();
    }

    private static final void showUnableConnectBulletin(BaseFragment baseFragment) {
        if (bulletinShown || !ProxyRepository.isProxyEnabled() || ConnectionsManager.getInstance(UserConfig.selectedAccount).getConnectionState() == 3) {
            return;
        }
        try {
            bulletinShown = true;
            BulletinFactory bulletinFactoryOf = BulletinFactory.of(baseFragment);
            int i = R.raw.hexagonal_info;
            Context context = baseFragment.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Locale currentLocale = LocaleController.getInstance().getCurrentLocale();
            Intrinsics.checkNotNullExpressionValue(currentLocale, "getCurrentLocale(...)");
            bulletinFactoryOf.createSimpleBulletinDetailWithIconSize(i, DahlUtils.getLocalizedResources(context, currentLocale).getText(R.string.DahlUnableConnect), 28).setDuration(5000).show();
        } catch (Exception e) {
            Napier napier = Napier.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            Napier.e$default(napier, message, e, null, 4, null);
        }
    }
}

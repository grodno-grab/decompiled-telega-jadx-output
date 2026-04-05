package ru.dahl.messenger.helpers;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.text.Html;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.VoIPFragment;
import ru.dahl.messenger.remoteconfig.FeatureManager;
import ru.dahl.messenger.settings.DahlProxySettings;
import ru.dahl.messenger.settings.DahlSettings;
import ru.dahl.messenger.utils.DahlUtils;

/* JADX INFO: compiled from: CallsPopupsHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallsPopupsHelper {
    public static final CallsPopupsHelper INSTANCE = new CallsPopupsHelper();
    private static Dialog callDialog;
    private static boolean showP2PCallsEnabledBulletin;
    private static boolean showStableCallsEnabledBulletin;

    public static /* synthetic */ void getCallDialog$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEnableP2pCallAlert$lambda$11(AlertDialog alertDialog, int i) {
    }

    private CallsPopupsHelper() {
    }

    public static final Dialog getCallDialog() {
        return callDialog;
    }

    public final boolean isP2PEnabled() {
        ArrayList<TLRPC.PrivacyRule> privacyRules = AccountInstance.getInstance(UserConfig.selectedAccount).getContactsController().getPrivacyRules(3);
        if (privacyRules == null || privacyRules.isEmpty()) {
            return false;
        }
        Iterator<TLRPC.PrivacyRule> it = privacyRules.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        boolean z = false;
        while (true) {
            boolean z2 = true;
            while (it.hasNext()) {
                TLRPC.PrivacyRule next = it.next();
                if (!(next instanceof TLRPC.TL_privacyValueAllowUsers) && !(next instanceof TLRPC.TL_privacyValueDisallowUsers)) {
                    if (next instanceof TLRPC.TL_privacyValueAllowAll) {
                        break;
                    }
                    if ((next instanceof TLRPC.TL_privacyValueDisallowAll) && !z) {
                        z2 = false;
                    } else if (next instanceof TLRPC.TL_privacyValueAllowContacts) {
                        z2 = true;
                        z = true;
                    }
                }
            }
            return z2;
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public static final void showEnableStableCallAlertPostAuth() {
        final Dialog dialogShowAlertDialog;
        if (FeatureManager.Companion.currentInstance().isStableCallsEnabled()) {
            if (DahlProxySettings.isStableCallsEnabled()) {
                if (INSTANCE.isP2PEnabled()) {
                    return;
                }
                showEnableP2PCallsAlertPostAuth();
                return;
            }
            BaseFragment safeLastFragment = LaunchActivity.getSafeLastFragment();
            final DialogsActivity dialogsActivity = safeLastFragment instanceof DialogsActivity ? (DialogsActivity) safeLastFragment : null;
            if (dialogsActivity == null) {
                return;
            }
            AlertDialog.Builder positiveButton = new AlertDialog.Builder(dialogsActivity.getContext()).setTitle(LocaleController.getString(R.string.TelegaMakeCallsStable)).setMessage(LocaleController.getString(R.string.TelegaMakeCallsStableInfo)).setNegativeButton(LocaleController.getString(R.string.TelegaNotNow), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.helpers.CallsPopupsHelper$$ExternalSyntheticLambda4
                @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
                public final void onClick(AlertDialog alertDialog, int i) {
                    CallsPopupsHelper.showEnableStableCallAlertPostAuth$lambda$0(dialogsActivity, alertDialog, i);
                }
            }).setPositiveButton(LocaleController.getString(R.string.Enable), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.helpers.CallsPopupsHelper$$ExternalSyntheticLambda5
                @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
                public final void onClick(AlertDialog alertDialog, int i) {
                    CallsPopupsHelper.showEnableStableCallAlertPostAuth$lambda$1(dialogsActivity, alertDialog, i);
                }
            });
            LaunchActivity launchActivity = LaunchActivity.instance;
            if (launchActivity == null || (dialogShowAlertDialog = launchActivity.showAlertDialog(positiveButton)) == null) {
                return;
            }
            Window window = dialogShowAlertDialog.getWindow();
            final View decorView = window != null ? window.getDecorView() : null;
            if (decorView != null) {
                decorView.setOnTouchListener(new View.OnTouchListener() { // from class: ru.dahl.messenger.helpers.CallsPopupsHelper$$ExternalSyntheticLambda6
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        return CallsPopupsHelper.showEnableStableCallAlertPostAuth$lambda$3$lambda$2(decorView, dialogShowAlertDialog, dialogsActivity, view, motionEvent);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEnableStableCallAlertPostAuth$lambda$0(DialogsActivity dialogsActivity, AlertDialog alertDialog, int i) {
        CallsPopupsHelper callsPopupsHelper = INSTANCE;
        BulletinFactory bulletinFactoryOf = BulletinFactory.of(dialogsActivity);
        Intrinsics.checkNotNullExpressionValue(bulletinFactoryOf, "of(...)");
        callsPopupsHelper.showStableCallsToast(bulletinFactoryOf, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEnableStableCallAlertPostAuth$lambda$1(DialogsActivity dialogsActivity, AlertDialog alertDialog, int i) {
        DahlProxySettings.setStableCallsEnabled(true);
        CallsPopupsHelper callsPopupsHelper = INSTANCE;
        if (!callsPopupsHelper.isP2PEnabled()) {
            DahlUtils.enableP2PCalls(UserConfig.selectedAccount);
        }
        BulletinFactory bulletinFactoryOf = BulletinFactory.of(dialogsActivity);
        Intrinsics.checkNotNullExpressionValue(bulletinFactoryOf, "of(...)");
        callsPopupsHelper.showStableCallsToast(bulletinFactoryOf, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showEnableStableCallAlertPostAuth$lambda$3$lambda$2(View view, Dialog dialog, DialogsActivity dialogsActivity, View view2, MotionEvent motionEvent) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            return false;
        }
        dialog.dismiss();
        CallsPopupsHelper callsPopupsHelper = INSTANCE;
        BulletinFactory bulletinFactoryOf = BulletinFactory.of(dialogsActivity);
        Intrinsics.checkNotNullExpressionValue(bulletinFactoryOf, "of(...)");
        callsPopupsHelper.showStableCallsToast(bulletinFactoryOf, false);
        return true;
    }

    public static final void showEnableStableCallAlert(final BaseFragment fragment, final Function0 onDismiss) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        if (!FeatureManager.Companion.currentInstance().isStableCallsEnabled()) {
            onDismiss.invoke();
            return;
        }
        if (DahlProxySettings.isStableCallsEnabled()) {
            if (!INSTANCE.isP2PEnabled()) {
                showEnableP2pCallAlert(fragment, onDismiss);
                return;
            } else {
                onDismiss.invoke();
                callDialog = null;
                return;
            }
        }
        DahlSettings dahlSettings = DahlSettings.INSTANCE;
        int i = dahlSettings.getInt("stable_calls_alert_shows_count_" + UserConfig.selectedAccount, 0);
        if (i >= 2) {
            onDismiss.invoke();
            callDialog = null;
            return;
        }
        dahlSettings.putInt("stable_calls_alert_shows_count_" + UserConfig.selectedAccount, i + 1);
        callDialog = fragment.showDialog(new AlertDialog.Builder(fragment.getContext()).setTitle(LocaleController.getString(R.string.TelegaMakeCallsStable)).setMessage(LocaleController.getString(R.string.TelegaMakeCallsStableInfo)).setNegativeButton(LocaleController.getString(R.string.TelegaNotNow), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.helpers.CallsPopupsHelper$$ExternalSyntheticLambda7
            @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
            public final void onClick(AlertDialog alertDialog, int i2) {
                CallsPopupsHelper.showEnableStableCallAlert$lambda$4(fragment, alertDialog, i2);
            }
        }).setPositiveButton(LocaleController.getString(R.string.Enable), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.helpers.CallsPopupsHelper$$ExternalSyntheticLambda8
            @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
            public final void onClick(AlertDialog alertDialog, int i2) {
                CallsPopupsHelper.showEnableStableCallAlert$lambda$5(alertDialog, i2);
            }
        }).show(), new DialogInterface.OnDismissListener() { // from class: ru.dahl.messenger.helpers.CallsPopupsHelper$$ExternalSyntheticLambda9
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                CallsPopupsHelper.showEnableStableCallAlert$lambda$6(onDismiss, dialogInterface);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEnableStableCallAlert$lambda$4(BaseFragment baseFragment, AlertDialog alertDialog, int i) {
        CallsPopupsHelper callsPopupsHelper = INSTANCE;
        BulletinFactory bulletinFactoryOf = BulletinFactory.of(baseFragment);
        Intrinsics.checkNotNullExpressionValue(bulletinFactoryOf, "of(...)");
        callsPopupsHelper.showStableCallsToast(bulletinFactoryOf, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEnableStableCallAlert$lambda$5(AlertDialog alertDialog, int i) {
        DahlProxySettings.setStableCallsEnabled(true);
        if (!INSTANCE.isP2PEnabled()) {
            DahlUtils.enableP2PCalls(UserConfig.selectedAccount);
        }
        showStableCallsEnabledBulletin = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEnableStableCallAlert$lambda$6(Function0 function0, DialogInterface dialogInterface) {
        function0.invoke();
        callDialog = null;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public static final void showEnableP2PCallsAlertPostAuth() {
        final Dialog dialogShowAlertDialog;
        if (FeatureManager.Companion.currentInstance().isStableCallsEnabled() && !INSTANCE.isP2PEnabled()) {
            BaseFragment safeLastFragment = LaunchActivity.getSafeLastFragment();
            final DialogsActivity dialogsActivity = safeLastFragment instanceof DialogsActivity ? (DialogsActivity) safeLastFragment : null;
            if (dialogsActivity == null) {
                return;
            }
            AlertDialog.Builder positiveButton = new AlertDialog.Builder(dialogsActivity.getContext()).setTitle(LocaleController.getString(R.string.TelegaImproveCallsP2P)).setMessage(LocaleController.getString(R.string.TelegaImproveCallsP2PInfo)).setNegativeButton(LocaleController.getString(R.string.TelegaNotNow), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.helpers.CallsPopupsHelper$$ExternalSyntheticLambda10
                @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
                public final void onClick(AlertDialog alertDialog, int i) {
                    CallsPopupsHelper.showEnableP2PCallsAlertPostAuth$lambda$7(dialogsActivity, alertDialog, i);
                }
            }).setPositiveButton(LocaleController.getString(R.string.Enable), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.helpers.CallsPopupsHelper$$ExternalSyntheticLambda11
                @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
                public final void onClick(AlertDialog alertDialog, int i) {
                    CallsPopupsHelper.showEnableP2PCallsAlertPostAuth$lambda$8(dialogsActivity, alertDialog, i);
                }
            });
            LaunchActivity launchActivity = LaunchActivity.instance;
            if (launchActivity == null || (dialogShowAlertDialog = launchActivity.showAlertDialog(positiveButton)) == null) {
                return;
            }
            Window window = dialogShowAlertDialog.getWindow();
            final View decorView = window != null ? window.getDecorView() : null;
            if (decorView != null) {
                decorView.setOnTouchListener(new View.OnTouchListener() { // from class: ru.dahl.messenger.helpers.CallsPopupsHelper$$ExternalSyntheticLambda12
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        return CallsPopupsHelper.showEnableP2PCallsAlertPostAuth$lambda$10$lambda$9(decorView, dialogShowAlertDialog, dialogsActivity, view, motionEvent);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEnableP2PCallsAlertPostAuth$lambda$7(DialogsActivity dialogsActivity, AlertDialog alertDialog, int i) {
        CallsPopupsHelper callsPopupsHelper = INSTANCE;
        BulletinFactory bulletinFactoryOf = BulletinFactory.of(dialogsActivity);
        Intrinsics.checkNotNullExpressionValue(bulletinFactoryOf, "of(...)");
        callsPopupsHelper.showP2PCallsToast(bulletinFactoryOf, null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEnableP2PCallsAlertPostAuth$lambda$8(DialogsActivity dialogsActivity, AlertDialog alertDialog, int i) {
        DahlUtils.enableP2PCalls(UserConfig.selectedAccount);
        CallsPopupsHelper callsPopupsHelper = INSTANCE;
        BulletinFactory bulletinFactoryOf = BulletinFactory.of(dialogsActivity);
        Intrinsics.checkNotNullExpressionValue(bulletinFactoryOf, "of(...)");
        callsPopupsHelper.showP2PCallsToast(bulletinFactoryOf, null, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showEnableP2PCallsAlertPostAuth$lambda$10$lambda$9(View view, Dialog dialog, DialogsActivity dialogsActivity, View view2, MotionEvent motionEvent) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            return false;
        }
        dialog.dismiss();
        CallsPopupsHelper callsPopupsHelper = INSTANCE;
        BulletinFactory bulletinFactoryOf = BulletinFactory.of(dialogsActivity);
        Intrinsics.checkNotNullExpressionValue(bulletinFactoryOf, "of(...)");
        callsPopupsHelper.showP2PCallsToast(bulletinFactoryOf, null, false);
        return true;
    }

    private static final void showEnableP2pCallAlert(BaseFragment baseFragment, final Function0 function0) {
        if (INSTANCE.isP2PEnabled()) {
            function0.invoke();
            callDialog = null;
            return;
        }
        DahlSettings dahlSettings = DahlSettings.INSTANCE;
        int i = dahlSettings.getInt("p2p_calls_alert_shows_count_" + UserConfig.selectedAccount, 0);
        if (i >= 2) {
            function0.invoke();
            callDialog = null;
            return;
        }
        dahlSettings.putInt("p2p_calls_alert_shows_count_" + UserConfig.selectedAccount, i + 1);
        callDialog = baseFragment.showDialog(new AlertDialog.Builder(baseFragment.getContext()).setTitle(LocaleController.getString(R.string.TelegaImproveCallsP2P)).setMessage(LocaleController.getString(R.string.TelegaImproveCallsP2PInfo)).setNegativeButton(LocaleController.getString(R.string.TelegaNotNow), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.helpers.CallsPopupsHelper$$ExternalSyntheticLambda0
            @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
            public final void onClick(AlertDialog alertDialog, int i2) {
                CallsPopupsHelper.showEnableP2pCallAlert$lambda$11(alertDialog, i2);
            }
        }).setPositiveButton(LocaleController.getString(R.string.Enable), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.helpers.CallsPopupsHelper$$ExternalSyntheticLambda1
            @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
            public final void onClick(AlertDialog alertDialog, int i2) {
                CallsPopupsHelper.showEnableP2pCallAlert$lambda$12(alertDialog, i2);
            }
        }).show(), new DialogInterface.OnDismissListener() { // from class: ru.dahl.messenger.helpers.CallsPopupsHelper$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                CallsPopupsHelper.showEnableP2pCallAlert$lambda$13(function0, dialogInterface);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEnableP2pCallAlert$lambda$12(AlertDialog alertDialog, int i) {
        DahlUtils.enableP2PCalls(UserConfig.selectedAccount);
        showP2PCallsEnabledBulletin = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEnableP2pCallAlert$lambda$13(Function0 function0, DialogInterface dialogInterface) {
        function0.invoke();
        callDialog = null;
    }

    public static final void showBulletinOnCallStart(BulletinFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        if (FeatureManager.Companion.currentInstance().isStableCallsEnabled()) {
            CallsPopupsHelper callsPopupsHelper = INSTANCE;
            boolean zIsP2PEnabled = callsPopupsHelper.isP2PEnabled();
            boolean z = showP2PCallsEnabledBulletin;
            if (z && showStableCallsEnabledBulletin) {
                callsPopupsHelper.showP2PCallsToast(factory, Boolean.TRUE, true);
            } else if (showStableCallsEnabledBulletin) {
                if (!zIsP2PEnabled) {
                    callsPopupsHelper.showP2PCallsToast(factory, Boolean.TRUE, false);
                } else {
                    callsPopupsHelper.showStableCallsToast(factory, true);
                }
            } else if (z) {
                callsPopupsHelper.showP2PCallsToast(factory, null, true);
            } else if (!DahlProxySettings.isStableCallsEnabled()) {
                callsPopupsHelper.showStableCallsToast(factory, false);
            }
            showP2PCallsEnabledBulletin = false;
            showStableCallsEnabledBulletin = false;
        }
    }

    private final void showStableCallsToast(BulletinFactory bulletinFactory, boolean z) {
        Bulletin bulletinCreateSimpleBulletinDetail;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("#%06X", Arrays.copyOf(new Object[]{8095427}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String string = LocaleController.getString(R.string.ConnectionSettings);
        if (z) {
            bulletinCreateSimpleBulletinDetail = bulletinFactory.createSimpleBulletin(R.raw.done, LocaleController.getString(R.string.TelegaStableCallsEnabled), Html.fromHtml(LocaleController.formatString(R.string.TelegaStableCallsEnabledInfo, str, string)));
        } else {
            bulletinCreateSimpleBulletinDetail = bulletinFactory.createSimpleBulletinDetail(ContextCompat.getDrawable(bulletinFactory.getContext(), R.drawable.circle_call_28), Html.fromHtml(LocaleController.formatString(R.string.TelegaStableCallsEnablingHint, str, string)), true);
        }
        bulletinCreateSimpleBulletinDetail.setDuration(5000).setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.helpers.CallsPopupsHelper$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CallsPopupsHelper.showStableCallsToast$lambda$14(view);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showStableCallsToast$lambda$14(View view) {
        LaunchActivity launchActivity = LaunchActivity.instance;
        if (launchActivity != null) {
            launchActivity.lambda$runLinkRequest$107(new ProxyListActivity(Boolean.TRUE));
        }
    }

    private final void showP2PCallsToast(BulletinFactory bulletinFactory, Boolean bool, boolean z) {
        int i;
        Bulletin bulletinCreateSimpleMultilineBulletin;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("#%06X", Arrays.copyOf(new Object[]{8095427}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String string = LocaleController.getString(R.string.ConnectionSettings);
        if (!z && Intrinsics.areEqual(Boolean.FALSE, bool)) {
            bulletinCreateSimpleMultilineBulletin = bulletinFactory.createSimpleBulletinDetail(ContextCompat.getDrawable(bulletinFactory.getContext(), R.drawable.circle_call_28), Html.fromHtml(LocaleController.formatString(R.string.TelegaP2PSettingsHint, str, string)), true);
        } else if (bool != null) {
            if ((!z || !bool.booleanValue()) && z) {
                i = R.string.TelegaP2PCallsEnabled;
            } else {
                i = R.string.TelegaStableCallsEnabled;
            }
            bulletinCreateSimpleMultilineBulletin = bulletinFactory.createSimpleMultilineBulletin(R.raw.done, LocaleController.getString(i), Html.fromHtml(LocaleController.formatString((z && bool.booleanValue()) ? R.string.TelegaStableCallsEnablingHint : R.string.TelegaP2PSettingsHint, str, string)));
        } else if (!z) {
            bulletinCreateSimpleMultilineBulletin = bulletinFactory.createSimpleBulletinDetail(ContextCompat.getDrawable(bulletinFactory.getContext(), R.drawable.circle_call_28), Html.fromHtml(LocaleController.formatString(R.string.TelegaP2PSettingsHint, str, string)), true);
        } else {
            bulletinCreateSimpleMultilineBulletin = bulletinFactory.createSimpleBulletin(R.raw.done, LocaleController.getString(R.string.TelegaP2PCallsEnabled), Html.fromHtml(LocaleController.formatString(R.string.TelegaStableCallsEnabledInfo, str, string)));
        }
        bulletinCreateSimpleMultilineBulletin.setDuration(5000).setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.helpers.CallsPopupsHelper$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CallsPopupsHelper.showP2PCallsToast$lambda$15(view);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showP2PCallsToast$lambda$15(View view) {
        VoIPFragment voIPFragment = VoIPFragment.getInstance();
        if (voIPFragment != null) {
            voIPFragment.finish();
        }
        LaunchActivity launchActivity = LaunchActivity.instance;
        if (launchActivity != null) {
            launchActivity.lambda$runLinkRequest$107(new ProxyListActivity(Boolean.TRUE));
        }
    }
}

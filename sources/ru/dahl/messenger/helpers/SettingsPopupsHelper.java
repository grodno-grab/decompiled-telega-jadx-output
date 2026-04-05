package ru.dahl.messenger.helpers;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.graphics.Rect;
import android.text.Html;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.core.content.ContextCompat;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.LaunchActivity;

/* JADX INFO: compiled from: SettingsPopupsHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SettingsPopupsHelper {
    public static final SettingsPopupsHelper INSTANCE = new SettingsPopupsHelper();

    private SettingsPopupsHelper() {
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void showRestoreSettingsPopup(final Function0 restore, final Function0 cancel, final Function0 onDismiss) {
        final Dialog dialogShowAlertDialog;
        Intrinsics.checkNotNullParameter(restore, "restore");
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        LaunchActivity launchActivity = LaunchActivity.instance;
        if (launchActivity == null) {
            return;
        }
        AlertDialog.Builder builderMakeRed = new AlertDialog.Builder(launchActivity).setTitle(launchActivity.getString(R.string.RestoreSettings)).setMessage(launchActivity.getString(R.string.ReloadToApply)).setPositiveButton(launchActivity.getString(R.string.KeepCurrent), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.helpers.SettingsPopupsHelper$$ExternalSyntheticLambda0
            @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
            public final void onClick(AlertDialog alertDialog, int i) {
                cancel.invoke();
            }
        }).setNegativeButton(launchActivity.getString(R.string.Restore), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.helpers.SettingsPopupsHelper$$ExternalSyntheticLambda1
            @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
            public final void onClick(AlertDialog alertDialog, int i) {
                restore.invoke();
            }
        }).makeRed(-1);
        Intrinsics.checkNotNullExpressionValue(builderMakeRed, "makeRed(...)");
        LaunchActivity launchActivity2 = LaunchActivity.instance;
        if (launchActivity2 == null || (dialogShowAlertDialog = launchActivity2.showAlertDialog(builderMakeRed)) == null) {
            return;
        }
        Window window = dialogShowAlertDialog.getWindow();
        final View decorView = window != null ? window.getDecorView() : null;
        if (decorView != null) {
            decorView.setOnTouchListener(new View.OnTouchListener() { // from class: ru.dahl.messenger.helpers.SettingsPopupsHelper$$ExternalSyntheticLambda2
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return SettingsPopupsHelper.showRestoreSettingsPopup$lambda$3$lambda$2(decorView, dialogShowAlertDialog, onDismiss, view, motionEvent);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showRestoreSettingsPopup$lambda$3$lambda$2(View view, Dialog dialog, Function0 function0, View view2, MotionEvent motionEvent) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            return false;
        }
        INSTANCE.showDefaultSettingsBulletin();
        dialog.dismiss();
        function0.invoke();
        return true;
    }

    private final void showDefaultSettingsBulletin() {
        BaseFragment safeLastFragment = LaunchActivity.getSafeLastFragment();
        if (safeLastFragment == null) {
            return;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("#%06X", Arrays.copyOf(new Object[]{8095427}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        BulletinFactory.of(safeLastFragment).createSimpleBulletin(ContextCompat.getDrawable(safeLastFragment.getContext(), R.drawable.settings_telega), LocaleController.getString(R.string.TelegaDefaultSettingsApplied), Html.fromHtml(LocaleController.formatString(R.string.TelegaDefaultSettingsAppliedInfo, str, LocaleController.getString(R.string.SettingsDahl)))).show();
    }
}

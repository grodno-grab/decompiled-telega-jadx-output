package ru.dahl.messenger.ui.debugmenu;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.installations.FirebaseInstallations;
import com.google.firebase.installations.InstallationTokenResult;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.databinding.ActivityDebugMenuBinding;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BackDrawable;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.SizeNotifierFrameLayout;
import ru.dahl.messenger.DahlInitializer;
import ru.dahl.messenger.data.repository.UserRepository;
import ru.dahl.messenger.dc.DcEvent;
import ru.dahl.messenger.dc.DcEventHandler;
import ru.dahl.messenger.settings.DahlSettings;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: compiled from: DebugMenuFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DebugMenuFragment extends BaseFragment {
    private Button copyTokenButton;
    private String currentToken = "";

    @Override // org.telegram.ui.ActionBar.BaseFragment
    @SuppressLint({"SetTextI18n"})
    public View createView(final Context context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        this.actionBar.setBackButtonDrawable(new BackDrawable(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle("Telega Debug menu");
        this.actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() { // from class: ru.dahl.messenger.ui.debugmenu.DebugMenuFragment.createView.1
            @Override // org.telegram.ui.ActionBar.ActionBar.ActionBarMenuOnItemClick
            public void onItemClick(int i) {
                if (i == -1) {
                    DebugMenuFragment.this.lambda$onBackPressed$342();
                }
            }
        });
        SizeNotifierFrameLayout sizeNotifierFrameLayout = new SizeNotifierFrameLayout(context) { // from class: ru.dahl.messenger.ui.debugmenu.DebugMenuFragment$createView$contentView$1
            @Override // android.widget.FrameLayout, android.view.View
            protected void onMeasure(int i, int i2) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
            }
        };
        sizeNotifierFrameLayout.setBackgroundColor(-1);
        final ActivityDebugMenuBinding activityDebugMenuBindingInflate = ActivityDebugMenuBinding.inflate(LayoutInflater.from(context));
        activityDebugMenuBindingInflate.switchBaseUrl.setChecked(DahlSettings.INSTANCE.isTestBaseUrl());
        activityDebugMenuBindingInflate.switchTestCooldown.setChecked(DahlSettings.isTestInviteCooldown());
        activityDebugMenuBindingInflate.switchBaseUrl.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ru.dahl.messenger.ui.debugmenu.DebugMenuFragment$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                DebugMenuFragment.createView$lambda$8$lambda$0(context, compoundButton, z);
            }
        });
        activityDebugMenuBindingInflate.switchTestCooldown.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ru.dahl.messenger.ui.debugmenu.DebugMenuFragment$$ExternalSyntheticLambda1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                DahlSettings.setTestInviteCooldown(z);
            }
        });
        activityDebugMenuBindingInflate.buttonClearInvites.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.ui.debugmenu.DebugMenuFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DebugMenuFragment.createView$lambda$8$lambda$2(view);
            }
        });
        Button button = activityDebugMenuBindingInflate.buttonCopyToken;
        this.copyTokenButton = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.ui.debugmenu.DebugMenuFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DebugMenuFragment.createView$lambda$8$lambda$3(this.f$0, view);
            }
        });
        TextView textView = activityDebugMenuBindingInflate.textDevicePerformance;
        int devicePerformanceClass = DahlInitializer.INSTANCE.getBridge().getDevicePerformanceClass();
        if (devicePerformanceClass == 1) {
            str = "AVERAGE";
        } else if (devicePerformanceClass == 2) {
            str = "HIGH";
        } else {
            str = "LOW";
        }
        textView.setText(str);
        activityDebugMenuBindingInflate.buttonSendRef.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.ui.debugmenu.DebugMenuFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DebugMenuFragment.createView$lambda$8$lambda$5(activityDebugMenuBindingInflate, view);
            }
        });
        activityDebugMenuBindingInflate.rgDcVersion.check((ConnectionsManager.getInstance(this.currentAccount).isTelegaMode() ? activityDebugMenuBindingInflate.telegaMode : activityDebugMenuBindingInflate.telegramMode).getId());
        activityDebugMenuBindingInflate.rgDcVersion.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: ru.dahl.messenger.ui.debugmenu.DebugMenuFragment$$ExternalSyntheticLambda5
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                DebugMenuFragment.createView$lambda$8$lambda$6(activityDebugMenuBindingInflate, this, radioGroup, i);
            }
        });
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
        activityDebugMenuBindingInflate.currentDc.setText("Current DC\nid=" + connectionsManager.getCurrentDatacenterId() + ", addr=" + connectionsManager.getCurrentDcAddress());
        sizeNotifierFrameLayout.addView(activityDebugMenuBindingInflate.getRoot(), LayoutHelper.createFrame(-1, -1.0f));
        this.fragmentView = sizeNotifierFrameLayout;
        return sizeNotifierFrameLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$8$lambda$0(Context context, CompoundButton compoundButton, boolean z) {
        DahlSettings.INSTANCE.setTestBaseUrl(z);
        UserRepository.Companion.currentInstance().logout();
        Toast.makeText(context, "Restart App to apply changes", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$8$lambda$2(View view) {
        DahlSettings.INSTANCE.clearInvitesSent();
        Toast.makeText(view.getContext(), "Invites cleared", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$8$lambda$3(DebugMenuFragment debugMenuFragment, View view) {
        Object systemService = view.getContext().getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("label", debugMenuFragment.currentToken));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$8$lambda$5(ActivityDebugMenuBinding activityDebugMenuBinding, View view) {
        String queryParameter;
        String str = "33284d69-b9a5-4505-9bad-d9a48a67e538";
        if (activityDebugMenuBinding.uuidInput.getText() != null) {
            String string = activityDebugMenuBinding.uuidInput.getText().toString();
            if (!StringsKt.isBlank(string)) {
                str = string;
            }
        }
        try {
            String str2 = "telega://open?ref=" + str;
            if (str2.length() == 0 || (queryParameter = Uri.parse(str2).getQueryParameter(Tracker.REF_QUERY_PARAM)) == null) {
                return;
            }
            UserRepository.Companion.currentInstance().registerReferrer(queryParameter);
            DahlSettings.INSTANCE.putString(Tracker.REF_DEEPLINK, "");
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$8$lambda$6(ActivityDebugMenuBinding activityDebugMenuBinding, DebugMenuFragment debugMenuFragment, RadioGroup radioGroup, int i) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new DebugMenuFragment$createView$2$6$1(debugMenuFragment, i == activityDebugMenuBinding.telegaMode.getId() ? 2 : 1, null), 3, null);
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public void onResume() {
        super.onResume();
        updateToken();
    }

    private final void updateToken() {
        FirebaseInstallations.getInstance().getToken(true).addOnCompleteListener(new OnCompleteListener() { // from class: ru.dahl.messenger.ui.debugmenu.DebugMenuFragment$$ExternalSyntheticLambda7
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                DebugMenuFragment.updateToken$lambda$9(this.f$0, task);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateToken$lambda$9(DebugMenuFragment debugMenuFragment, Task task) {
        String token;
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isSuccessful()) {
            Button button = debugMenuFragment.copyTokenButton;
            if (button != null) {
                button.setEnabled(true);
            }
            token = ((InstallationTokenResult) task.getResult()).getToken();
            Intrinsics.checkNotNull(token);
        } else {
            Button button2 = debugMenuFragment.copyTokenButton;
            if (button2 != null) {
                button2.setEnabled(false);
            }
            token = "";
        }
        debugMenuFragment.currentToken = token;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showChangeDCVersionAlert(final int i) {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(getParentActivity()).setTitle("You will be logged out!").setPositiveButton("OK", new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.ui.debugmenu.DebugMenuFragment$$ExternalSyntheticLambda6
            @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
            public final void onClick(AlertDialog alertDialog, int i2) {
                DebugMenuFragment.showChangeDCVersionAlert$lambda$10(i, alertDialog, i2);
            }
        }).create();
        alertDialogCreate.setCancelDialog(false);
        showDialog(alertDialogCreate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showChangeDCVersionAlert$lambda$10(int i, AlertDialog alertDialog, int i2) {
        try {
            DcEventHandler.INSTANCE.handleEvent(new DcEvent.UpdateVersion(i, true));
            for (int i3 = 0; i3 < 4; i3++) {
                if (UserConfig.getInstance(i3).isClientActivated()) {
                    UserConfig.getInstance(i3).clearConfig();
                    MessagesController.getInstance(i3).performLogout(0);
                    ConnectionsManager.getInstance(i3).cleanup(false);
                }
            }
            FileLog.d("DC Event: soft logout completed for all accounts");
        } catch (Exception e) {
            FileLog.e("DC Event: error during soft logout", e);
        }
    }
}

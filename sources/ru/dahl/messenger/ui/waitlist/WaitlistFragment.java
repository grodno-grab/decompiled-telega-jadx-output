package ru.dahl.messenger.ui.waitlist;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.databinding.FragmentWaitlistBinding;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.PermissionRequest;
import org.telegram.ui.Components.SizeNotifierFrameLayout;
import org.telegram.ui.LoginActivity;
import ru.dahl.messenger.data.repository.UserRepository;
import ru.dahl.messenger.utils.Tracker;
import ru.dahl.messenger.waitlist.WaitlistRepository;

/* JADX INFO: compiled from: WaitlistFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class WaitlistFragment extends BaseFragment {
    public static final int CODE_PERMISSION_REQUEST = 5839;
    public static final Companion Companion = new Companion(null);
    private FragmentWaitlistBinding binding;
    private final WaitlistRepository repository = WaitlistRepository.INSTANCE;
    private boolean wasShown;

    /* JADX INFO: compiled from: WaitlistFragment.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public boolean onFragmentCreate() {
        this.wasShown = WaitlistRepository.isWaitlistShown();
        WaitlistRepository.setWaitlistShown(true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public View createView(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.actionBar.setAddToContainer(false);
        this.fragmentView = new SizeNotifierFrameLayout(context) { // from class: ru.dahl.messenger.ui.waitlist.WaitlistFragment$createView$contentView$1
            @Override // android.widget.FrameLayout, android.view.View
            protected void onMeasure(int i, int i2) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
            }
        };
        initBinding();
        Tracker.trackEvent(Tracker.WaitlistConstants.EVENT_WAITLIST_SCREEN_SHOWN);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public void onResume() {
        super.onResume();
        if (!WaitlistRepository.isInWaitlist()) {
            presentFragment(new LoginActivity(), true);
            return;
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            updateState(parentActivity);
        }
        WaitlistRepository.registerPushToken(SharedConfig.pushString, SharedConfig.pushType == 13 ? UserRepository.PUSH_TYPE_HUAWEI : UserRepository.PUSH_TYPE_FIREBASE);
    }

    private final void initBinding() {
        Activity parentActivity = getParentActivity();
        if (parentActivity == null) {
            return;
        }
        View view = this.fragmentView;
        FrameLayout frameLayout = view instanceof FrameLayout ? (FrameLayout) view : null;
        if (frameLayout == null) {
            return;
        }
        frameLayout.removeAllViews();
        FragmentWaitlistBinding fragmentWaitlistBindingInflate = FragmentWaitlistBinding.inflate(LayoutInflater.from(parentActivity));
        frameLayout.addView(fragmentWaitlistBindingInflate.getRoot(), LayoutHelper.createFrame(-1, -1.0f));
        TextView textView = fragmentWaitlistBindingInflate.title;
        int i = Theme.key_windowBackgroundWhiteBlackText;
        textView.setTextColor(Theme.getColor(i));
        fragmentWaitlistBindingInflate.description.setTextColor(Theme.getColor(i));
        fragmentWaitlistBindingInflate.btnRequestPermission.setTextColor(Theme.getColor(Theme.key_featuredStickers_buttonText));
        this.binding = fragmentWaitlistBindingInflate;
        updateState(parentActivity);
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public boolean isLightStatusBar() {
        return ColorUtils.calculateLuminance(Theme.getColor(Theme.key_windowBackgroundWhite, null, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        initBinding();
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public void onRequestPermissionsResultFragment(int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (i == 5839 && getParentActivity() != null) {
            for (String str : permissions) {
                if (Intrinsics.areEqual(str, "android.permission.POST_NOTIFICATIONS")) {
                    this.wasShown = true;
                    Activity parentActivity = getParentActivity();
                    Intrinsics.checkNotNullExpressionValue(parentActivity, "getParentActivity(...)");
                    updateState(parentActivity);
                }
            }
        }
    }

    private final void updateState(Context context) {
        String string;
        final boolean zHasNotificationsPermission = hasNotificationsPermission(context);
        boolean zAreNotificationsEnabled = areNotificationsEnabled(context);
        FragmentWaitlistBinding fragmentWaitlistBinding = this.binding;
        if (fragmentWaitlistBinding != null) {
            if (!zHasNotificationsPermission || !zAreNotificationsEnabled) {
                fragmentWaitlistBinding.imageWaitlist.setImageDrawable(ContextCompat.getDrawable(context, R.mipmap.waitlist));
                fragmentWaitlistBinding.btnRequestPermission.setBackground(Theme.createSimpleSelectorRoundRectDrawable(AndroidUtilities.dp(6.0f), Theme.isCurrentThemeDark() ? -8681789 : Theme.getColor(Theme.key_featuredStickers_addButton), Theme.getColor(Theme.key_featuredStickers_addButtonPressed)));
                TextView textView = fragmentWaitlistBinding.btnRequestPermission;
                if (!zHasNotificationsPermission) {
                    if (WaitlistRepository.isWaitlistPermissionAsked() && !PermissionRequest.canAskPermission("android.permission.POST_NOTIFICATIONS")) {
                        string = LocaleController.getString(R.string.AllowInSettings);
                    } else {
                        string = LocaleController.getString(R.string.AllowNotifications);
                    }
                } else {
                    string = LocaleController.getString(R.string.AllowInSettings);
                }
                textView.setText(string);
                fragmentWaitlistBinding.btnRequestPermission.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.ui.waitlist.WaitlistFragment$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        WaitlistFragment.updateState$lambda$6$lambda$4(this.f$0, zHasNotificationsPermission, view);
                    }
                });
                return;
            }
            fragmentWaitlistBinding.imageWaitlist.setImageDrawable(ContextCompat.getDrawable(context, this.wasShown ? R.mipmap.waitlist_2 : R.mipmap.waitlist));
            fragmentWaitlistBinding.description.setText(LocaleController.getString(this.wasShown ? R.string.WeNotifyYouFirst : R.string.WaitlistInfo));
            fragmentWaitlistBinding.btnRequestPermission.setBackground(Theme.createSimpleSelectorRoundRectDrawable(AndroidUtilities.dp(6.0f), -10436011, -10436011));
            fragmentWaitlistBinding.btnRequestPermission.setTextColor(-1);
            fragmentWaitlistBinding.btnRequestPermission.setText(LocaleController.getString(R.string.CloseApp));
            fragmentWaitlistBinding.btnRequestPermission.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.ui.waitlist.WaitlistFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WaitlistFragment.updateState$lambda$6$lambda$5(view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateState$lambda$6$lambda$4(WaitlistFragment waitlistFragment, boolean z, View view) {
        Activity parentActivity = waitlistFragment.getParentActivity();
        if (parentActivity != null) {
            if (!z) {
                waitlistFragment.requestPermission(parentActivity);
                return;
            }
            Intent intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", parentActivity.getPackageName());
            parentActivity.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateState$lambda$6$lambda$5(View view) {
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    private final boolean areNotificationsEnabled(Context context) {
        return Build.VERSION.SDK_INT < 26 || NotificationManagerCompat.from(context).areNotificationsEnabled();
    }

    private final boolean hasNotificationsPermission(Context context) {
        return Build.VERSION.SDK_INT < 33 || context.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0;
    }

    private final void requestPermission(final Activity activity) {
        PermissionRequest.requestPermission("android.permission.POST_NOTIFICATIONS", new Utilities.Callback() { // from class: ru.dahl.messenger.ui.waitlist.WaitlistFragment$$ExternalSyntheticLambda2
            @Override // org.telegram.messenger.Utilities.Callback
            public final void run(Object obj) {
                WaitlistFragment.requestPermission$lambda$7(this.f$0, activity, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermission$lambda$7(WaitlistFragment waitlistFragment, Activity activity, Boolean bool) {
        WaitlistRepository waitlistRepository = waitlistFragment.repository;
        WaitlistRepository.setWaitlistPermissionAsked(true);
        if (!bool.booleanValue() && !PermissionRequest.canAskPermission("android.permission.POST_NOTIFICATIONS")) {
            PermissionRequest.showPermissionSettings("android.permission.POST_NOTIFICATIONS");
        }
        waitlistFragment.wasShown = true;
        waitlistFragment.updateState(activity);
    }
}

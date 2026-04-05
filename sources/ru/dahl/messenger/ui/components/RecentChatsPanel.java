package ru.dahl.messenger.ui.components;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.RecyclerListView;
import ru.dahl.messenger.settings.DahlGeneralSettings;
import ru.dahl.messenger.settings.DahlSettingsKeys;
import ru.dahl.messenger.settings.SettingsRepository;
import ru.dahl.messenger.ui.components.RecentChatCell;

/* JADX INFO: compiled from: RecentChatsPanel.kt */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
public final class RecentChatsPanel extends FrameLayout implements SharedPreferences.OnSharedPreferenceChangeListener, NotificationCenter.NotificationCenterDelegate {
    public static final Companion Companion = new Companion(null);
    public static final float HEIGHT_IN_DP = 56.0f;
    private final RecentChatAdapter adapter;
    private final View bottomDivider;
    private final AppCompatTextView emptyView;
    private final RecyclerListView listView;
    private final View topDivider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentChatsPanel(Context context, RecentChatCell.Delegate delegate) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        View view = new View(context);
        this.topDivider = view;
        View view2 = new View(context);
        this.bottomDivider = view2;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context);
        this.emptyView = appCompatTextView;
        setBackgroundColor(Theme.getColor(Theme.isCurrentThemeDark() ? Theme.key_actionBarDefault : Theme.key_windowBackgroundGray));
        appCompatTextView.setText(LocaleController.getString(R.string.EmptyRecentChats));
        appCompatTextView.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText));
        appCompatTextView.setTextAlignment(4);
        int iDp = AndroidUtilities.dp(16.0f);
        appCompatTextView.setPadding(iDp, 0, iDp, 0);
        addView(appCompatTextView, LayoutHelper.createFrame(-2, -2, 17));
        RecentChatAdapter recentChatAdapter = new RecentChatAdapter(UserConfig.selectedAccount, delegate);
        this.adapter = recentChatAdapter;
        recentChatAdapter.setHasStableIds(true);
        RecyclerListView recyclerListView = new RecyclerListView(context);
        this.listView = recyclerListView;
        recyclerListView.setHasFixedSize(true);
        recyclerListView.setItemAnimator(null);
        recyclerListView.setLayoutManager(new LinearLayoutManager(context, 0, LocaleController.isRTL));
        recyclerListView.setAdapter(recentChatAdapter);
        addView(recyclerListView, LayoutHelper.createFrame(-1, 48.0f, 8388611, 4.0f, 4.0f, 4.0f, 4.0f));
        int i = Theme.key_divider;
        view.setBackgroundColor(Theme.getColor(i));
        addView(view, LayoutHelper.createFrame(-1.0f, 0.5f, 48));
        view2.setBackgroundColor(Theme.getColor(i));
        addView(view2, LayoutHelper.createFrame(-1.0f, 0.5f, 80));
        SettingsRepository.Companion.currentInstance().addListener(this);
        NotificationCenter notificationCenter = AccountInstance.getInstance(UserConfig.selectedAccount).getNotificationCenter();
        notificationCenter.addObserver(this, NotificationCenter.dialogsNeedReload);
        notificationCenter.addObserver(this, NotificationCenter.dialogsUnreadCounterChanged);
        reloadData(false);
    }

    /* JADX INFO: compiled from: RecentChatsPanel.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final RecyclerListView getListView() {
        return this.listView;
    }

    public final void dispose() {
        SettingsRepository.Companion.currentInstance().removeListener(this);
        NotificationCenter notificationCenter = AccountInstance.getInstance(UserConfig.selectedAccount).getNotificationCenter();
        notificationCenter.removeObserver(this, NotificationCenter.dialogsNeedReload);
        notificationCenter.removeObserver(this, NotificationCenter.dialogsUnreadCounterChanged);
    }

    private final void reloadData(boolean z) {
        this.adapter.update(CollectionsKt.reversed(CollectionsKt.toList(DahlGeneralSettings.INSTANCE.getRecentChats())));
        if (z && this.adapter.getItemCount() > 0) {
            this.listView.scrollToPosition(0);
        }
        this.emptyView.setVisibility(this.adapter.getItemCount() != 0 ? 8 : 0);
    }

    private final void reload() {
        this.adapter.reload();
        this.emptyView.setVisibility(this.adapter.getItemCount() == 0 ? 0 : 8);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void updateColors() {
        setBackgroundColor(Theme.getColor(Theme.isCurrentThemeDark() ? Theme.key_actionBarDefault : Theme.key_windowBackgroundGray));
        View view = this.topDivider;
        int i = Theme.key_divider;
        view.setBackgroundColor(Theme.getColor(i));
        this.bottomDivider.setBackgroundColor(Theme.getColor(i));
        this.adapter.notifyDataSetChanged();
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences prefs, String str) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        if (Intrinsics.areEqual(str, DahlSettingsKeys.RECENT_CHATS_LIST)) {
            reloadData(true);
        }
    }

    @Override // org.telegram.messenger.NotificationCenter.NotificationCenterDelegate
    @SuppressLint({"NotifyDataSetChanged"})
    public void didReceivedNotification(int i, int i2, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (i == NotificationCenter.dialogsNeedReload) {
            reload();
        } else if (i == NotificationCenter.dialogsUnreadCounterChanged) {
            reload();
        }
    }
}

package ru.dahl.messenger.settings;

import android.view.View;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.NotificationsCheckCell;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

/* JADX INFO: compiled from: MessagesMenuActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MessagesMenuActivity extends UniversalFragment {
    public static final Companion Companion = new Companion(null);
    public static final int SWITCH_DOWNLOAD = 1;
    public static final int SWITCH_FORWARD = 3;
    public static final int SWITCH_FORWARD_NO_NAME = 6;
    public static final int SWITCH_REPLY = 2;
    public static final int SWITCH_REPLY_PERSONALLY = 7;
    public static final int SWITCH_REPORT = 4;
    public static final int SWITCH_TO_SAVED = 5;

    @Override // org.telegram.ui.Components.UniversalFragment
    protected boolean onLongClick(UItem uItem, View view, int i, float f, float f2) {
        return false;
    }

    /* JADX INFO: compiled from: MessagesMenuActivity.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected CharSequence getTitle() {
        String string = LocaleController.getString(R.string.MessagesMenu);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected void fillItems(ArrayList<UItem> arrayList, UniversalAdapter universalAdapter) {
        if (arrayList != null) {
            arrayList.add(UItem.asIconCheck(1, R.drawable.msg_download, LocaleController.getString(R.string.Download)).setChecked(DahlCtxMenuSettings.getAllowDownload()));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asIconCheck(2, R.drawable.menu_reply, LocaleController.getString(R.string.Reply)).setChecked(DahlCtxMenuSettings.getAllowReply()));
        }
        if (arrayList != null) {
            NotificationsCheckCell notificationsCheckCell = new NotificationsCheckCell(getParentActivity(), 21, 60, true, 0);
            notificationsCheckCell.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
            notificationsCheckCell.setTextAndValueAndIconAndCheck(LocaleController.getString(R.string.ReplyPersonally), LocaleController.getString(R.string.Groups), R.drawable.user_reply_outline_tg_28, DahlCtxMenuSettings.getAllowReplyPersonally(), 0, false, true);
            notificationsCheckCell.setIconColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayIcon));
            notificationsCheckCell.setDrawLine(false);
            notificationsCheckCell.updateTextStartMargin(71.0f);
            Unit unit = Unit.INSTANCE;
            arrayList.add(UItem.asCustom(7, notificationsCheckCell));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asIconCheck(3, R.drawable.msg_forward, LocaleController.getString(R.string.Forward)).setChecked(DahlCtxMenuSettings.getAllowForward()));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asIconCheck(6, R.drawable.user_slash_outline_24, LocaleController.getString(R.string.NoQuoteForward)).setChecked(DahlCtxMenuSettings.getAllowForwardNoName()));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asIconCheck(5, R.drawable.msg_saved, LocaleController.getString(R.string.ForwardToSaved)).setChecked(DahlCtxMenuSettings.getAllowForwardToSaved()));
        }
        if (arrayList != null) {
            NotificationsCheckCell notificationsCheckCell2 = new NotificationsCheckCell(getParentActivity(), 21, 60, true, 0);
            notificationsCheckCell2.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
            notificationsCheckCell2.setTextAndValueAndIconAndCheck(LocaleController.getString(R.string.Report2), LocaleController.getString(R.string.GroupsChannels), R.drawable.msg_report, DahlCtxMenuSettings.getAllowReport(), 0, false, false);
            notificationsCheckCell2.setIconColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayIcon));
            notificationsCheckCell2.setDrawLine(false);
            notificationsCheckCell2.updateTextStartMargin(71.0f);
            Unit unit2 = Unit.INSTANCE;
            arrayList.add(UItem.asCustom(4, notificationsCheckCell2));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asShadow(LocaleController.getString(R.string.ContextMenuInfo)));
        }
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected void onClick(UItem uItem, View view, int i, float f, float f2) {
        Integer numValueOf = uItem != null ? Integer.valueOf(uItem.id) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            DahlCtxMenuSettings.setAllowDownload(!DahlCtxMenuSettings.getAllowDownload());
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            DahlCtxMenuSettings.setAllowReply(!DahlCtxMenuSettings.getAllowReply());
        } else if (numValueOf != null && numValueOf.intValue() == 3) {
            DahlCtxMenuSettings.setAllowForward(!DahlCtxMenuSettings.getAllowForward());
        } else if (numValueOf != null && numValueOf.intValue() == 4) {
            DahlCtxMenuSettings.setAllowReport(!DahlCtxMenuSettings.getAllowReport());
        } else if (numValueOf != null && numValueOf.intValue() == 5) {
            DahlCtxMenuSettings.setAllowForwardToSaved(!DahlCtxMenuSettings.getAllowForwardToSaved());
        } else if (numValueOf != null && numValueOf.intValue() == 6) {
            DahlCtxMenuSettings.setAllowForwardNoName(!DahlCtxMenuSettings.getAllowForwardNoName());
        } else if (numValueOf != null && numValueOf.intValue() == 7) {
            DahlCtxMenuSettings.setAllowReplyPersonally(!DahlCtxMenuSettings.getAllowReplyPersonally());
        }
        this.listView.adapter.update(true);
    }
}

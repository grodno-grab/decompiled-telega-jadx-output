package ru.dahl.messenger.settings;

import android.graphics.drawable.Drawable;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.GroupCreateUserCell;
import org.telegram.ui.Cells.TextCell;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.UsersSelectActivity;
import ru.dahl.messenger.wall.data.repository.WallRepository;

/* JADX INFO: compiled from: WallSettingsActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class WallSettingsActivity extends UniversalFragment {
    public static final int ADD_EXCLUSION = 3;
    public static final int ARCHIVE = 1;
    public static final int CHAT_LIST = 2;
    public static final int CLEAR_EXCLUSIONS = 4;
    public static final Companion Companion = new Companion(null);
    public static final int EXCLUSIONS_START = 5;
    private final WallRepository wallRepository = WallRepository.Companion.currentInstance();
    private final List<TLRPC.Chat> excludedChats = new ArrayList();

    /* JADX INFO: compiled from: WallSettingsActivity.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public void onResume() {
        UniversalAdapter universalAdapter;
        super.onResume();
        UniversalRecyclerView universalRecyclerView = this.listView;
        if (universalRecyclerView == null || (universalAdapter = universalRecyclerView.adapter) == null) {
            return;
        }
        universalAdapter.update(true);
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected CharSequence getTitle() {
        String string = LocaleController.getString(R.string.WallSettings);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected void fillItems(ArrayList<UItem> arrayList, UniversalAdapter universalAdapter) {
        this.excludedChats.clear();
        if (arrayList != null) {
            arrayList.add(UItem.asHeader(LocaleController.getString(R.string.NeedShow)));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asCheck(1, LocaleController.getString(R.string.ArchiveChannels), LocaleController.getString(R.string.ArchiveChannelsInfo)).setChecked(this.wallRepository.getArchivedChannels()));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asCheck(2, LocaleController.getString(R.string.InChatsList), LocaleController.getString(R.string.WallInChatListInfo)).setChecked(this.wallRepository.getShowInChats()));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asShadow(-3, null));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asHeader(LocaleController.getString(R.string.ExcludedChannels)));
        }
        TextCell textCell = new TextCell(getContext());
        textCell.textView.setTextSize(15);
        textCell.textView.setTypeface(AndroidUtilities.bold());
        Drawable drawable = ContextCompat.getDrawable(textCell.getContext(), R.drawable.msg_contact_add);
        if (drawable != null) {
            drawable.setBounds(0, 0, AndroidUtilities.dp(16.0f), AndroidUtilities.dp(16.0f));
        }
        textCell.setTextAndIcon((CharSequence) LocaleController.getString(R.string.AddExclusion), drawable, false);
        int i = Theme.key_windowBackgroundWhiteBlueHeader;
        textCell.setColors(i, i);
        textCell.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
        if (arrayList != null) {
            arrayList.add(UItem.asCustom(3, textCell));
        }
        Iterator<Long> it = this.wallRepository.getExcludedChannels().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().dialogs_dict.get(it.next().longValue());
            if (dialog != null && (dialog.folder_id != 1 || this.wallRepository.getArchivedChannels())) {
                TLRPC.Chat chat = getMessagesController().getChat(Long.valueOf(-dialog.id));
                if (chat != null) {
                    GroupCreateUserCell groupCreateUserCell = new GroupCreateUserCell(getContext(), 1, 0, true);
                    groupCreateUserCell.setObject(chat, null, "");
                    groupCreateUserCell.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
                    groupCreateUserCell.setTag(chat);
                    groupCreateUserCell.setDrawDivider(true);
                    if (arrayList != null) {
                        arrayList.add(UItem.asCustom(i2 + 5, groupCreateUserCell));
                        i2++;
                    }
                    this.excludedChats.add(chat);
                }
            }
        }
        if (arrayList != null) {
            arrayList.add(UItem.asShadow(-3, LocaleController.getString(R.string.ExcludedChannelsInfo)));
        }
        if (i2 > 0) {
            TextCell textCell2 = new TextCell(getContext());
            textCell2.setText(LocaleController.getString(R.string.DeleteAllExclusions), false);
            textCell2.setTextColor(Theme.getColor(Theme.key_text_RedBold));
            textCell2.textView.setTypeface(AndroidUtilities.bold());
            textCell2.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
            if (arrayList != null) {
                arrayList.add(UItem.asCustom(4, textCell2));
            }
        }
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected void onClick(UItem item, View view, int i, float f, float f2) {
        Intrinsics.checkNotNullParameter(item, "item");
        int i2 = item.id;
        if (i2 == 1) {
            this.wallRepository.setArchivedChannels(!r1.getArchivedChannels());
            this.listView.adapter.update(true);
        } else if (i2 == 2) {
            this.wallRepository.setShowInChats(!r1.getShowInChats());
            this.listView.adapter.update(true);
        } else if (i2 == 3) {
            presentFragment(new UsersSelectActivity(99));
        } else {
            if (i2 != 4) {
                return;
            }
            showRemoveAllChannelAlert();
        }
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected boolean onLongClick(UItem uItem, View view, int i, float f, float f2) {
        int i2;
        if (uItem == null || (i2 = uItem.id) < 5) {
            return false;
        }
        final TLRPC.Chat chat = this.excludedChats.get(i2 - 5);
        List<Long> mutableList = CollectionsKt.toMutableList((Collection) this.wallRepository.getExcludedChannels());
        boolean zRemoveAll = CollectionsKt.removeAll(mutableList, new Function1() { // from class: ru.dahl.messenger.settings.WallSettingsActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WallSettingsActivity.onLongClick$lambda$2(chat, ((Long) obj).longValue()));
            }
        });
        if (zRemoveAll) {
            showRemoveChannelAlert(mutableList, chat);
        }
        return zRemoveAll;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onLongClick$lambda$2(TLRPC.Chat chat, long j) {
        return j == (-chat.id);
    }

    private final void showRemoveChannelAlert(final List<Long> list, TLRPC.Chat chat) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(Theme.getColor(Theme.key_dialogTextBlack) & 16777215)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        AlertDialog alertDialogCreate = new AlertDialog.Builder(getContext()).setTitle(LocaleController.getString(R.string.DeleteExclusion)).setMessage(Html.fromHtml(LocaleController.formatString(R.string.DeleteExclusionAlert, str, chat.title), 63)).setNegativeButton(LocaleController.getString(R.string.Cancel), null).setPositiveButton(LocaleController.getString(R.string.Delete), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.settings.WallSettingsActivity$$ExternalSyntheticLambda0
            @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
            public final void onClick(AlertDialog alertDialog, int i) {
                WallSettingsActivity.showRemoveChannelAlert$lambda$3(this.f$0, list, alertDialog, i);
            }
        }).create();
        showDialog(alertDialogCreate);
        View button = alertDialogCreate.getButton(-1);
        TextView textView = button instanceof TextView ? (TextView) button : null;
        if (textView != null) {
            textView.setTextColor(Theme.getColor(Theme.key_text_RedBold));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRemoveChannelAlert$lambda$3(WallSettingsActivity wallSettingsActivity, List list, AlertDialog alertDialog, int i) {
        wallSettingsActivity.wallRepository.setExcludedChannels(list);
        wallSettingsActivity.listView.adapter.update(true);
    }

    private final void showRemoveAllChannelAlert() {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(getContext()).setTitle(LocaleController.getString(R.string.DeleteAllExclusions)).setMessage(LocaleController.getString(R.string.DeleteAllExclusionsAlert)).setNegativeButton(LocaleController.getString(R.string.Cancel), null).setPositiveButton(LocaleController.getString(R.string.Delete), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.settings.WallSettingsActivity$$ExternalSyntheticLambda1
            @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
            public final void onClick(AlertDialog alertDialog, int i) {
                WallSettingsActivity.showRemoveAllChannelAlert$lambda$4(this.f$0, alertDialog, i);
            }
        }).create();
        showDialog(alertDialogCreate);
        View button = alertDialogCreate.getButton(-1);
        TextView textView = button instanceof TextView ? (TextView) button : null;
        if (textView != null) {
            textView.setTextColor(Theme.getColor(Theme.key_text_RedBold));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRemoveAllChannelAlert$lambda$4(WallSettingsActivity wallSettingsActivity, AlertDialog alertDialog, int i) {
        wallSettingsActivity.wallRepository.setExcludedChannels(CollectionsKt.emptyList());
        wallSettingsActivity.listView.adapter.update(true);
    }
}

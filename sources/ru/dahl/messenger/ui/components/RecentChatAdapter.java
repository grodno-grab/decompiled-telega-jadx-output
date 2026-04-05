package ru.dahl.messenger.ui.components;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RecyclerListView;
import ru.dahl.messenger.ui.components.RecentChatCell;

/* JADX INFO: compiled from: RecentChatsPanel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class RecentChatAdapter extends RecyclerListView.SelectionAdapter {
    private final int currentAccount;
    private final RecentChatCell.Delegate delegate;
    private List<? extends TLRPC.Dialog> dialogs;
    private final List<Long> dialogsIds;

    @Override // org.telegram.ui.Components.RecyclerListView.SelectionAdapter
    public boolean isEnabled(RecyclerView.ViewHolder viewHolder) {
        return true;
    }

    public RecentChatAdapter(int i, RecentChatCell.Delegate delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.currentAccount = i;
        this.delegate = delegate;
        this.dialogsIds = new ArrayList();
        this.dialogs = CollectionsKt.emptyList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new RecyclerListView.Holder(new RecentChatCell(context, this.currentAccount, this.delegate));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        TLRPC.Dialog dialog = this.dialogs.get(i);
        View view = holder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type ru.dahl.messenger.ui.components.RecentChatCell");
        ((RecentChatCell) view).bind(dialog);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.dialogs.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return this.dialogs.get(i).id;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void update(Collection<Long> dialogIds) {
        Intrinsics.checkNotNullParameter(dialogIds, "dialogIds");
        MessagesController messagesController = MessagesController.getInstance(this.currentAccount);
        this.dialogsIds.clear();
        this.dialogsIds.addAll(dialogIds);
        ArrayList arrayList = new ArrayList();
        Iterator<Long> it = dialogIds.iterator();
        while (it.hasNext()) {
            TLRPC.Dialog dialog = messagesController.getDialog(it.next().longValue());
            if (dialog != null) {
                arrayList.add(dialog);
            }
        }
        this.dialogs = arrayList;
        notifyDataSetChanged();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void reload() {
        MessagesController messagesController = MessagesController.getInstance(this.currentAccount);
        ArrayList arrayList = new ArrayList();
        Iterator<Long> it = this.dialogsIds.iterator();
        while (it.hasNext()) {
            TLRPC.Dialog dialog = messagesController.getDialog(it.next().longValue());
            if (dialog != null) {
                arrayList.add(dialog);
            }
        }
        this.dialogs = arrayList;
        notifyDataSetChanged();
    }
}

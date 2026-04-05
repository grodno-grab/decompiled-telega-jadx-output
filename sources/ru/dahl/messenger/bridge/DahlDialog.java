package ru.dahl.messenger.bridge;

import kotlin.jvm.internal.Intrinsics;
import org.telegram.tgnet.TLRPC;

/* JADX INFO: compiled from: DahlDialog.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DahlDialog implements IDahlDialog {
    private final TLRPC.Dialog dialog;

    public DahlDialog(TLRPC.Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.dialog = dialog;
    }

    public final TLRPC.Dialog getDialog() {
        return this.dialog;
    }

    @Override // ru.dahl.messenger.bridge.IDahlDialog
    public long getId() {
        return this.dialog.id;
    }

    @Override // ru.dahl.messenger.bridge.IDahlDialog
    public int getReadInboxMaxId() {
        return this.dialog.read_inbox_max_id;
    }

    @Override // ru.dahl.messenger.bridge.IDahlDialog
    public int getUnreadCount() {
        return this.dialog.unread_count;
    }

    @Override // ru.dahl.messenger.bridge.IDahlDialog
    public int getFolderId() {
        return this.dialog.folder_id;
    }

    @Override // ru.dahl.messenger.bridge.IDahlDialog
    public int getTopMessageId() {
        return this.dialog.top_message;
    }
}

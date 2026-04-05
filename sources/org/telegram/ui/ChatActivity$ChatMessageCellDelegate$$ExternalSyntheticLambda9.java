package org.telegram.ui;

import org.telegram.messenger.browser.Browser;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ChatActivity$ChatMessageCellDelegate$$ExternalSyntheticLambda9 implements Runnable {
    public final /* synthetic */ Browser.Progress f$0;

    public /* synthetic */ ChatActivity$ChatMessageCellDelegate$$ExternalSyntheticLambda9(Browser.Progress progress) {
        this.f$0 = progress;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.end();
    }
}

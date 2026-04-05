package org.telegram.messenger;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class MessagesController$$ExternalSyntheticLambda44 implements Runnable {
    public final /* synthetic */ MessagesController f$0;

    public /* synthetic */ MessagesController$$ExternalSyntheticLambda44(MessagesController messagesController) {
        this.f$0 = messagesController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.removePromoDialog();
    }
}

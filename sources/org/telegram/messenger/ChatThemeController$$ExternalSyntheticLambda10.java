package org.telegram.messenger;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ChatThemeController$$ExternalSyntheticLambda10 implements Executor {
    public final /* synthetic */ DispatchQueue f$0;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f$0.postRunnable(runnable);
    }
}

package ru.dahl.messenger.ui.components;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.telegram.ui.ActionBar.BottomSheet;

/* JADX INFO: compiled from: SimpleBottomSheet.kt */
/* JADX INFO: loaded from: classes5.dex */
/* synthetic */ class SimpleBottomSheet$show$1$1 extends FunctionReferenceImpl implements Function0 {
    SimpleBottomSheet$show$1$1(Object obj) {
        super(0, obj, BottomSheet.class, "dismiss", "dismiss()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m18251invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m18251invoke() {
        ((BottomSheet) this.receiver).dismiss();
    }
}

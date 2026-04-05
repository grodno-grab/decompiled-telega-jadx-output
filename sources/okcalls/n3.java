package okcalls;

import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes4.dex */
public final class n3 implements Consumer {
    public final /* synthetic */ Ref$ObjectRef a;
    public final /* synthetic */ TimeProvider b;

    public n3(Ref$ObjectRef ref$ObjectRef, TimeProvider timeProvider) {
        this.a = ref$ObjectRef;
        this.b = timeProvider;
    }

    @Override // io.reactivex.rxjava3.functions.Consumer
    public final void accept(Object obj) {
        Disposable it = (Disposable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.a.element = Long.valueOf(this.b.getMsSinceBoot());
    }
}

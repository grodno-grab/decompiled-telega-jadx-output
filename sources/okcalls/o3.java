package okcalls;

import io.reactivex.rxjava3.functions.Consumer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes4.dex */
public final class o3 implements Consumer {
    public final /* synthetic */ Ref$ObjectRef a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ TimeProvider c;

    public o3(Ref$ObjectRef ref$ObjectRef, Function1 function1, TimeProvider timeProvider) {
        this.a = ref$ObjectRef;
        this.b = function1;
        this.c = timeProvider;
    }

    @Override // io.reactivex.rxjava3.functions.Consumer
    public final void accept(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Long l = (Long) this.a.element;
        if (l != null) {
            Function1 function1 = this.b;
            TimeProvider timeProvider = this.c;
            function1.invoke(Long.valueOf(timeProvider.getMsSinceBoot() - l.longValue()));
        }
    }
}

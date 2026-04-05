package okcalls;

import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.functions.Function;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.utils.retry.Backoff;

/* JADX INFO: loaded from: classes4.dex */
public final class d3 implements Function {
    public final /* synthetic */ Function1 a;
    public final /* synthetic */ Backoff b;
    public final /* synthetic */ Function2 c;
    public final /* synthetic */ Scheduler d;
    public final /* synthetic */ Function1 e;

    public d3(Function1 function1, Backoff backoff, Function2 function2, Scheduler scheduler, Function1 function12) {
        this.a = function1;
        this.b = backoff;
        this.c = function2;
        this.d = scheduler;
        this.e = function12;
    }

    @Override // io.reactivex.rxjava3.functions.Function
    public final Object apply(Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (!((Boolean) this.a.invoke(throwable)).booleanValue()) {
            return Observable.error(throwable);
        }
        long jInterval = this.b.interval();
        if (jInterval != 0) {
            this.c.invoke(throwable, Integer.valueOf(this.b.getRetryCount()));
            return Observable.timer(jInterval, TimeUnit.MILLISECONDS, this.d);
        }
        this.e.invoke(throwable);
        return Observable.error(throwable);
    }
}

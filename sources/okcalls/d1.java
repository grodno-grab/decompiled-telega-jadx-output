package okcalls;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import ru.ok.android.webrtc.di.CallStatisticsLoggerModuleImpl;
import ru.ok.android.webrtc.stat.call.CallStatisticsLogger;

/* JADX INFO: loaded from: classes4.dex */
public final class d1 extends Lambda implements Function0 {
    public final /* synthetic */ CallStatisticsLoggerModuleImpl a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(CallStatisticsLoggerModuleImpl callStatisticsLoggerModuleImpl) {
        super(0);
        this.a = callStatisticsLoggerModuleImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new CallStatisticsLogger(this.a.a, this.a.c, this.a.d, this.a.e, this.a.f, this.a.g, this.a.h, this.a.i, this.a.j, this.a.k, this.a.l, this.a.m, this.a.n);
    }
}

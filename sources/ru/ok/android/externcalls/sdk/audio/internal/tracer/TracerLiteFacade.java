package ru.ok.android.externcalls.sdk.audio.internal.tracer;

import android.content.Context;
import android.util.Log;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.tracer.lite.TracerLite;
import ru.ok.tracer.lite.crash.report.TracerCrashReportLite;

/* JADX INFO: compiled from: TracerLiteFacade.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TracerLiteFacade {
    private static final Companion Companion = new Companion(null);
    private final Lazy crashReport$delegate;
    private final Lazy tracerLite$delegate;

    public TracerLiteFacade(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.tracerLite$delegate = LazyKt.lazy(new Function0() { // from class: ru.ok.android.externcalls.sdk.audio.internal.tracer.TracerLiteFacade$tracerLite$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final TracerLite invoke() {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                TracerLite tracerLite = new TracerLite(applicationContext, "one.video.calls.externcalls.sdk.audio", TracerLite.Configuration.Companion.build(new Function1() { // from class: ru.ok.android.externcalls.sdk.audio.internal.tracer.TracerLiteFacade$tracerLite$2.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((TracerLite.Configuration.Builder) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(TracerLite.Configuration.Builder build) {
                        Intrinsics.checkNotNullParameter(build, "$this$build");
                        build.setOverrideLibToken("xrRYkU895jUPp2YZo1sxmtFadnlX1oHyouadIxpNzAp");
                    }
                }));
                tracerLite.setKey("calls-audiomanager-version", "0.1.1");
                return tracerLite;
            }
        });
        this.crashReport$delegate = LazyKt.lazy(new Function0() { // from class: ru.ok.android.externcalls.sdk.audio.internal.tracer.TracerLiteFacade$crashReport$2
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final TracerCrashReportLite invoke() {
                return new TracerCrashReportLite(this.this$0.getTracerLite(), null, 2, 0 == true ? 1 : 0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TracerLite getTracerLite() {
        return (TracerLite) this.tracerLite$delegate.getValue();
    }

    private final TracerCrashReportLite getCrashReport() {
        return (TracerCrashReportLite) this.crashReport$delegate.getValue();
    }

    public static /* synthetic */ void reportCrash$default(TracerLiteFacade tracerLiteFacade, Throwable th, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        tracerLiteFacade.reportCrash(th, str);
    }

    public final void reportCrash(Throwable cause, String str) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        try {
            getCrashReport().report(cause, str);
        } catch (Throwable th) {
            Log.e("TracerLiteFacade", "Crash report failed", th);
        }
    }

    /* JADX INFO: compiled from: TracerLiteFacade.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

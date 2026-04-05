package ru.ok.tracer.lite.crash.report;

import android.util.Log;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.tracer.base.drop.DropManager;
import ru.ok.tracer.lite.TagsStorageLite;
import ru.ok.tracer.lite.TracerLite;
import ru.ok.tracer.lite.crash.report.upload.CrashUploaderLite;
import ru.ok.tracer.lite.limits.TracerLiteLimits;
import ru.ok.tracer.lite.upload.TracerDropHolder;
import ru.ok.tracer.lite.utils.TracerExecutorsHolder;

/* JADX INFO: compiled from: TracerCrashReportLite.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TracerCrashReportLite {
    private static final Companion Companion = new Companion(null);
    private static final ConcurrentHashMap nonFatalCounters = new ConcurrentHashMap();
    private final Configuration configuration;
    private final TracerLiteLimits limits;
    private final LogStorageLite logStorage;
    private final AtomicInteger nonFatalCounter;
    private final Lazy nonFatalsEnabled$delegate;
    private final TracerLite tracer;
    private volatile boolean tracerIsDisabled;
    private final CrashUploaderLite uploader;

    public TracerCrashReportLite(TracerLite tracer, Configuration configuration) {
        Object objPutIfAbsent;
        Intrinsics.checkNotNullParameter(tracer, "tracer");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.tracer = tracer;
        this.configuration = configuration;
        this.logStorage = new LogStorageLite();
        TracerLiteLimits tracerLiteLimits = TracerLiteLimits.Companion.get(tracer);
        this.limits = tracerLiteLimits;
        this.uploader = new CrashUploaderLite(tracer, tracerLiteLimits);
        this.nonFatalsEnabled$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: ru.ok.tracer.lite.crash.report.TracerCrashReportLite$nonFatalsEnabled$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(this.this$0.configuration.getObfuscatedNonFatalsEnabled$tracer_lite_crash_report_release() || !ObfuscationUtils.isObfuscated() || ObfuscationUtils.hasTracer());
            }
        });
        ConcurrentHashMap concurrentHashMap = nonFatalCounters;
        String libraryPackageName = tracer.getLibraryPackageName();
        Object atomicInteger = concurrentHashMap.get(libraryPackageName);
        if (atomicInteger == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(libraryPackageName, (atomicInteger = new AtomicInteger()))) != null) {
            atomicInteger = objPutIfAbsent;
        }
        this.nonFatalCounter = (AtomicInteger) atomicInteger;
    }

    public /* synthetic */ TracerCrashReportLite(TracerLite tracerLite, Configuration configuration, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(tracerLite, (i & 2) != 0 ? new Configuration.Builder().build() : configuration);
    }

    private final TagsStorageLite getTagsStorage() {
        return TagsStorageLite.Companion.get(this.tracer);
    }

    private final Executor getIoExecutor() {
        return TracerExecutorsHolder.Companion.get(this.tracer).getIoExecutor();
    }

    private final DropManager getDropManager() {
        return TracerDropHolder.Companion.get(this.tracer);
    }

    private final boolean getNonFatalsEnabled() {
        return ((Boolean) this.nonFatalsEnabled$delegate.getValue()).booleanValue();
    }

    public final void report(Throwable e, String str) {
        Intrinsics.checkNotNullParameter(e, "e");
        reportException("NON_FATAL", e, str);
    }

    private final void reportException(final String str, final Throwable th, final String str2) {
        if (this.tracerIsDisabled) {
            Log.d("Tracer", "Tracer is disabled");
            return;
        }
        if (getNonFatalsEnabled()) {
            if (this.limits.isLimited("CRASH_REPORT", null)) {
                Log.e("Tracer", "Feature CRASH_REPORT limited");
                return;
            }
            int iIncrementAndGet = this.nonFatalCounter.incrementAndGet();
            if (iIncrementAndGet > 8) {
                Log.d("Tracer", "Can't handle non fatal exception. Max non fatal count is reached for this session.");
                if (iIncrementAndGet - 8 == 1) {
                    getIoExecutor().execute(new Runnable() { // from class: ru.ok.tracer.lite.crash.report.TracerCrashReportLite$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            TracerCrashReportLite.reportException$lambda$1(this.f$0);
                        }
                    });
                    return;
                }
                return;
            }
            getIoExecutor().execute(new Runnable() { // from class: ru.ok.tracer.lite.crash.report.TracerCrashReportLite$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    TracerCrashReportLite.reportException$lambda$2(this.f$0, str, th, str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reportException$lambda$1(TracerCrashReportLite this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getDropManager().drop("non_fatal", "max_non_fatals_per_session_reached", this$0.nonFatalCounter.getAndSet(8) - 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void reportException$lambda$2(ru.ok.tracer.lite.crash.report.TracerCrashReportLite r6, java.lang.String r7, java.lang.Throwable r8, java.lang.String r9) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "$severity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "$e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            ru.ok.tracer.lite.TracerLite r0 = r6.tracer
            boolean r0 = r0.isDisabled()
            if (r0 == 0) goto L22
            java.lang.String r7 = "Tracer"
            java.lang.String r8 = "Tracer is disabled"
            android.util.Log.d(r7, r8)
            r7 = 1
            r6.tracerIsDisabled = r7
            return
        L22:
            ru.ok.tracer.lite.crash.report.upload.CrashUploaderLite r0 = r6.uploader
            r1 = 0
            if (r9 == 0) goto L43
            java.lang.CharSequence r9 = kotlin.text.StringsKt.trim(r9)
            java.lang.String r9 = r9.toString()
            if (r9 == 0) goto L43
            int r2 = r9.length()
            if (r2 <= 0) goto L38
            goto L39
        L38:
            r9 = r1
        L39:
            if (r9 == 0) goto L43
            r1 = 32
            java.lang.String r9 = kotlin.text.StringsKt.take(r9, r1)
            r3 = r9
            goto L44
        L43:
            r3 = r1
        L44:
            ru.ok.tracer.lite.crash.report.LogStorageLite r9 = r6.logStorage
            java.util.List r4 = r9.getLogs$tracer_lite_crash_report_release()
            ru.ok.tracer.lite.TagsStorageLite r6 = r6.getTagsStorage()
            java.util.List r5 = r6.getTags()
            r1 = r7
            r2 = r8
            r0.upload(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.tracer.lite.crash.report.TracerCrashReportLite.reportException$lambda$2(ru.ok.tracer.lite.crash.report.TracerCrashReportLite, java.lang.String, java.lang.Throwable, java.lang.String):void");
    }

    /* JADX INFO: compiled from: TracerCrashReportLite.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: TracerCrashReportLite.kt */
    public static final class Configuration {
        public static final Companion Companion = new Companion(null);
        private final boolean obfuscatedNonFatalsEnabled;

        public /* synthetic */ Configuration(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Configuration(Builder builder) {
            this.obfuscatedNonFatalsEnabled = builder.getObfuscatedNonFatalsEnabled();
        }

        public final boolean getObfuscatedNonFatalsEnabled$tracer_lite_crash_report_release() {
            return this.obfuscatedNonFatalsEnabled;
        }

        /* JADX INFO: compiled from: TracerCrashReportLite.kt */
        public static final class Builder {
            private boolean obfuscatedNonFatalsEnabled;

            public final boolean getObfuscatedNonFatalsEnabled() {
                return this.obfuscatedNonFatalsEnabled;
            }

            public final Configuration build() {
                return new Configuration(this, null);
            }
        }

        /* JADX INFO: compiled from: TracerCrashReportLite.kt */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }
    }
}

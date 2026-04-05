package ru.ok.tracer.lite.utils;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.tracer.lite.TracerLite;
import ru.ok.tracer.lite.utils.TracerExecutorsHolder;

/* JADX INFO: compiled from: TracerExecutorsHolder.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TracerExecutorsHolder {
    public static final Companion Companion = new Companion(null);
    private final Executor ioExecutor;

    public TracerExecutorsHolder(Executor executor, String libraryPackageName) {
        Intrinsics.checkNotNullParameter(libraryPackageName, "libraryPackageName");
        this.ioExecutor = executor == null ? Companion.createIoExecutor(libraryPackageName) : executor;
    }

    public final Executor getIoExecutor() {
        return this.ioExecutor;
    }

    /* JADX INFO: compiled from: TracerExecutorsHolder.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TracerExecutorsHolder get(TracerLite tracer) {
            Intrinsics.checkNotNullParameter(tracer, "tracer");
            return tracer.getExecutorHolder$tracer_lite_commons_release();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Executor createIoExecutor(final String str) {
            final AtomicInteger atomicInteger = new AtomicInteger(0);
            ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool(new ThreadFactory() { // from class: ru.ok.tracer.lite.utils.TracerExecutorsHolder$Companion$$ExternalSyntheticLambda0
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    return TracerExecutorsHolder.Companion.createIoExecutor$lambda$0(atomicInteger, str, runnable);
                }
            });
            Intrinsics.checkNotNullExpressionValue(executorServiceNewCachedThreadPool, "newCachedThreadPool {\n  …Name-$tid\")\n            }");
            return executorServiceNewCachedThreadPool;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Thread createIoExecutor$lambda$0(AtomicInteger atomicTid, String libraryPackageName, Runnable runnable) {
            Intrinsics.checkNotNullParameter(atomicTid, "$atomicTid");
            Intrinsics.checkNotNullParameter(libraryPackageName, "$libraryPackageName");
            return new Thread(runnable, "tracer-io-" + libraryPackageName + '-' + atomicTid.getAndIncrement());
        }
    }
}

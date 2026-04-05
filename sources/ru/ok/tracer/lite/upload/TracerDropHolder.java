package ru.ok.tracer.lite.upload;

import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.tracer.base.drop.DropManager;
import ru.ok.tracer.lite.TracerLite;
import ru.ok.tracer.lite.TracerLiteFiles;

/* JADX INFO: compiled from: TracerDropHolder.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TracerDropHolder {
    public static final Companion Companion = new Companion(null);
    private final Lazy dropManager$delegate;

    public TracerDropHolder(final Context context, final String libraryPackageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(libraryPackageName, "libraryPackageName");
        this.dropManager$delegate = LazyKt.lazy(new Function0() { // from class: ru.ok.tracer.lite.upload.TracerDropHolder$dropManager$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final DropManager invoke() {
                return new DropManager(FilesKt.resolve(TracerLiteFiles.INSTANCE.getTracerLiteDir$tracer_lite_commons_release(context, libraryPackageName), "drops.json"));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DropManager getDropManager() {
        return (DropManager) this.dropManager$delegate.getValue();
    }

    /* JADX INFO: compiled from: TracerDropHolder.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DropManager get(TracerLite tracerLite) {
            Intrinsics.checkNotNullParameter(tracerLite, "tracerLite");
            return tracerLite.getDropHolder$tracer_lite_commons_release().getDropManager();
        }
    }
}

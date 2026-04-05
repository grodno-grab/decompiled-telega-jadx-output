package ru.ok.tracer.lite.upload;

import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.tracer.base.http.HttpClient;
import ru.ok.tracer.base.http.TracerHttpClientKt;
import ru.ok.tracer.lite.TracerLite;

/* JADX INFO: compiled from: TracerLiteHttpClientHolder.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TracerLiteHttpClientHolder {
    public static final Companion Companion = new Companion(null);
    private final Context context;
    private final Lazy httpClient$delegate;
    private final String libraryPackageName;
    private final int trafficStatsTag;

    public TracerLiteHttpClientHolder(Context context, String libraryPackageName, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(libraryPackageName, "libraryPackageName");
        this.context = context;
        this.libraryPackageName = libraryPackageName;
        this.trafficStatsTag = i;
        this.httpClient$delegate = LazyKt.lazy(new Function0() { // from class: ru.ok.tracer.lite.upload.TracerLiteHttpClientHolder$httpClient$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final HttpClient invoke() {
                return TracerHttpClientKt.createTracerLiteHttpClient(this.this$0.context, this.this$0.libraryPackageName, this.this$0.trafficStatsTag);
            }
        });
    }

    public final HttpClient getHttpClient() {
        return (HttpClient) this.httpClient$delegate.getValue();
    }

    /* JADX INFO: compiled from: TracerLiteHttpClientHolder.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TracerLiteHttpClientHolder get(TracerLite tracer) {
            Intrinsics.checkNotNullParameter(tracer, "tracer");
            return tracer.getHttpClientHolder$tracer_lite_commons_release();
        }
    }
}

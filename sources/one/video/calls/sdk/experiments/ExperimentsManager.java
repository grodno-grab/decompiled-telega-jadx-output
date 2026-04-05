package one.video.calls.sdk.experiments;

import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.CallParams;

/* JADX INFO: compiled from: ExperimentsManager.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class ExperimentsManager {
    public static final Companion Companion = new Companion(null);
    private final Context context;
    private final CallParams.Experiments experiments;

    public ExperimentsManager(CallParams.Experiments experiments, Context context) {
        Intrinsics.checkNotNullParameter(experiments, "experiments");
        Intrinsics.checkNotNullParameter(context, "context");
        this.experiments = experiments;
        this.context = context;
    }

    /* JADX INFO: compiled from: ExperimentsManager.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

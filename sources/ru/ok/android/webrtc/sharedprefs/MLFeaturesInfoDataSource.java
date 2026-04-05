package ru.ok.android.webrtc.sharedprefs;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: loaded from: classes5.dex */
public interface MLFeaturesInfoDataSource extends PersistentDataSource {

    public static final class Impl extends PersistentDataSourceImpl implements MLFeaturesInfoDataSource {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Impl(RTCLog logger, Context context) {
            super(logger, context, "ml_features");
            Intrinsics.checkNotNullParameter(logger, "logger");
            Intrinsics.checkNotNullParameter(context, "context");
        }
    }
}

package ru.ok.android.externcalls.sdk.ml.delegate;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import kotlin.collections.SetsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.ml.config.MLFeaturesConfigProvider;
import ru.ok.android.externcalls.sdk.ml.model.MLFeatureType;
import ru.ok.android.externcalls.sdk.net.DownloadService;
import ru.ok.android.externcalls.sdk.stat.mldownload.MLDownloadStat;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.sharedprefs.MLFeaturesInfoDataSource;

/* JADX INFO: compiled from: KwsFeatureDelegate.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class KwsFeatureDelegate extends MLFeatureDelegate {
    public static final Companion Companion = new Companion(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KwsFeatureDelegate(MLFeaturesInfoDataSource mlFeaturesInfoDataSource, MLFeaturesConfigProvider mlFeaturesConfigProvider, DownloadService downloadService, MLDownloadStat mlDownloadStat, Context context, RTCLog logger) {
        super(mlFeaturesInfoDataSource, mlFeaturesConfigProvider, downloadService, mlDownloadStat, MLFeatureType.WS, "ws_0", logger, context);
        Intrinsics.checkNotNullParameter(mlFeaturesInfoDataSource, "mlFeaturesInfoDataSource");
        Intrinsics.checkNotNullParameter(mlFeaturesConfigProvider, "mlFeaturesConfigProvider");
        Intrinsics.checkNotNullParameter(downloadService, "downloadService");
        Intrinsics.checkNotNullParameter(mlDownloadStat, "mlDownloadStat");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logger, "logger");
    }

    @Override // ru.ok.android.externcalls.sdk.ml.delegate.MLFeatureDelegate
    protected boolean isModelIntegral(File modelDir) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(modelDir, "modelDir");
        if (!modelDir.exists() || !modelDir.isDirectory() || (fileArrListFiles = modelDir.listFiles()) == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        for (File file : fileArrListFiles) {
            Intrinsics.checkNotNull(file);
            arrayList.add(FilesKt.getExtension(file));
        }
        return arrayList.containsAll(SetsKt.setOf((Object[]) new String[]{"tflite", "cfg"}));
    }

    /* JADX INFO: compiled from: KwsFeatureDelegate.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

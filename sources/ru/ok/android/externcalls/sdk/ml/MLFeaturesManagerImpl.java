package ru.ok.android.externcalls.sdk.ml;

import android.content.Context;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.functions.Consumer;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.api.RemoteSettings;
import ru.ok.android.externcalls.sdk.audio.KeywordSpotterManager;
import ru.ok.android.externcalls.sdk.ml.config.KwsFeaturesConfigProviderImpl;
import ru.ok.android.externcalls.sdk.ml.delegate.KwsFeatureDelegate;
import ru.ok.android.externcalls.sdk.ml.model.MLModelCheckResult;
import ru.ok.android.externcalls.sdk.net.DownloadService;
import ru.ok.android.externcalls.sdk.stat.ConversationStats;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.sharedprefs.MLFeaturesInfoDataSource;

/* JADX INFO: compiled from: MLFeaturesManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MLFeaturesManagerImpl implements MLFeaturesManager {
    private final Context context;
    private final ConversationStats conversationStats;
    private final List delegates;
    private final CompositeDisposable disposables;
    private final DownloadService downloadService;
    private final KeywordSpotterManager keywordSpotterManager;
    private final KwsFeaturesConfigProviderImpl kwsConfigProvider;
    private final KwsFeatureDelegate kwsFeatureDelegate;
    private final RTCLog logger;
    private final MLFeaturesInfoDataSource mlFeaturesInfoDataSource;

    public MLFeaturesManagerImpl(MLFeaturesInfoDataSource mlFeaturesInfoDataSource, DownloadService downloadService, Context context, KeywordSpotterManager keywordSpotterManager, RTCLog logger, RemoteSettings settings, ConversationStats conversationStats) {
        Intrinsics.checkNotNullParameter(mlFeaturesInfoDataSource, "mlFeaturesInfoDataSource");
        Intrinsics.checkNotNullParameter(downloadService, "downloadService");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(keywordSpotterManager, "keywordSpotterManager");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(conversationStats, "conversationStats");
        this.mlFeaturesInfoDataSource = mlFeaturesInfoDataSource;
        this.downloadService = downloadService;
        this.context = context;
        this.keywordSpotterManager = keywordSpotterManager;
        this.logger = logger;
        this.conversationStats = conversationStats;
        this.disposables = new CompositeDisposable();
        String str = String.format("android.mlfeatures.%s", Arrays.copyOf(new Object[]{"ws_0"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        KwsFeaturesConfigProviderImpl kwsFeaturesConfigProviderImpl = new KwsFeaturesConfigProviderImpl(settings, logger, str);
        this.kwsConfigProvider = kwsFeaturesConfigProviderImpl;
        KwsFeatureDelegate kwsFeatureDelegate = new KwsFeatureDelegate(mlFeaturesInfoDataSource, kwsFeaturesConfigProviderImpl, downloadService, conversationStats.mlDownloadStat, context, logger);
        this.kwsFeatureDelegate = kwsFeatureDelegate;
        this.delegates = CollectionsKt.listOf(kwsFeatureDelegate);
    }

    @Override // ru.ok.android.externcalls.sdk.ml.MLFeaturesManager
    public void start() {
        this.disposables.add(this.kwsFeatureDelegate.checkModel().subscribe(new Consumer() { // from class: ru.ok.android.externcalls.sdk.ml.MLFeaturesManagerImpl.start.1
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(MLModelCheckResult it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (it instanceof MLModelCheckResult.Disabled) {
                    MLFeaturesManagerImpl.this.setKwsParams(null);
                    return;
                }
                if (it instanceof MLModelCheckResult.Enabled) {
                    MLFeaturesManagerImpl.this.setKwsParams(((MLModelCheckResult.Enabled) it).getFile());
                    if (it instanceof MLModelCheckResult.Enabled.UpdatedModel) {
                        MLModelCheckResult.Enabled.UpdatedModel updatedModel = (MLModelCheckResult.Enabled.UpdatedModel) it;
                        MLFeaturesManagerImpl.this.conversationStats.mlDownloadStat.readyToUse(updatedModel.getVersion(), updatedModel.getDownloadDurationMs());
                    }
                }
            }
        }, new Consumer() { // from class: ru.ok.android.externcalls.sdk.ml.MLFeaturesManagerImpl.start.2
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                MLFeaturesManagerImpl.this.setKwsParams(null);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setKwsParams(File file) {
        this.keywordSpotterManager.setKeywordSpotterParams(new KeywordSpotterManager.KeywordSpotterParams(file != null, file != null ? file.getAbsolutePath() : null));
    }
}

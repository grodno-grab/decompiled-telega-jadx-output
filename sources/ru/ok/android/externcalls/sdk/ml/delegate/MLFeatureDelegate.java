package ru.ok.android.externcalls.sdk.ml.delegate;

import android.content.Context;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.core.SingleSource;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.functions.BiPredicate;
import io.reactivex.rxjava3.functions.Consumer;
import io.reactivex.rxjava3.functions.Function;
import io.reactivex.rxjava3.schedulers.Schedulers;
import java.io.File;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FileAlreadyExistsException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.ml.config.MLFeatureConfig;
import ru.ok.android.externcalls.sdk.ml.config.MLFeaturesConfigProvider;
import ru.ok.android.externcalls.sdk.ml.model.AvailableMLFeatureInfo;
import ru.ok.android.externcalls.sdk.ml.model.MLFeatureType;
import ru.ok.android.externcalls.sdk.ml.model.MLModelCheckResult;
import ru.ok.android.externcalls.sdk.ml.stage.DownloadStage;
import ru.ok.android.externcalls.sdk.ml.stage.SaveNewModelInfoStage;
import ru.ok.android.externcalls.sdk.ml.stage.UnzipStage;
import ru.ok.android.externcalls.sdk.net.DownloadService;
import ru.ok.android.externcalls.sdk.net.FileValidationConfig;
import ru.ok.android.externcalls.sdk.net.internal.DownloadResult;
import ru.ok.android.externcalls.sdk.stat.mldownload.MLDownloadStat;
import ru.ok.android.util.FileUtilKt;
import ru.ok.android.util.Files;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.hash.HashAlgorithm;
import ru.ok.android.webrtc.sharedprefs.MLFeaturesInfoDataSource;

/* JADX INFO: compiled from: MLFeatureDelegate.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class MLFeatureDelegate {
    public static final Companion Companion = new Companion(null);
    private final String actualModelVersion;
    private final Context context;
    private final CompositeDisposable disposables;
    private final DownloadService downloadService;
    private final RTCLog logger;
    private final MLDownloadStat mlDownloadStat;
    private final MLFeaturesConfigProvider mlFeaturesConfigProvider;
    private final MLFeaturesInfoDataSource mlFeaturesInfoDataSource;
    private final MLFeatureType type;

    protected abstract boolean isModelIntegral(File file);

    public MLFeatureDelegate(MLFeaturesInfoDataSource mlFeaturesInfoDataSource, MLFeaturesConfigProvider mlFeaturesConfigProvider, DownloadService downloadService, MLDownloadStat mlDownloadStat, MLFeatureType type, String actualModelVersion, RTCLog logger, Context context) {
        Intrinsics.checkNotNullParameter(mlFeaturesInfoDataSource, "mlFeaturesInfoDataSource");
        Intrinsics.checkNotNullParameter(mlFeaturesConfigProvider, "mlFeaturesConfigProvider");
        Intrinsics.checkNotNullParameter(downloadService, "downloadService");
        Intrinsics.checkNotNullParameter(mlDownloadStat, "mlDownloadStat");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(actualModelVersion, "actualModelVersion");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(context, "context");
        this.mlFeaturesInfoDataSource = mlFeaturesInfoDataSource;
        this.mlFeaturesConfigProvider = mlFeaturesConfigProvider;
        this.downloadService = downloadService;
        this.mlDownloadStat = mlDownloadStat;
        this.type = type;
        this.actualModelVersion = actualModelVersion;
        this.logger = logger;
        this.context = context;
        this.disposables = new CompositeDisposable();
    }

    public final Single checkModel() {
        Single singleFlatMap = fetchConfig().subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).flatMap(new Function() { // from class: ru.ok.android.externcalls.sdk.ml.delegate.MLFeatureDelegate.checkModel.1
            @Override // io.reactivex.rxjava3.functions.Function
            public final SingleSource apply(MLFeatureConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                MLFeatureDelegate.this.logger.log("MLFeatureDelegate", "got ml config " + config);
                if (!config.getEnabled()) {
                    MLFeatureDelegate.this.logger.log("MLFeatureDelegate", "The activation of the " + MLFeatureDelegate.this.type + " has been disabled remotely");
                    Single singleJust = Single.just(MLModelCheckResult.Disabled.INSTANCE);
                    Intrinsics.checkNotNull(singleJust);
                    return singleJust;
                }
                MLModelValidationResult mLModelValidationResultValidateCurrentModel = MLFeatureDelegate.this.validateCurrentModel();
                if (mLModelValidationResultValidateCurrentModel instanceof MLModelValidationResult.NeedUpdate) {
                    MLFeatureDelegate mLFeatureDelegate = MLFeatureDelegate.this;
                    mLFeatureDelegate.log("Current " + mLFeatureDelegate.type + " model is invalid, the update is starting now. Reason: " + ((MLModelValidationResult.NeedUpdate) mLModelValidationResultValidateCurrentModel).getReason());
                    MLFeatureDelegate.this.removeCurrentModel();
                    Single singleDownloadModel = MLFeatureDelegate.this.downloadModel(config);
                    final MLFeatureDelegate mLFeatureDelegate2 = MLFeatureDelegate.this;
                    Single map = singleDownloadModel.map(new Function() { // from class: ru.ok.android.externcalls.sdk.ml.delegate.MLFeatureDelegate.checkModel.1.1
                        @Override // io.reactivex.rxjava3.functions.Function
                        public final UnzipStage apply(DownloadStage p0) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                            return mLFeatureDelegate2.unzipModel(p0);
                        }
                    });
                    final MLFeatureDelegate mLFeatureDelegate3 = MLFeatureDelegate.this;
                    Single singleObserveOn = map.map(new Function() { // from class: ru.ok.android.externcalls.sdk.ml.delegate.MLFeatureDelegate.checkModel.1.2
                        @Override // io.reactivex.rxjava3.functions.Function
                        public final SaveNewModelInfoStage apply(UnzipStage p0) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                            return mLFeatureDelegate3.saveNewModelInfo(p0);
                        }
                    }).observeOn(AndroidSchedulers.mainThread());
                    final MLFeatureDelegate mLFeatureDelegate4 = MLFeatureDelegate.this;
                    Single map2 = singleObserveOn.map(new Function() { // from class: ru.ok.android.externcalls.sdk.ml.delegate.MLFeatureDelegate.checkModel.1.3
                        @Override // io.reactivex.rxjava3.functions.Function
                        public final MLModelCheckResult.Enabled.UpdatedModel apply(SaveNewModelInfoStage it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return new MLModelCheckResult.Enabled.UpdatedModel(it.getFile(), mLFeatureDelegate4.actualModelVersion, it.getDownloadDurationMs());
                        }
                    });
                    final MLFeatureDelegate mLFeatureDelegate5 = MLFeatureDelegate.this;
                    Single singleDoOnSuccess = map2.doOnSuccess(new Consumer() { // from class: ru.ok.android.externcalls.sdk.ml.delegate.MLFeatureDelegate.checkModel.1.4
                        @Override // io.reactivex.rxjava3.functions.Consumer
                        public final void accept(MLModelCheckResult.Enabled.UpdatedModel it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            MLFeatureDelegate mLFeatureDelegate6 = mLFeatureDelegate5;
                            mLFeatureDelegate6.log(mLFeatureDelegate6.type + " ml model updated successfully");
                        }
                    });
                    final MLFeatureDelegate mLFeatureDelegate6 = MLFeatureDelegate.this;
                    Single singleDoOnError = singleDoOnSuccess.doOnError(new Consumer() { // from class: ru.ok.android.externcalls.sdk.ml.delegate.MLFeatureDelegate.checkModel.1.5
                        @Override // io.reactivex.rxjava3.functions.Consumer
                        public final void accept(Throwable it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            MLFeatureDelegate mLFeatureDelegate7 = mLFeatureDelegate6;
                            mLFeatureDelegate7.log("Error during " + mLFeatureDelegate7.type + " ml model update: " + it);
                            mLFeatureDelegate6.mlDownloadStat.error(mLFeatureDelegate6.actualModelVersion, it.getMessage());
                        }
                    });
                    Intrinsics.checkNotNull(singleDoOnError);
                    return singleDoOnError;
                }
                if (!(mLModelValidationResultValidateCurrentModel instanceof MLModelValidationResult.UpToDate)) {
                    throw new NoWhenBranchMatchedException();
                }
                MLFeatureDelegate mLFeatureDelegate7 = MLFeatureDelegate.this;
                mLFeatureDelegate7.log("Current " + mLFeatureDelegate7.type + " model is up to date");
                Single singleJust2 = Single.just(new MLModelCheckResult.Enabled.ExistentModel(((MLModelValidationResult.UpToDate) mLModelValidationResultValidateCurrentModel).getModel()));
                Intrinsics.checkNotNull(singleJust2);
                return singleJust2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "flatMap(...)");
        return singleFlatMap;
    }

    private final String downloadDir() {
        return this.context.getFilesDir() + "/ml_features/" + this.type.getSubDirName();
    }

    private final String fileName() {
        return this.actualModelVersion + ".zip";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MLModelValidationResult validateCurrentModel() {
        AvailableMLFeatureInfo availableMLFeatureInfo = (AvailableMLFeatureInfo) this.mlFeaturesInfoDataSource.get(this.type.getPrefsKey(), AvailableMLFeatureInfo.class);
        if (availableMLFeatureInfo == null) {
            return new MLModelValidationResult.NeedUpdate("There are no available models");
        }
        if (!Intrinsics.areEqual(availableMLFeatureInfo.getVersion(), this.actualModelVersion)) {
            return new MLModelValidationResult.NeedUpdate("The current version is out of date");
        }
        File file = new File(availableMLFeatureInfo.getPath());
        return !isModelIntegral(file) ? new MLModelValidationResult.NeedUpdate("Can not verify model integrity") : new MLModelValidationResult.UpToDate(file);
    }

    private final Single fetchConfig() {
        return this.mlFeaturesConfigProvider.getConfig();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Single downloadModel(MLFeatureConfig mLFeatureConfig) {
        log("Start download " + this.type + " model file. url = " + mLFeatureConfig.getUrl());
        final File file = new File(downloadDir(), fileName());
        Single map = this.downloadService.download(mLFeatureConfig.getUrl(), file, new FileValidationConfig(mLFeatureConfig.getChecksum(), HashAlgorithm.MD5)).retry(new BiPredicate() { // from class: ru.ok.android.externcalls.sdk.ml.delegate.MLFeatureDelegate.downloadModel.1

            /* JADX INFO: renamed from: ru.ok.android.externcalls.sdk.ml.delegate.MLFeatureDelegate$downloadModel$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: MLFeatureDelegate.kt */
            /* synthetic */ class C00641 extends FunctionReferenceImpl implements Function1 {
                C00641(Object obj) {
                    super(1, obj, MLFeatureDelegate.class, "log", "log(Ljava/lang/String;)V", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(String p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    ((MLFeatureDelegate) this.receiver).log(p0);
                }
            }

            @Override // io.reactivex.rxjava3.functions.BiPredicate
            public /* bridge */ /* synthetic */ boolean test(Object obj, Object obj2) {
                return test(((Number) obj).intValue(), (Throwable) obj2);
            }

            public final boolean test(int i, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                boolean z = throwable instanceof FileAlreadyExistsException;
                if (z) {
                    FileUtilKt.deleteSafely(file, new C00641(this));
                }
                return i <= 1 && z;
            }
        }).map(new Function() { // from class: ru.ok.android.externcalls.sdk.ml.delegate.MLFeatureDelegate.downloadModel.2
            @Override // io.reactivex.rxjava3.functions.Function
            public final DownloadStage apply(DownloadResult it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return new DownloadStage(it.getFile(), it.getDownloadDurationMs());
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UnzipStage unzipModel(DownloadStage downloadStage) {
        try {
            log("Start unzipping " + this.type + " model. file " + downloadStage.getFile());
            List listUnzip = Files.unzip(new File(downloadDir()), downloadStage.getFile(), false);
            Intrinsics.checkNotNullExpressionValue(listUnzip, "unzip(...)");
            String str = (String) CollectionsKt.firstOrNull(listUnzip);
            File parentFile = str != null ? new File(downloadDir(), str).getParentFile() : null;
            if (parentFile == null) {
                throw new IllegalStateException("The archive was unpacked incorrectly");
            }
            UnzipStage unzipStage = new UnzipStage(parentFile, downloadStage.getDownloadDurationMs());
            FileUtilKt.deleteSafely(downloadStage.getFile(), new C08721(this));
            return unzipStage;
        } catch (Throwable th) {
            FileUtilKt.deleteSafely(downloadStage.getFile(), new C08721(this));
            throw th;
        }
    }

    /* JADX INFO: renamed from: ru.ok.android.externcalls.sdk.ml.delegate.MLFeatureDelegate$unzipModel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MLFeatureDelegate.kt */
    /* synthetic */ class C08721 extends FunctionReferenceImpl implements Function1 {
        C08721(Object obj) {
            super(1, obj, MLFeatureDelegate.class, "log", "log(Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((MLFeatureDelegate) this.receiver).log(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SaveNewModelInfoStage saveNewModelInfo(UnzipStage unzipStage) {
        log("Saving new " + this.type + " model info");
        MLFeatureType mLFeatureType = this.type;
        String str = this.actualModelVersion;
        String path = unzipStage.getModelDir().getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        this.mlFeaturesInfoDataSource.put(this.type.getPrefsKey(), new AvailableMLFeatureInfo(mLFeatureType, str, path));
        return new SaveNewModelInfoStage(unzipStage.getModelDir(), unzipStage.getDownloadDurationMs());
    }

    private final void clearDir() {
        File[] fileArrListFiles = new File(downloadDir()).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                Intrinsics.checkNotNull(file);
                FileUtilKt.deleteSafely(file, new MLFeatureDelegate$clearDir$1$1(this));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeCurrentModel() {
        this.mlFeaturesInfoDataSource.delete(this.type.getPrefsKey());
        clearDir();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void log(String str) {
        this.logger.log("MLFeatureDelegate", str);
    }

    /* JADX INFO: compiled from: MLFeatureDelegate.kt */
    private interface MLModelValidationResult {

        /* JADX INFO: compiled from: MLFeatureDelegate.kt */
        public static final class UpToDate implements MLModelValidationResult {
            private final File model;

            public UpToDate(File model) {
                Intrinsics.checkNotNullParameter(model, "model");
                this.model = model;
            }

            public final File getModel() {
                return this.model;
            }
        }

        /* JADX INFO: compiled from: MLFeatureDelegate.kt */
        public static final class NeedUpdate implements MLModelValidationResult {
            private final String reason;

            public NeedUpdate(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() {
                return this.reason;
            }
        }
    }

    /* JADX INFO: compiled from: MLFeatureDelegate.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

package ru.ok.android.externcalls.analytics.internal.upload;

import android.content.pm.PackageManager;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.locks.Lock;
import javax.inject.Provider;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.common.BoxedApiValue;
import ru.ok.android.api.core.ApiClient;
import ru.ok.android.api.core.ApiException;
import ru.ok.android.api.core.ApiExecutableRequest;
import ru.ok.android.api.core.ApiInvocationException;
import ru.ok.android.api.core.ApiRequestException;
import ru.ok.android.api.json.JsonSerializeException;
import ru.ok.android.commons.app.ApplicationProvider;
import ru.ok.android.externcalls.analytics.config.CallAnalyticsConfig;
import ru.ok.android.externcalls.analytics.config.EventMetaParamsConfig;
import ru.ok.android.externcalls.analytics.internal.api.CallExternalAnalyticsApiRequest;
import ru.ok.android.externcalls.analytics.internal.api.CallNativeAnalyticsApiRequest;
import ru.ok.android.externcalls.analytics.internal.api.StreamingItemsApiValue;
import ru.ok.android.externcalls.analytics.internal.config.CallAnalyticsConfigStorage;
import ru.ok.android.externcalls.analytics.internal.event.EventChannel;
import ru.ok.android.externcalls.analytics.internal.upload.Uploader;
import ru.ok.android.externcalls.analytics.log.CallAnalyticsLogger;
import ru.ok.android.util.Files;

/* JADX INFO: compiled from: AbstractUploader.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractUploader implements Uploader {
    private static final Companion Companion = new Companion(null);
    private static String appVersionString;
    private final boolean autoDetectContentCompression;
    private final EventChannel channel;
    private volatile Uploader.IdleStateProvider idleState;
    private final boolean isContentCompressed;
    private String lastReportedError;
    private final Lock lock;
    private final String logTag;
    private final CallAnalyticsLogger logger;
    private final Provider storage;

    public AbstractUploader(Provider storage, Lock lock, EventChannel channel, boolean z, boolean z2, String logTag) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        this.storage = storage;
        this.lock = lock;
        this.channel = channel;
        this.isContentCompressed = z;
        this.autoDetectContentCompression = z2;
        this.logTag = logTag;
        this.logger = CallAnalyticsConfigStorage.INSTANCE.getLogger();
    }

    protected final Provider getStorage() {
        return this.storage;
    }

    protected final EventChannel getChannel() {
        return this.channel;
    }

    protected final CallAnalyticsLogger getLogger() {
        return this.logger;
    }

    protected final Uploader.IdleStateProvider getIdleState() {
        return this.idleState;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: AbstractUploader.kt */
    protected static final class UploadResult {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ UploadResult[] $VALUES;
        public static final UploadResult SUCCESS = new UploadResult("SUCCESS", 0);
        public static final UploadResult SKIP = new UploadResult("SKIP", 1);
        public static final UploadResult ERROR = new UploadResult("ERROR", 2);
        public static final UploadResult BAD_CONTENT = new UploadResult("BAD_CONTENT", 3);
        public static final UploadResult RECOVERABLE_ERROR = new UploadResult("RECOVERABLE_ERROR", 4);

        private static final /* synthetic */ UploadResult[] $values() {
            return new UploadResult[]{SUCCESS, SKIP, ERROR, BAD_CONTENT, RECOVERABLE_ERROR};
        }

        public static UploadResult valueOf(String str) {
            return (UploadResult) Enum.valueOf(UploadResult.class, str);
        }

        public static UploadResult[] values() {
            return (UploadResult[]) $VALUES.clone();
        }

        private UploadResult(String str, int i) {
        }

        static {
            UploadResult[] uploadResultArr$values = $values();
            $VALUES = uploadResultArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(uploadResultArr$values);
        }
    }

    @Override // ru.ok.android.externcalls.analytics.internal.upload.Uploader
    public void setIdleStateProvider(Uploader.IdleStateProvider idleStateProvider) {
        this.idleState = idleStateProvider;
    }

    protected final File ensureStorageIsOfCorrectType(boolean z) {
        File file = (File) this.storage.get();
        if (file.exists() && file.isDirectory() != z) {
            try {
                Files.delete(file);
            } catch (IOException unused) {
                this.logger.d(this.logTag, "File " + file.getName() + " isDirectory != " + z + " but can not be deleted");
            }
        }
        Intrinsics.checkNotNull(file);
        return file;
    }

    protected final UploadResult uploadFile(final File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return (UploadResult) withLock(new Function0() { // from class: ru.ok.android.externcalls.analytics.internal.upload.AbstractUploader.uploadFile.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final UploadResult invoke() {
                CallAnalyticsConfig config = CallAnalyticsConfigStorage.INSTANCE.getConfig();
                if (config == null) {
                    AbstractUploader.this.getLogger().d(AbstractUploader.this.logTag, "api not initialized, will retry");
                    return UploadResult.SKIP;
                }
                try {
                    if (file.isFile() && Files.length(file) != 0) {
                        UploadResult uploadResultUploadFileWithContent = AbstractUploader.this.uploadFileWithContent(config.getOkApi().getApiClient(), file);
                        Files.delete(file);
                        return uploadResultUploadFileWithContent;
                    }
                    AbstractUploader.this.getLogger().d(AbstractUploader.this.logTag, "nothing to upload");
                    try {
                        Files.delete(file);
                    } catch (Throwable th) {
                        AbstractUploader.this.getLogger().e(AbstractUploader.this.logTag, "can't delete empty file " + file.getPath(), th);
                    }
                    return UploadResult.SKIP;
                } catch (IOException e) {
                    AbstractUploader.this.getLogger().e(AbstractUploader.this.logTag, "upload failed due to io error", e);
                    return UploadResult.ERROR;
                } catch (ApiException e2) {
                    AbstractUploader.this.getLogger().e(AbstractUploader.this.logTag, "upload failed due to api error", e2);
                    return UploadResult.RECOVERABLE_ERROR;
                }
            }
        });
    }

    protected final Object withLock(Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            this.lock.lock();
            return block.invoke();
        } finally {
            this.lock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UploadResult uploadFileWithContent(ApiClient apiClient, File file) throws ApiInvocationException, IOException {
        boolean zIsCompressed;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            EventChannel eventChannel = this.channel;
            if (this.autoDetectContentCompression) {
                zIsCompressed = Files.isCompressed(file);
            } else {
                zIsCompressed = this.isContentCompressed;
            }
            executeApiMethod(apiClient, eventChannel, new StreamingItemsApiValue(file, zIsCompressed));
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            CallAnalyticsLogger callAnalyticsLogger = this.logger;
            String str = this.logTag;
            String apiMethod = this.channel.getApiMethod();
            String collector = this.channel.getCollector();
            if (collector == null) {
                collector = "-";
            }
            callAnalyticsLogger.d(str, "upload completed, took " + jCurrentTimeMillis2 + "ms. channel=" + apiMethod + ", collector=" + collector);
            return UploadResult.SUCCESS;
        } catch (ApiInvocationException e) {
            int errorCode = e.getErrorCode();
            if (errorCode == 2 || errorCode == 453 || errorCode == 102 || errorCode == 103) {
                this.logger.w(this.logTag, "recoverable invocation error occurred, will retry");
                throw e;
            }
            this.logger.e(this.logTag, "upload failed: " + e.getErrorMessage() + ", removing possibly broken logs");
            return UploadResult.BAD_CONTENT;
        } catch (ApiRequestException e2) {
            this.logger.e(this.logTag, "upload failed: " + e2.getMessage() + ", removing likely broken logs");
            return UploadResult.BAD_CONTENT;
        } catch (JsonSerializeException e3) {
            this.logger.e(this.logTag, "upload failed: " + e3.getMessage() + ", removing likely broken logs");
            return UploadResult.BAD_CONTENT;
        }
    }

    private final void executeApiMethod(ApiClient apiClient, EventChannel eventChannel, BoxedApiValue boxedApiValue) throws ApiInvocationException, IOException {
        ApiExecutableRequest callNativeAnalyticsApiRequest;
        if (eventChannel.isExternal()) {
            callNativeAnalyticsApiRequest = new CallExternalAnalyticsApiRequest(eventChannel.getApiMethod(), eventChannel.getApplication(), eventChannel.getCollector(), eventChannel.getPlatform(), boxedApiValue, CallAnalyticsConfigStorage.INSTANCE.getLogger());
        } else {
            String apiMethod = eventChannel.getApiMethod();
            Companion companion = Companion;
            callNativeAnalyticsApiRequest = new CallNativeAnalyticsApiRequest(apiMethod, companion.getPlatformParam(), companion.getApplicationVersionParams(), "ANDROID", "0.1.1", 1, boxedApiValue, CallAnalyticsConfigStorage.INSTANCE.getLogger());
        }
        try {
            apiClient.execute(callNativeAnalyticsApiRequest);
            this.lastReportedError = null;
        } catch (IOException e) {
            throw e;
        } catch (ApiInvocationException e2) {
            reportApiInvocationError(new UploadException(eventChannel.getApiMethod(), e2));
            throw e2;
        } catch (Throwable th) {
            reportApiInvocationError(new UploadException(eventChannel.getApiMethod(), th));
            throw th;
        }
    }

    private final void reportApiInvocationError(UploadException uploadException) {
        CallAnalyticsLogger logger = CallAnalyticsConfigStorage.INSTANCE.getLogger();
        if (logger == null) {
            return;
        }
        String message = uploadException.getMessage();
        if (Intrinsics.areEqual(this.lastReportedError, message)) {
            String str = this.logTag;
            if (message == null) {
                message = "";
            }
            logger.e(str, message, uploadException);
            return;
        }
        this.lastReportedError = message;
        String str2 = this.logTag;
        if (message == null) {
            message = "";
        }
        logger.report(str2, message, uploadException);
    }

    /* JADX INFO: compiled from: AbstractUploader.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getApplicationVersionParams() throws PackageManager.NameNotFoundException {
            String str = AbstractUploader.appVersionString;
            if (str != null) {
                return str;
            }
            ApplicationProvider.Companion companion = ApplicationProvider.Companion;
            String str2 = companion.getVersionName() + StringUtils.PROCESS_POSTFIX_DELIMITER + companion.getVersionCode();
            Companion unused = AbstractUploader.Companion;
            AbstractUploader.appVersionString = str2;
            return str2;
        }

        public final String getPlatformParam() {
            EventMetaParamsConfig eventMetaParams;
            Function0 appName;
            String str;
            CallAnalyticsConfig config = CallAnalyticsConfigStorage.INSTANCE.getConfig();
            return (config == null || (eventMetaParams = config.getEventMetaParams()) == null || (appName = eventMetaParams.getAppName()) == null || (str = (String) appName.invoke()) == null) ? "debug" : str;
        }
    }
}

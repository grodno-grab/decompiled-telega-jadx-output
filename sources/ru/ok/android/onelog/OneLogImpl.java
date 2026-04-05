package ru.ok.android.onelog;

import java.io.IOException;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import ru.ok.android.api.core.ApiClient;
import ru.ok.android.onelog.OneLogErrorHandler;
import ru.ok.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
public final class OneLogImpl implements OneLogAppender {
    private static OneLogImpl INSTANCE = new OneLogImpl();
    private volatile Provider apiClient;
    private volatile Executor uploadExecutor;
    private volatile int uploadJobId = 15261;
    private volatile long defSilenceMillisToUpload = 15000;
    private volatile long defMaxMillisToUpload = Long.MAX_VALUE;
    private volatile int defFileLengthToUpload = 100000;
    private volatile int defCountToUpload = 500;
    private volatile OneLogErrorHandler errorHandler = new OneLogErrorHandler.Default();

    public boolean getForceFallbackLogs() {
        return false;
    }

    public static OneLogImpl getInstance() {
        return INSTANCE;
    }

    public void attachApiClient(Provider provider) {
        this.apiClient = provider;
    }

    public void setUploadJobId(int i) {
        this.uploadJobId = i;
    }

    int getUploadJobId() {
        return this.uploadJobId;
    }

    long getDefSilenceMillisToUpload() {
        return this.defSilenceMillisToUpload;
    }

    long getDefMaxMillisToUpload() {
        return this.defMaxMillisToUpload;
    }

    int getDefCountToUpload() {
        return this.defCountToUpload;
    }

    int getDefFileLengthToUpload() {
        return this.defFileLengthToUpload;
    }

    public OneLogErrorHandler getErrorHandler() {
        return this.errorHandler;
    }

    ApiClient getApiClient() {
        if (this.apiClient == null) {
            throw new IllegalStateException("ApiClient not attached to Collector");
        }
        ApiClient apiClient = (ApiClient) this.apiClient.get();
        if (apiClient != null) {
            return apiClient;
        }
        throw new IllegalStateException("ApiClient not attached to Collector");
    }

    static void upload(String str) {
        Collector.getInstance(str).upload();
    }

    @Override // ru.ok.android.onelog.OneLogAppender
    public void append(OneLogItem oneLogItem) {
        Collector.getInstance(oneLogItem.collector()).append(oneLogItem);
    }

    @Override // java.io.Flushable
    public void flush() {
        Collector.flushAll();
    }

    void startUpload(final String str) {
        Executor executor = this.uploadExecutor;
        if (executor == null) {
            UploadService.startUpload(str);
        } else {
            executor.execute(new Runnable() { // from class: ru.ok.android.onelog.OneLogImpl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    OneLogImpl.lambda$startUpload$0(str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startUpload$0(String str) {
        try {
            upload(str);
        } catch (IOException e) {
            Logger.e(e, "Cannot upload");
        }
    }
}

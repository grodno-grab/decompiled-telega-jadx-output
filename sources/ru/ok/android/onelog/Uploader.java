package ru.ok.android.onelog;

import android.os.Build;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.locks.Lock;
import javax.inject.Provider;
import ru.ok.android.api.common.BoxedApiValue;
import ru.ok.android.api.core.ApiClient;
import ru.ok.android.api.core.ApiException;
import ru.ok.android.api.core.ApiInvocationException;
import ru.ok.android.api.core.ApiRequestException;
import ru.ok.android.commons.app.ApplicationProvider;
import ru.ok.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
final class Uploader {
    private static String applicationString;
    private static String platformString;
    private final String collector;
    private final Provider file;
    private final Lock lock;

    public Uploader(Provider provider, Lock lock, String str) {
        this.file = provider;
        this.lock = lock;
        this.collector = str;
    }

    public void upload() {
        try {
            ApiClient apiClient = OneLogImpl.getInstance().getApiClient();
            File file = (File) this.file.get();
            try {
                try {
                    this.lock.lock();
                } finally {
                    this.lock.unlock();
                }
            } catch (IOException | ApiException e) {
                Logger.e(e, "upload failed");
            }
            if (!file.exists() || file.length() == 0) {
                Logger.d("nothing to upload");
                return;
            }
            try {
                executeCollector(apiClient, this.collector, new StreamingOneLogItemsApiValue(file));
            } catch (ApiInvocationException e2) {
                int errorCode = e2.getErrorCode();
                if (errorCode != 2 && errorCode != 453 && errorCode != 102 && errorCode != 103) {
                    Logger.e("upload error %s", e2.getErrorMessage());
                    Logger.e("upload failed, removing possibly broken logs");
                } else {
                    Logger.w("recoverable invocation error occurred, will retry");
                    throw e2;
                }
            } catch (ApiRequestException e3) {
                Logger.e("upload error %s", e3.getMessage());
                Logger.e("upload failed, removing likely broken logs");
            }
            Files.delete(file);
        } catch (Exception unused) {
            Logger.d("api not initialized, will retry");
        }
    }

    private static void executeCollector(ApiClient apiClient, String str, BoxedApiValue boxedApiValue) {
        apiClient.execute(new OneLogApiRequest(str, getApplicationParam(), getPlatformParam(), boxedApiValue));
    }

    static String getApplicationParam() {
        String str = applicationString;
        if (str != null) {
            return str;
        }
        String str2 = ApplicationProvider.getPackageName() + StringUtils.PROCESS_POSTFIX_DELIMITER + ApplicationProvider.getVersionName() + StringUtils.PROCESS_POSTFIX_DELIMITER + ApplicationProvider.getVersionCode();
        applicationString = str2;
        return str2;
    }

    static String getPlatformParam() {
        String str = platformString;
        if (str != null) {
            return str;
        }
        String str2 = "android:" + (ApplicationProvider.getApplication().getResources().getConfiguration().smallestScreenWidthDp < 600 ? "phone" : "tablet") + StringUtils.PROCESS_POSTFIX_DELIMITER + Build.VERSION.RELEASE;
        platformString = str2;
        return str2;
    }
}

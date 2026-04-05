package ru.ok.android.externcalls.analytics.internal.upload;

import java.io.File;
import java.util.concurrent.locks.Lock;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.config.CallAnalyticsConfig;
import ru.ok.android.externcalls.analytics.config.UploadConfig;
import ru.ok.android.externcalls.analytics.internal.config.CallAnalyticsConfigStorage;
import ru.ok.android.externcalls.analytics.internal.event.EventChannel;

/* JADX INFO: compiled from: Uploader.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface Uploader {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Uploader.kt */
    public interface IdleStateProvider {
        boolean isIdle();
    }

    static Uploader create(Provider provider, Provider provider2, Lock lock, EventChannel eventChannel, boolean z) {
        return Companion.create(provider, provider2, lock, eventChannel, z);
    }

    File getSink();

    void setIdleStateProvider(IdleStateProvider idleStateProvider);

    void upload();

    /* JADX INFO: compiled from: Uploader.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final Uploader create(Provider looperProvider, Provider uploadFile, Lock uploadLock, EventChannel channel, boolean z) {
            UploadConfig upload;
            UploadConfig upload2;
            UploadConfig upload3;
            UploadConfig upload4;
            Intrinsics.checkNotNullParameter(looperProvider, "looperProvider");
            Intrinsics.checkNotNullParameter(uploadFile, "uploadFile");
            Intrinsics.checkNotNullParameter(uploadLock, "uploadLock");
            Intrinsics.checkNotNullParameter(channel, "channel");
            CallAnalyticsConfigStorage callAnalyticsConfigStorage = CallAnalyticsConfigStorage.INSTANCE;
            CallAnalyticsConfig config = callAnalyticsConfigStorage.getConfig();
            int maxLocalCacheFileCount = (config == null || (upload4 = config.getUpload()) == null) ? 1 : upload4.getMaxLocalCacheFileCount();
            CallAnalyticsConfig config2 = callAnalyticsConfigStorage.getConfig();
            Long timeToUploadNextMs = (config2 == null || (upload3 = config2.getUpload()) == null) ? null : upload3.getTimeToUploadNextMs();
            CallAnalyticsConfig config3 = callAnalyticsConfigStorage.getConfig();
            boolean disableUploadWhenCallIsActive = (config3 == null || (upload2 = config3.getUpload()) == null) ? false : upload2.getDisableUploadWhenCallIsActive();
            CallAnalyticsConfig config4 = callAnalyticsConfigStorage.getConfig();
            boolean autoDetectFileCompression = (config4 == null || (upload = config4.getUpload()) == null) ? false : upload.getAutoDetectFileCompression();
            if (maxLocalCacheFileCount > 1) {
                return new MultiFileUploader(looperProvider, uploadFile, uploadLock, channel, z, autoDetectFileCompression, maxLocalCacheFileCount, timeToUploadNextMs);
            }
            return new SingleFileUploader(uploadFile, uploadLock, channel, disableUploadWhenCallIsActive, autoDetectFileCompression, z);
        }
    }
}

package ru.ok.android.externcalls.analytics.internal.upload;

import java.io.IOException;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.internal.config.CallAnalyticsConfigStorage;
import ru.ok.android.externcalls.analytics.internal.event.EventChannel;
import ru.ok.android.externcalls.analytics.internal.event.EventQueueCollector;

/* JADX INFO: compiled from: UploadStarter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class UploadStarter {
    public static final UploadStarter INSTANCE = new UploadStarter();

    private UploadStarter() {
    }

    public final void startUpload(final EventChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Executor uploadExecutor = CallAnalyticsConfigStorage.INSTANCE.getUpload().getUploadExecutor();
        if (uploadExecutor == null) {
            UploadService.startUpload(channel);
        } else {
            uploadExecutor.execute(new Runnable() { // from class: ru.ok.android.externcalls.analytics.internal.upload.UploadStarter$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    UploadStarter.startUpload$lambda$0(channel);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startUpload$lambda$0(EventChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "$channel");
        try {
            INSTANCE.uploadNew(channel);
        } catch (IOException e) {
            CallAnalyticsConfigStorage.INSTANCE.getLogger().e("UploadStarter", "Cannot upload", e);
        }
    }

    public final void resumeUpload(final EventChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Executor uploadExecutor = CallAnalyticsConfigStorage.INSTANCE.getUpload().getUploadExecutor();
        if (uploadExecutor == null) {
            UploadService.resumeUpload(channel);
        } else {
            uploadExecutor.execute(new Runnable() { // from class: ru.ok.android.externcalls.analytics.internal.upload.UploadStarter$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    UploadStarter.resumeUpload$lambda$1(channel);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resumeUpload$lambda$1(EventChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "$channel");
        try {
            INSTANCE.uploadContinue(channel);
        } catch (IOException e) {
            CallAnalyticsConfigStorage.INSTANCE.getLogger().e("UploadStarter", "Cannot upload", e);
        }
    }

    public final void uploadNew(EventChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        EventQueueCollector.getInstance(channel).grabAndUpload();
    }

    public final void uploadContinue(EventChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        EventQueueCollector.getInstance(channel).uploadGrabbed();
    }
}

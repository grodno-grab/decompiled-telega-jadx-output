package ru.ok.android.externcalls.analytics.internal.upload;

import android.content.Intent;
import android.os.Build;
import androidx.core.app.JobIntentService;
import androidx.core.app.SafeJobIntentService;
import java.io.IOException;
import ru.dahl.messenger.data.entity.ParentalControlListObject;
import ru.ok.android.commons.app.ApplicationProvider;
import ru.ok.android.externcalls.analytics.internal.config.CallAnalyticsConfigStorage;
import ru.ok.android.externcalls.analytics.internal.event.EventChannel;

/* JADX INFO: loaded from: classes5.dex */
public class UploadService extends SafeJobIntentService {
    @Override // androidx.core.app.JobIntentService
    protected void onHandleWork(Intent intent) {
        String action;
        EventChannel eventChannel;
        if (intent == null || (action = intent.getAction()) == null) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                eventChannel = (EventChannel) intent.getParcelableExtra(ParentalControlListObject.TYPE_CHANNEL, EventChannel.class);
            } else {
                eventChannel = (EventChannel) intent.getParcelableExtra(ParentalControlListObject.TYPE_CHANNEL);
            }
            if (eventChannel == null) {
                return;
            }
            CallAnalyticsConfigStorage.INSTANCE.getLogger().d("UploadService", "Handle upload work, channel=" + eventChannel.getKey());
            if (action.equals("ru.ok.android.onelog.action.UPLOAD_NEW")) {
                onHandleUploadNew(eventChannel);
            } else if (action.equals("ru.ok.android.onelog.action.UPLOAD_CONTINUE")) {
                onHandleUploadContinue(eventChannel);
            }
        } catch (Throwable th) {
            try {
                CallAnalyticsConfigStorage.INSTANCE.getLogger().report("UploadService", "Can't start upload job", th);
            } catch (Throwable unused) {
            }
        }
    }

    private void onHandleUploadNew(EventChannel eventChannel) {
        try {
            UploadStarter.INSTANCE.uploadNew(eventChannel);
        } catch (IOException e) {
            CallAnalyticsConfigStorage.INSTANCE.getLogger().e("UploadService", "Cannot upload newly grabbed file", e);
        }
    }

    private void onHandleUploadContinue(EventChannel eventChannel) {
        try {
            UploadStarter.INSTANCE.uploadContinue(eventChannel);
        } catch (IOException e) {
            CallAnalyticsConfigStorage.INSTANCE.getLogger().e("UploadService", "Cannot upload already grabbed file", e);
        }
    }

    public static void startUpload(EventChannel eventChannel) {
        try {
            startUploadImpl(new Intent().setAction("ru.ok.android.onelog.action.UPLOAD_NEW").putExtra(ParentalControlListObject.TYPE_CHANNEL, eventChannel).setClass(ApplicationProvider.getApplication(), UploadService.class));
        } catch (Throwable th) {
            CallAnalyticsConfigStorage.INSTANCE.getLogger().e("UploadService", "Cannot start upload", th);
        }
    }

    public static void resumeUpload(EventChannel eventChannel) {
        try {
            startUploadImpl(new Intent().setAction("ru.ok.android.onelog.action.UPLOAD_CONTINUE").putExtra(ParentalControlListObject.TYPE_CHANNEL, eventChannel).setClass(ApplicationProvider.getApplication(), UploadService.class));
        } catch (Throwable th) {
            CallAnalyticsConfigStorage.INSTANCE.getLogger().e("UploadService", "Cannot resume upload", th);
        }
    }

    private static void startUploadImpl(Intent intent) {
        try {
            JobIntentService.enqueueWork(ApplicationProvider.getApplication(), UploadService.class, CallAnalyticsConfigStorage.INSTANCE.getUpload().getUploadJobId(), intent);
        } catch (SecurityException e) {
            CallAnalyticsConfigStorage.INSTANCE.getLogger().report("UploadService", "Can't start analytics upload", new UploadException(e));
        }
    }
}

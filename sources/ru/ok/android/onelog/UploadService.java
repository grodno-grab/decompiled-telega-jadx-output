package ru.ok.android.onelog;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import androidx.core.app.JobIntentService;
import androidx.core.app.SafeJobIntentService;
import java.io.IOException;
import ru.ok.android.commons.app.ApplicationProvider;
import ru.ok.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class UploadService extends SafeJobIntentService {
    @Override // androidx.core.app.JobIntentService
    protected void onHandleWork(Intent intent) {
        String action;
        if (intent == null || (action = intent.getAction()) == null || !action.equals("ru.ok.android.onelog.action.UPLOAD")) {
            return;
        }
        onHandleUpload(intent.getData().getSchemeSpecificPart());
    }

    private void onHandleUpload(String str) {
        try {
            OneLogImpl.upload(str);
        } catch (IOException e) {
            Logger.e("Cannot upload", e);
        }
    }

    public static void startUpload(String str) {
        Application application = ApplicationProvider.getApplication();
        JobIntentService.enqueueWork(application, UploadService.class, OneLogImpl.getInstance().getUploadJobId(), new Intent().setAction("ru.ok.android.onelog.action.UPLOAD").setData(Uri.fromParts("one-log", str, null)).setClass(application, UploadService.class));
    }
}

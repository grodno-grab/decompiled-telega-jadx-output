package org.telegram.ui.web;

import android.os.AsyncTask;
import androidx.annotation.Keep;
import java.io.File;
import org.telegram.messenger.Utilities;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class HttpGetFileTask extends AsyncTask<String, Void, File> {
    private Utilities.Callback<File> doneCallback;
    private Exception exception;
    private File file;
    private long max_size = -1;
    private String overrideExt;
    private Utilities.Callback<Float> progressCallback;

    public HttpGetFileTask(Utilities.Callback<File> callback, Utilities.Callback<Float> callback2) {
        this.doneCallback = callback;
        this.progressCallback = callback2;
    }

    @Keep
    public HttpGetFileTask setOverrideExtension(String str) {
        this.overrideExt = str;
        return this;
    }

    @Keep
    public HttpGetFileTask setDestFile(File file) {
        this.file = file;
        return this;
    }

    @Keep
    public HttpGetFileTask setMaxSize(long j) {
        this.max_size = j;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:167:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00da, code lost:
    
        r17.file.delete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0127, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x012b, code lost:
    
        if (r17.progressCallback == null) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x012d, code lost:
    
        org.telegram.messenger.AndroidUtilities.runOnUIThread(new org.telegram.ui.web.HttpGetFileTask$$ExternalSyntheticLambda1(r17));
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0135, code lost:
    
        if (r10 == null) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0137, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x013e, code lost:
    
        r15.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0141, code lost:
    
        r11.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0148, code lost:
    
        if (isCancelled() == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x014d, code lost:
    
        return r17.file;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0153 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x015c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0127 A[EDGE_INSN: B:163:0x0127->B:84:0x0127 BREAK  A[LOOP:1: B:52:0x00c4->B:81:0x0121], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007b A[Catch: Exception -> 0x0041, PHI: r7 r10
      0x007b: PHI (r7v4 long) = (r7v1 long), (r7v1 long), (r7v17 long) binds: [B:21:0x0060, B:23:0x0064, B:32:0x0079] A[DONT_GENERATE, DONT_INLINE]
      0x007b: PHI (r10v2 boolean) = (r10v10 boolean), (r10v11 boolean), (r10v8 boolean) binds: [B:21:0x0060, B:23:0x0064, B:32:0x0079] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #14 {Exception -> 0x0041, blocks: (B:9:0x0013, B:11:0x0025, B:14:0x0044, B:18:0x0053, B:20:0x005c, B:24:0x0066, B:33:0x007b, B:37:0x0089, B:39:0x0090, B:41:0x0093, B:43:0x0097, B:47:0x00a8, B:46:0x009c, B:48:0x00b0, B:118:0x0170, B:117:0x016d, B:93:0x0141, B:96:0x014b, B:19:0x0058, B:113:0x0167), top: B:152:0x0013, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0097 A[Catch: Exception -> 0x0041, TryCatch #14 {Exception -> 0x0041, blocks: (B:9:0x0013, B:11:0x0025, B:14:0x0044, B:18:0x0053, B:20:0x005c, B:24:0x0066, B:33:0x007b, B:37:0x0089, B:39:0x0090, B:41:0x0093, B:43:0x0097, B:47:0x00a8, B:46:0x009c, B:48:0x00b0, B:118:0x0170, B:117:0x016d, B:93:0x0141, B:96:0x014b, B:19:0x0058, B:113:0x0167), top: B:152:0x0013, inners: #3 }] */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.io.File doInBackground(java.lang.String... r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.web.HttpGetFileTask.doInBackground(java.lang.String[]):java.io.File");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doInBackground$0(float f) {
        this.progressCallback.run(Float.valueOf(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doInBackground$1() {
        this.progressCallback.run(Float.valueOf(1.0f));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(File file) {
        Utilities.Callback<File> callback = this.doneCallback;
        if (callback != null) {
            if (this.exception == null) {
                callback.run(file);
            } else {
                callback.run(null);
            }
        }
    }
}

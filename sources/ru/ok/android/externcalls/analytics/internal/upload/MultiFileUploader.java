package ru.ok.android.externcalls.analytics.internal.upload;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.Lock;
import javax.inject.Provider;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.ok.android.externcalls.analytics.internal.event.EventChannel;
import ru.ok.android.externcalls.analytics.internal.upload.AbstractUploader;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;
import ru.ok.android.externcalls.analytics.internal.upload.Uploader;
import ru.ok.android.util.Files;

/* JADX INFO: compiled from: MultiFileUploader.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MultiFileUploader extends AbstractUploader {
    private static final Companion Companion = new Companion(null);
    private final int fileCountLimit;
    private final int fileIndexStringLength;
    private final Lazy handler$delegate;
    private final Provider looperProvider;
    private volatile int scaleUpNextUploadTimeout;
    private final Long timeBeforeNextUploadMs;

    /* JADX INFO: compiled from: MultiFileUploader.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AbstractUploader.UploadResult.values().length];
            try {
                iArr[AbstractUploader.UploadResult.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractUploader.UploadResult.RECOVERABLE_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractUploader.UploadResult.SKIP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractUploader.UploadResult.BAD_CONTENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AbstractUploader.UploadResult.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiFileUploader(Provider looperProvider, Provider dir, Lock lock, EventChannel channel, boolean z, boolean z2, int i, Long l) {
        super(dir, lock, channel, z, z2, "CallAnalyticsUploaderV2");
        Intrinsics.checkNotNullParameter(looperProvider, "looperProvider");
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.looperProvider = looperProvider;
        this.fileCountLimit = i;
        this.timeBeforeNextUploadMs = l;
        int i2 = 10;
        if (i <= 10) {
            i2 = 1;
        } else if (i <= 100) {
            i2 = 2;
        } else if (i <= 1000) {
            i2 = 3;
        }
        this.fileIndexStringLength = i2;
        this.scaleUpNextUploadTimeout = 1;
        this.handler$delegate = LazyKt.lazy(new Function0() { // from class: ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader$handler$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Handler invoke() {
                return new Handler((Looper) this.this$0.looperProvider.get(), new MultiFileUploader.LooperCallback(this.this$0));
            }
        });
    }

    private final Handler getHandler() {
        return (Handler) this.handler$delegate.getValue();
    }

    @Override // ru.ok.android.externcalls.analytics.internal.upload.Uploader
    public File getSink() {
        return (File) withLock(new Function0() { // from class: ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader.getSink.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final File invoke() {
                MultiFileUploader.this.ensureStorageIsOfCorrectType(true);
                return MultiFileUploader.this.createNewFile();
            }
        });
    }

    @Override // ru.ok.android.externcalls.analytics.internal.upload.Uploader
    public void upload() {
        Uploader.IdleStateProvider idleState = getIdleState();
        if (idleState != null && !idleState.isIdle()) {
            getLogger().d("CallAnalyticsUploaderV2", "call is not idle, postpone upload");
        } else {
            withLock(new Function0() { // from class: ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader.upload.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m18384invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m18384invoke() {
                    try {
                        MultiFileUploader.this.uploadImpl();
                    } catch (Throwable th) {
                        MultiFileUploader.this.getLogger().report("CallAnalyticsUploaderV2", "Upload failed", new UploadException(MultiFileUploader.this.getChannel().getApiMethod(), th));
                    }
                    MultiFileUploader.scheduleNextUpload$default(MultiFileUploader.this, false, 1, null);
                }
            });
        }
    }

    @Override // ru.ok.android.externcalls.analytics.internal.upload.AbstractUploader, ru.ok.android.externcalls.analytics.internal.upload.Uploader
    public void setIdleStateProvider(Uploader.IdleStateProvider idleStateProvider) {
        Uploader.IdleStateProvider idleState = getIdleState();
        Boolean boolValueOf = idleState != null ? Boolean.valueOf(idleState.isIdle()) : null;
        super.setIdleStateProvider(idleStateProvider);
        try {
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) || idleStateProvider == null || !idleStateProvider.isIdle()) {
                return;
            }
            getHandler().post(new Runnable() { // from class: ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MultiFileUploader.setIdleStateProvider$lambda$0(this.f$0);
                }
            });
        } catch (Throwable th) {
            getLogger().e("CallAnalyticsUploaderV2", "Can't schedule next upload", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setIdleStateProvider$lambda$0(MultiFileUploader this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.scheduleNextUpload(true);
    }

    static /* synthetic */ void scheduleNextUpload$default(MultiFileUploader multiFileUploader, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        multiFileUploader.scheduleNextUpload(z);
    }

    private final void scheduleNextUpload(boolean z) {
        try {
            scheduleNextUploadUnsafe(z);
        } catch (Throwable th) {
            getLogger().e("CallAnalyticsUploaderV2", "Error during upload schedule update", th);
        }
    }

    private final void scheduleNextUploadUnsafe(boolean z) {
        if (!getStorageInfo().getAllFiles().isEmpty()) {
            Handler handler = getHandler();
            if (handler.hasMessages(1001)) {
                return;
            }
            if (z) {
                getLogger().d("CallAnalyticsUploaderV2", "schedule next upload pass now");
                handler.removeMessages(1001);
                handler.sendMessage(handler.obtainMessage(1001));
                return;
            }
            Long l = this.timeBeforeNextUploadMs;
            long jLongValue = (l != null ? l.longValue() : 5000L) * ((long) this.scaleUpNextUploadTimeout);
            getLogger().d("CallAnalyticsUploaderV2", "schedule next upload pass in " + jLongValue + " ms");
            handler.sendMessageDelayed(handler.obtainMessage(1001), jLongValue);
            return;
        }
        getLogger().d("CallAnalyticsUploaderV2", "empty storage, won't schedule new upload");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestContinueUpload() {
        try {
            UploadStarter.INSTANCE.resumeUpload(getChannel());
        } catch (Throwable th) {
            getLogger().e("CallAnalyticsUploaderV2", "Resume upload failed", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean uploadImpl() {
        StorageInfo storageInfo = getStorageInfo();
        File oldestFile = storageInfo.getOldestFile();
        getLogger().d("CallAnalyticsUploaderV2", "Try to upload oldest file first");
        if (oldestFile != null && uploadFileWithResultCheck(oldestFile)) {
            getLogger().d("CallAnalyticsUploaderV2", "Oldest file upload completed: " + oldestFile.getPath());
            return true;
        }
        getLogger().d("CallAnalyticsUploaderV2", "Try to upload first from the list");
        for (File file : storageInfo.getAllFiles()) {
            if (uploadFileWithResultCheck(file)) {
                getLogger().d("CallAnalyticsUploaderV2", "File upload completed: " + file.getPath());
                return true;
            }
        }
        getLogger().d("CallAnalyticsUploaderV2", "No files were uploaded");
        return false;
    }

    private final boolean uploadFileWithResultCheck(File file) {
        int i = WhenMappings.$EnumSwitchMapping$0[uploadFile(file).ordinal()];
        if (i == 1 || i == 2) {
            this.scaleUpNextUploadTimeout = 1;
            return true;
        }
        if (i != 3 && i != 4) {
            if (i == 5) {
                if (this.scaleUpNextUploadTimeout < 6) {
                    this.scaleUpNextUploadTimeout *= 2;
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File createNewFile() {
        return (File) withLock(new Function0() { // from class: ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader.createNewFile.1
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.io.File invoke() {
                /*
                    r7 = this;
                    ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader r0 = ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader.this
                    javax.inject.Provider r0 = r0.getStorage()
                    java.lang.Object r0 = r0.get()
                    java.io.File r0 = (java.io.File) r0
                    ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader r1 = ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader.this
                    ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader$StorageInfo r1 = ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader.access$getStorageInfo(r1)
                    java.util.List r2 = r1.getAllFiles()
                    int r2 = r2.size()
                    ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader r3 = ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader.this
                    int r3 = ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader.access$getFileCountLimit$p(r3)
                    if (r2 < r3) goto L38
                    java.io.File r2 = r1.getOldestFile()
                    if (r2 == 0) goto L33
                    ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader r3 = ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader.this
                    ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader.access$dropOldestFile(r3, r2)
                    java.util.List r2 = ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader.access$getAllFiles(r3)
                    if (r2 != 0) goto L3c
                L33:
                    java.util.List r2 = r1.getAllFiles()
                    goto L3c
                L38:
                    java.util.List r2 = r1.getAllFiles()
                L3c:
                    ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader r1 = ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader.this
                    java.lang.String r1 = ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader.access$calcBestNameForNewFile(r1, r2)
                    ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader r3 = ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader.this
                    ru.ok.android.externcalls.analytics.log.CallAnalyticsLogger r3 = r3.getLogger()
                    java.util.Collection r2 = (java.util.Collection) r2
                    long r4 = ru.ok.android.util.Files.length(r2)
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder
                    r2.<init>()
                    java.lang.String r6 = "Propose new file for upload cache: "
                    r2.append(r6)
                    r2.append(r1)
                    java.lang.String r6 = ", total files size: "
                    r2.append(r6)
                    r2.append(r4)
                    java.lang.String r2 = r2.toString()
                    java.lang.String r4 = "CallAnalyticsUploaderV2"
                    r3.d(r4, r2)
                    java.io.File r2 = new java.io.File
                    r2.<init>(r0, r1)
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader.AnonymousClass1.invoke():java.io.File");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List getAllFiles() {
        List listFilterNotNull;
        File[] fileArrListFiles = ((File) getStorage().get()).listFiles();
        return (fileArrListFiles == null || (listFilterNotNull = ArraysKt.filterNotNull(fileArrListFiles)) == null) ? CollectionsKt.emptyList() : listFilterNotNull;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StorageInfo getStorageInfo() {
        List<File> allFiles = getAllFiles();
        File file = null;
        long jLastModified = 0;
        for (File file2 : allFiles) {
            if (file2.exists() && (file == null || file2.lastModified() < jLastModified)) {
                jLastModified = file2.lastModified();
                file = file2;
            }
        }
        return new StorageInfo(file, allFiles);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dropOldestFile(File file) {
        try {
            Files.delete(file);
            getLogger().d("CallAnalyticsUploaderV2", "Oldest file " + file.getPath() + " dropped");
        } catch (IOException e) {
            getLogger().e("CallAnalyticsUploaderV2", "Oldest file " + file.getPath() + " drop request failed", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String calcBestNameForNewFile(List list) {
        Object next;
        int i = this.fileCountLimit;
        for (int i2 = 0; i2 < i; i2++) {
            String fileNameForIndex = getFileNameForIndex(i2);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(fileNameForIndex, ((File) next).getName())) {
                    break;
                }
            }
            if (next == null) {
                if (!new File((File) getStorage().get(), fileNameForIndex).exists()) {
                    getLogger().d("CallAnalyticsUploaderV2", "Name: " + fileNameForIndex + " not found, provide it");
                    return fileNameForIndex;
                }
                getLogger().d("CallAnalyticsUploaderV2", "Name: " + fileNameForIndex + " not listed but file exists");
            }
        }
        String fileNameForIndex2 = getFileNameForIndex(0);
        getLogger().d("CallAnalyticsUploaderV2", "Nothing found, default to " + fileNameForIndex2);
        return fileNameForIndex2;
    }

    private final String getFileNameForIndex(int i) {
        if (this.fileIndexStringLength > 1) {
            return "chunk_" + StringsKt.padStart(String.valueOf(i), this.fileIndexStringLength, '_');
        }
        return "chunk_" + i;
    }

    /* JADX INFO: compiled from: MultiFileUploader.kt */
    private static final class StorageInfo {
        private final List allFiles;
        private final File oldestFile;

        public StorageInfo(File file, List allFiles) {
            Intrinsics.checkNotNullParameter(allFiles, "allFiles");
            this.oldestFile = file;
            this.allFiles = allFiles;
        }

        public final List getAllFiles() {
            return this.allFiles;
        }

        public final File getOldestFile() {
            return this.oldestFile;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MultiFileUploader.kt */
    static final class LooperCallback implements Handler.Callback {
        private final MultiFileUploader uploader;

        public LooperCallback(MultiFileUploader uploader) {
            Intrinsics.checkNotNullParameter(uploader, "uploader");
            this.uploader = uploader;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.what != 1001) {
                return false;
            }
            this.uploader.requestContinueUpload();
            return true;
        }
    }

    /* JADX INFO: compiled from: MultiFileUploader.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

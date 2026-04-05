package ru.ok.android.externcalls.analytics.internal.upload;

import java.io.File;
import java.util.concurrent.locks.Lock;
import javax.inject.Provider;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.internal.event.EventChannel;
import ru.ok.android.externcalls.analytics.internal.upload.Uploader;

/* JADX INFO: compiled from: SingleFileUploader.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SingleFileUploader extends AbstractUploader {
    public static final Companion Companion = new Companion(null);
    private final boolean disableUploadWhenCallIsActive;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleFileUploader(Provider file, Lock lock, EventChannel channel, boolean z, boolean z2, boolean z3) {
        super(file, lock, channel, z2, z3, "CallAnalyticsUploader");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.disableUploadWhenCallIsActive = z;
    }

    @Override // ru.ok.android.externcalls.analytics.internal.upload.Uploader
    public void upload() {
        Uploader.IdleStateProvider idleState;
        if (this.disableUploadWhenCallIsActive && (idleState = getIdleState()) != null && !idleState.isIdle()) {
            getLogger().d("CallAnalyticsUploader", "call is not idle, postpone upload");
            return;
        }
        try {
            Object obj = getStorage().get();
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            uploadFile((File) obj);
        } catch (Throwable th) {
            getLogger().report("CallAnalyticsUploader", "Upload failed", new UploadException(getChannel().getApiMethod(), th));
        }
    }

    @Override // ru.ok.android.externcalls.analytics.internal.upload.Uploader
    public File getSink() {
        return (File) withLock(new Function0() { // from class: ru.ok.android.externcalls.analytics.internal.upload.SingleFileUploader.getSink.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final File invoke() {
                return SingleFileUploader.this.ensureStorageIsOfCorrectType(false);
            }
        });
    }

    /* JADX INFO: compiled from: SingleFileUploader.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

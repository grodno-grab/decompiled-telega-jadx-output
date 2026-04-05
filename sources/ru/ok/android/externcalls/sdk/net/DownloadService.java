package ru.ok.android.externcalls.sdk.net;

import android.util.Patterns;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.core.SingleEmitter;
import io.reactivex.rxjava3.core.SingleOnSubscribe;
import io.reactivex.rxjava3.schedulers.Schedulers;
import java.io.File;
import java.security.MessageDigest;
import kotlin.Unit;
import kotlin.io.FileAlreadyExistsException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.net.DownloadService;
import ru.ok.android.externcalls.sdk.net.internal.DownloadResult;
import ru.ok.android.util.FileUtilKt;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.hash.HashUtilKt;

/* JADX INFO: compiled from: DownloadService.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface DownloadService {
    Single download(String str, File file, FileValidationConfig fileValidationConfig);

    /* JADX INFO: compiled from: DownloadService.kt */
    public static final class Impl implements DownloadService {
        private static final Companion Companion = new Companion(null);
        private final RTCLog logger;

        public Impl(RTCLog logger) {
            Intrinsics.checkNotNullParameter(logger, "logger");
            this.logger = logger;
        }

        @Override // ru.ok.android.externcalls.sdk.net.DownloadService
        public Single download(final String url, final File dest, final FileValidationConfig fileValidationConfig) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(dest, "dest");
            Single singleSubscribeOn = Single.create(new SingleOnSubscribe() { // from class: ru.ok.android.externcalls.sdk.net.DownloadService$Impl$$ExternalSyntheticLambda0
                @Override // io.reactivex.rxjava3.core.SingleOnSubscribe
                public final void subscribe(SingleEmitter singleEmitter) throws Throwable {
                    DownloadService.Impl.download$lambda$3(url, dest, fileValidationConfig, this, singleEmitter);
                }
            }).subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
            return singleSubscribeOn;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void download$lambda$3(String url, File dest, FileValidationConfig fileValidationConfig, final Impl this$0, SingleEmitter emitter) throws Throwable {
            long jCurrentTimeMillis;
            Intrinsics.checkNotNullParameter(url, "$url");
            Intrinsics.checkNotNullParameter(dest, "$dest");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(emitter, "emitter");
            try {
                if (!Patterns.WEB_URL.matcher(url).matches()) {
                    throw new IllegalArgumentException("Url is invalid " + url);
                }
                if (dest.exists()) {
                    emitter.onError(new FileAlreadyExistsException(dest, null, null, 6, null));
                    return;
                }
                FileUtilKt.ensureDirExist(dest);
                if (fileValidationConfig != null) {
                    MessageDigest messageDigest = MessageDigest.getInstance(fileValidationConfig.getHashAlgorithm().getStringValue());
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    this$0.downloadInner(url, dest, messageDigest);
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                    Intrinsics.checkNotNull(messageDigest);
                    if (!Intrinsics.areEqual(HashUtilKt.checksum(messageDigest), fileValidationConfig.getExpectedChecksum())) {
                        throw new RuntimeException("Downloaded model is corrupted");
                    }
                } else {
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    downloadInner$default(this$0, url, dest, null, 4, null);
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis3;
                }
                emitter.onSuccess(new DownloadResult(dest, jCurrentTimeMillis));
            } catch (Exception e) {
                this$0.logger.log("DownloadService.Impl", "Exception during file downloading. url " + url + ", destination " + dest.getAbsolutePath() + ". " + e);
                FileUtilKt.deleteSafely(dest, new Function1() { // from class: ru.ok.android.externcalls.sdk.net.DownloadService$Impl$download$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((String) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.this$0.logger.log("DownloadService.Impl", it);
                    }
                });
                emitter.onError(e);
            }
        }

        static /* synthetic */ void downloadInner$default(Impl impl, String str, File file, MessageDigest messageDigest, int i, Object obj) throws Throwable {
            if ((i & 4) != 0) {
                messageDigest = null;
            }
            impl.downloadInner(str, file, messageDigest);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0066  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final void downloadInner(java.lang.String r9, java.io.File r10, java.security.MessageDigest r11) throws java.lang.Throwable {
            /*
                r8 = this;
                r0 = 3
                r1 = 1
                r2 = 0
                r3 = 2
                r4 = 0
                if (r11 == 0) goto Ld
                ru.ok.android.webrtc.hash.DigestOutputStream r5 = new ru.ok.android.webrtc.hash.DigestOutputStream
                r5.<init>(r11)
                goto Le
            Ld:
                r5 = r4
            Le:
                java.net.URL r11 = new java.net.URL     // Catch: java.lang.Throwable -> L4c
                r11.<init>(r9)     // Catch: java.lang.Throwable -> L4c
                java.net.URLConnection r9 = r11.openConnection()     // Catch: java.lang.Throwable -> L4c
                java.io.InputStream r11 = r9.getInputStream()     // Catch: java.lang.Throwable -> L48
                java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L45
                r6.<init>(r10)     // Catch: java.lang.Throwable -> L45
                java.io.OutputStream[] r10 = new java.io.OutputStream[r3]     // Catch: java.lang.Throwable -> L43
                r10[r2] = r6     // Catch: java.lang.Throwable -> L43
                r10[r1] = r5     // Catch: java.lang.Throwable -> L43
                ru.ok.android.util.Files.streamCopy(r11, r10)     // Catch: java.lang.Throwable -> L43
                ru.ok.android.util.IOUtil r10 = ru.ok.android.util.IOUtil.INSTANCE
                java.io.Closeable[] r0 = new java.io.Closeable[r0]
                r0[r2] = r11
                r0[r1] = r6
                r0[r3] = r5
                r10.close(r0)
                boolean r10 = r9 instanceof java.net.HttpURLConnection
                if (r10 == 0) goto L3d
                r4 = r9
                java.net.HttpURLConnection r4 = (java.net.HttpURLConnection) r4
            L3d:
                if (r4 == 0) goto L42
                r4.disconnect()
            L42:
                return
            L43:
                r10 = move-exception
                goto L50
            L45:
                r10 = move-exception
                r6 = r4
                goto L50
            L48:
                r10 = move-exception
                r11 = r4
            L4a:
                r6 = r11
                goto L50
            L4c:
                r10 = move-exception
                r9 = r4
                r11 = r9
                goto L4a
            L50:
                ru.ok.android.util.IOUtil r7 = ru.ok.android.util.IOUtil.INSTANCE
                java.io.Closeable[] r0 = new java.io.Closeable[r0]
                r0[r2] = r11
                r0[r1] = r6
                r0[r3] = r5
                r7.close(r0)
                boolean r11 = r9 instanceof java.net.HttpURLConnection
                if (r11 == 0) goto L64
                r4 = r9
                java.net.HttpURLConnection r4 = (java.net.HttpURLConnection) r4
            L64:
                if (r4 == 0) goto L69
                r4.disconnect()
            L69:
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.externcalls.sdk.net.DownloadService.Impl.downloadInner(java.lang.String, java.io.File, java.security.MessageDigest):void");
        }

        /* JADX INFO: compiled from: DownloadService.kt */
        private static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }
    }
}

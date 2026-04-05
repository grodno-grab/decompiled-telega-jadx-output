package com.google.mlkit.nl.languageid.bundled.internal;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.nl.languageid.IdentifiedLanguage;
import com.google.mlkit.nl.languageid.LanguageIdentificationOptions;
import com.google.mlkit.nl.languageid.internal.LanguageIdentifierDelegate;
import java.nio.MappedByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:language-id@@17.0.6 */
/* JADX INFO: loaded from: classes4.dex */
public class ThickLanguageIdentifier implements LanguageIdentifierDelegate {
    private static boolean zba;
    private final Context zbb;
    private long zbc;

    ThickLanguageIdentifier(Context context, LanguageIdentificationOptions languageIdentificationOptions) {
        this.zbb = context;
    }

    private native void nativeDestroy(long j);

    private native IdentifiedLanguage[] nativeIdentifyPossibleLanguages(long j, byte[] bArr, float f);

    private native long nativeInitFromBuffer(MappedByteBuffer mappedByteBuffer, long j);

    public static synchronized void zba() {
        if (zba) {
            return;
        }
        try {
            System.loadLibrary("language_id_l2c_jni");
            zba = true;
        } catch (UnsatisfiedLinkError e) {
            throw new MlKitException("Couldn't load language identification library.", 13, e);
        }
    }

    @Override // com.google.mlkit.nl.languageid.internal.LanguageIdentifierDelegate
    public final List identifyPossibleLanguages(String str, float f) {
        Preconditions.checkState(this.zbc != 0);
        IdentifiedLanguage[] identifiedLanguageArrNativeIdentifyPossibleLanguages = nativeIdentifyPossibleLanguages(this.zbc, str.getBytes(StandardCharsets.UTF_8), f);
        ArrayList arrayList = new ArrayList();
        for (IdentifiedLanguage identifiedLanguage : identifiedLanguageArrNativeIdentifyPossibleLanguages) {
            arrayList.add(new IdentifiedLanguage(identifiedLanguage.getLanguageTag(), identifiedLanguage.getConfidence()));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.mlkit.nl.languageid.internal.LanguageIdentifierDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void init() throws com.google.mlkit.common.MlKitException {
        /*
            r12 = this;
            long r0 = r12.zbc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            com.google.android.gms.common.internal.Preconditions.checkState(r0)
            zba()
            r0 = 13
            android.content.Context r1 = r12.zbb     // Catch: java.io.IOException -> L51
            android.content.res.AssetManager r1 = r1.getAssets()     // Catch: java.io.IOException -> L51
            java.lang.String r4 = "tflite_langid.tflite.jpg"
            android.content.res.AssetFileDescriptor r1 = r1.openFd(r4)     // Catch: java.io.IOException -> L51
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L53
            java.io.FileDescriptor r5 = r1.getFileDescriptor()     // Catch: java.lang.Throwable -> L53
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L53
            java.nio.channels.FileChannel r4 = r4.getChannel()     // Catch: java.lang.Throwable -> L53
            java.nio.channels.FileChannel$MapMode r7 = java.nio.channels.FileChannel.MapMode.READ_ONLY     // Catch: java.lang.Throwable -> L5d
            long r8 = r1.getStartOffset()     // Catch: java.lang.Throwable -> L5d
            long r10 = r1.getDeclaredLength()     // Catch: java.lang.Throwable -> L5d
            r6 = r4
            java.nio.MappedByteBuffer r5 = r6.map(r7, r8, r10)     // Catch: java.lang.Throwable -> L5d
            long r6 = r1.getDeclaredLength()     // Catch: java.lang.Throwable -> L5d
            long r5 = r12.nativeInitFromBuffer(r5, r6)     // Catch: java.lang.Throwable -> L5d
            r12.zbc = r5     // Catch: java.lang.Throwable -> L5d
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 == 0) goto L55
            r4.close()     // Catch: java.lang.Throwable -> L53
            r1.close()     // Catch: java.io.IOException -> L51
            return
        L51:
            r1 = move-exception
            goto L74
        L53:
            r2 = move-exception
            goto L69
        L55:
            com.google.mlkit.common.MlKitException r2 = new com.google.mlkit.common.MlKitException     // Catch: java.lang.Throwable -> L5d
            java.lang.String r3 = "Couldn't load language identification model"
            r2.<init>(r3, r0)     // Catch: java.lang.Throwable -> L5d
            throw r2     // Catch: java.lang.Throwable -> L5d
        L5d:
            r2 = move-exception
            if (r4 == 0) goto L68
            r4.close()     // Catch: java.lang.Throwable -> L64
            goto L68
        L64:
            r3 = move-exception
            r2.addSuppressed(r3)     // Catch: java.lang.Throwable -> L53
        L68:
            throw r2     // Catch: java.lang.Throwable -> L53
        L69:
            if (r1 == 0) goto L73
            r1.close()     // Catch: java.lang.Throwable -> L6f
            goto L73
        L6f:
            r1 = move-exception
            r2.addSuppressed(r1)     // Catch: java.io.IOException -> L51
        L73:
            throw r2     // Catch: java.io.IOException -> L51
        L74:
            com.google.mlkit.common.MlKitException r2 = new com.google.mlkit.common.MlKitException
            java.lang.String r3 = "Couldn't open language identification model file"
            r2.<init>(r3, r0, r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.nl.languageid.bundled.internal.ThickLanguageIdentifier.init():void");
    }

    @Override // com.google.mlkit.nl.languageid.internal.LanguageIdentifierDelegate
    public final void release() {
        long j = this.zbc;
        if (j == 0) {
            return;
        }
        nativeDestroy(j);
        this.zbc = 0L;
    }
}

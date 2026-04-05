package com.google.android.gms.internal.mlkit_vision_subject_segmentation;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-subject-segmentation@@16.0.0-beta1 */
/* JADX INFO: loaded from: classes.dex */
public final class zztx {
    private static zztx zza;

    private zztx() {
    }

    public static synchronized zztx zza() {
        try {
            if (zza == null) {
                zza = new zztx();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }
}

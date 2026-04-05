package com.google.android.gms.internal.mlkit_vision_label;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-image-labeling@@16.0.8 */
/* JADX INFO: loaded from: classes.dex */
public final class zzob {
    private static zzob zza;

    private zzob() {
    }

    public static synchronized zzob zza() {
        try {
            if (zza == null) {
                zza = new zzob();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }
}

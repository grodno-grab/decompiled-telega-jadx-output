package com.google.android.gms.internal.mlkit_vision_label;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-image-labeling@@16.0.8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzbt {
    static Object[] zza(Object[] objArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                throw new NullPointerException("at index " + i2);
            }
        }
        return objArr;
    }
}

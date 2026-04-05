package com.google.android.gms.internal.mlkit_vision_label;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-image-labeling@@16.0.8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzbq {
    static Object zza(Map map, Object obj) {
        map.getClass();
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    static boolean zzb(Map map, Object obj) {
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }
}

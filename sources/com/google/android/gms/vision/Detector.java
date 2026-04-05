package com.google.android.gms.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Detector {
    private final Object zza = new Object();

    public void release() {
        synchronized (this.zza) {
        }
    }
}

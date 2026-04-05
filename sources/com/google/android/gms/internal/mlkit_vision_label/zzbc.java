package com.google.android.gms.internal.mlkit_vision_label;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-image-labeling@@16.0.8 */
/* JADX INFO: loaded from: classes.dex */
final class zzbc extends zzu {
    private final zzbe zza;

    zzbc(zzbe zzbeVar, int i) {
        super(zzbeVar.size(), i);
        this.zza = zzbeVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_label.zzu
    protected final Object zza(int i) {
        return this.zza.get(i);
    }
}

package com.google.android.gms.internal.mlkit_language_id_common;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzs extends zzm {
    private final zzu zza;

    zzs(zzu zzuVar, int i) {
        super(zzuVar.size(), i);
        this.zza = zzuVar;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id_common.zzm
    protected final Object zza(int i) {
        return this.zza.get(i);
    }
}

package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzmw extends zzmu {
    @Override // com.google.android.gms.internal.measurement.zzmu
    final /* synthetic */ int zza(Object obj) {
        return ((zzmx) obj).zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    final /* synthetic */ int zzb(Object obj) {
        return ((zzmx) obj).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    final /* synthetic */ Object zzc(Object obj) {
        zzmx zzmxVar = ((zzkg) obj).zzb;
        if (zzmxVar != zzmx.zzc()) {
            return zzmxVar;
        }
        zzmx zzmxVarZzd = zzmx.zzd();
        zza(obj, zzmxVarZzd);
        return zzmxVarZzd;
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    final /* synthetic */ Object zzd(Object obj) {
        return ((zzkg) obj).zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    final /* synthetic */ Object zza(Object obj, Object obj2) {
        zzmx zzmxVar = (zzmx) obj;
        zzmx zzmxVar2 = (zzmx) obj2;
        if (zzmx.zzc().equals(zzmxVar2)) {
            return zzmxVar;
        }
        if (zzmx.zzc().equals(zzmxVar)) {
            return zzmx.zza(zzmxVar, zzmxVar2);
        }
        return zzmxVar.zza(zzmxVar2);
    }

    zzmw() {
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    final /* synthetic */ void zza(Object obj, int i, zziy zziyVar) {
        ((zzmx) obj).zza((i << 3) | 2, zziyVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    final /* synthetic */ void zzb(Object obj, int i, long j) {
        ((zzmx) obj).zza(i << 3, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    final void zzf(Object obj) {
        ((zzkg) obj).zzb.zze();
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    final /* synthetic */ void zzb(Object obj, Object obj2) {
        zza(obj, (zzmx) obj2);
    }

    private static void zza(Object obj, zzmx zzmxVar) {
        ((zzkg) obj).zzb = zzmxVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    final /* synthetic */ void zzc(Object obj, Object obj2) {
        zza(obj, (zzmx) obj2);
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    final /* synthetic */ void zza(Object obj, zznl zznlVar) {
        ((zzmx) obj).zza(zznlVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    final /* synthetic */ void zzb(Object obj, zznl zznlVar) {
        ((zzmx) obj).zzb(zznlVar);
    }
}

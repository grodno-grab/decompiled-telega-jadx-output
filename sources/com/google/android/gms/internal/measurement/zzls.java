package com.google.android.gms.internal.measurement;

import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzls implements zzme {
    private final zzlm zza;
    private final zzmu zzb;
    private final boolean zzc;
    private final zzjv zzd;

    @Override // com.google.android.gms.internal.measurement.zzme
    public final int zza(Object obj) {
        zzmu zzmuVar = this.zzb;
        int iZzb = zzmuVar.zzb(zzmuVar.zzd(obj));
        return this.zzc ? iZzb + this.zzd.zza(obj).zza() : iZzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final int zzb(Object obj) {
        int iHashCode = this.zzb.zzd(obj).hashCode();
        return this.zzc ? (iHashCode * 53) + this.zzd.zza(obj).hashCode() : iHashCode;
    }

    static zzls zza(zzmu zzmuVar, zzjv zzjvVar, zzlm zzlmVar) {
        return new zzls(zzmuVar, zzjvVar, zzlmVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final Object zza() {
        zzlm zzlmVar = this.zza;
        if (zzlmVar instanceof zzkg) {
            return ((zzkg) zzlmVar).zzci();
        }
        return zzlmVar.zzcm().zzak();
    }

    private zzls(zzmu zzmuVar, zzjv zzjvVar, zzlm zzlmVar) {
        this.zzb = zzmuVar;
        this.zzc = zzjvVar.zza(zzlmVar);
        this.zzd = zzjvVar;
        this.zza = zzlmVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final void zzd(Object obj) {
        this.zzb.zzf(obj);
        this.zzd.zzc(obj);
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final void zza(Object obj, Object obj2) {
        zzmg.zza(this.zzb, obj, obj2);
        if (this.zzc) {
            zzmg.zza(this.zzd, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final void zza(Object obj, byte[] bArr, int i, int i2, zzit zzitVar) {
        zzkg zzkgVar = (zzkg) obj;
        if (zzkgVar.zzb == zzmx.zzc()) {
            zzkgVar.zzb = zzmx.zzd();
        }
        WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final void zza(Object obj, zznl zznlVar) {
        Iterator itZzd = this.zzd.zza(obj).zzd();
        if (itZzd.hasNext()) {
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(((Map.Entry) itZzd.next()).getKey());
            throw null;
        }
        zzmu zzmuVar = this.zzb;
        zzmuVar.zza(zzmuVar.zzd(obj), zznlVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final boolean zzb(Object obj, Object obj2) {
        if (!this.zzb.zzd(obj).equals(this.zzb.zzd(obj2))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zza(obj).equals(this.zzd.zza(obj2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final boolean zze(Object obj) {
        return this.zzd.zza(obj).zzg();
    }
}

package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzpl implements Supplier {
    private static zzpl zza = new zzpl();
    private final Supplier zzb = Suppliers.ofInstance(new zzpn());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzpo) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzpo) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzpo) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzpo) zza.get()).zzc();
    }

    public static boolean zzd() {
        return ((zzpo) zza.get()).zzd();
    }

    public static boolean zze() {
        return ((zzpo) zza.get()).zze();
    }

    public static boolean zzf() {
        return ((zzpo) zza.get()).zzf();
    }

    public static boolean zzg() {
        return ((zzpo) zza.get()).zzg();
    }
}

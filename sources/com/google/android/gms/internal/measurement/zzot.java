package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzot implements Supplier {
    private static zzot zza = new zzot();
    private final Supplier zzb = Suppliers.ofInstance(new zzov());

    public static double zza() {
        return ((zzow) zza.get()).zza();
    }

    public static long zzb() {
        return ((zzow) zza.get()).zzb();
    }

    public static long zzc() {
        return ((zzow) zza.get()).zzc();
    }

    public static long zzd() {
        return ((zzow) zza.get()).zzd();
    }

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzow) this.zzb.get();
    }

    public static String zze() {
        return ((zzow) zza.get()).zze();
    }

    public static boolean zzf() {
        return ((zzow) zza.get()).zzf();
    }
}

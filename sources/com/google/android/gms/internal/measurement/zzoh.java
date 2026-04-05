package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzoh implements Supplier {
    private static zzoh zza = new zzoh();
    private final Supplier zzb = Suppliers.ofInstance(new zzoj());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzok) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzok) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzok) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzok) zza.get()).zzc();
    }

    public static boolean zzd() {
        return ((zzok) zza.get()).zzd();
    }
}

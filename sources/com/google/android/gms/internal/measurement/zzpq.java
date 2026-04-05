package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzpq implements Supplier {
    private static zzpq zza = new zzpq();
    private final Supplier zzb = Suppliers.ofInstance(new zzps());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzpp) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzpp) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzpp) zza.get()).zzb();
    }
}

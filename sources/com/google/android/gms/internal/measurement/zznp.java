package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zznp implements Supplier {
    private static zznp zza = new zznp();
    private final Supplier zzb = Suppliers.ofInstance(new zznr());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzns) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzns) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzns) zza.get()).zzb();
    }
}

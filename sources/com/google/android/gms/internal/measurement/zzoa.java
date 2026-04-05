package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzoa implements Supplier {
    private static zzoa zza = new zzoa();
    private final Supplier zzb = Suppliers.ofInstance(new zzoc());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zznz) this.zzb.get();
    }

    public static boolean zza() {
        return ((zznz) zza.get()).zza();
    }
}

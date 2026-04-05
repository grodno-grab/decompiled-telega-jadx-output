package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zznv implements Supplier {
    private static zznv zza = new zznv();
    private final Supplier zzb = Suppliers.ofInstance(new zznx());

    public static long zza() {
        return ((zzny) zza.get()).zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzny) this.zzb.get();
    }
}

package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzpf implements Supplier {
    private static zzpf zza = new zzpf();
    private final Supplier zzb = Suppliers.ofInstance(new zzph());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzpi) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzpi) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzpi) zza.get()).zzb();
    }
}

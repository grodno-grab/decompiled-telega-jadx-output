package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzom implements Supplier {
    private static zzom zza = new zzom();
    private final Supplier zzb = Suppliers.ofInstance(new zzoo());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzol) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzol) zza.get()).zza();
    }
}

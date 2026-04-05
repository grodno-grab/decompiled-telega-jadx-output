package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzoz implements Supplier {
    private static zzoz zza = new zzoz();
    private final Supplier zzb = Suppliers.ofInstance(new zzpb());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzpc) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzpc) zza.get()).zza();
    }
}

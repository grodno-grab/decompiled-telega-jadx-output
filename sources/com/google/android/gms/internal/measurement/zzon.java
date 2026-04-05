package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzon implements Supplier {
    private static zzon zza = new zzon();
    private final Supplier zzb = Suppliers.ofInstance(new zzop());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzoq) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzoq) zza.get()).zza();
    }
}

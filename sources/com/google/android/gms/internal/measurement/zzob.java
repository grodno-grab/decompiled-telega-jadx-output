package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzob implements Supplier {
    private static zzob zza = new zzob();
    private final Supplier zzb = Suppliers.ofInstance(new zzod());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzoe) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzoe) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzoe) zza.get()).zzb();
    }
}

package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzno implements Supplier {
    private static zzno zza = new zzno();
    private final Supplier zzb = Suppliers.ofInstance(new zznq());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zznn) this.zzb.get();
    }

    public static boolean zza() {
        return ((zznn) zza.get()).zza();
    }
}

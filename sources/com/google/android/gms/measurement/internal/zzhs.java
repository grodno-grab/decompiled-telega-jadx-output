package com.google.android.gms.measurement.internal;

import androidx.collection.LruCache;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzhs extends LruCache {
    private final /* synthetic */ zzhm zza;

    @Override // androidx.collection.LruCache
    protected final /* synthetic */ Object create(Object obj) {
        String str = (String) obj;
        Preconditions.checkNotEmpty(str);
        return zzhm.zza(this.zza, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzhs(zzhm zzhmVar, int i) {
        super(20);
        this.zza = zzhmVar;
    }
}

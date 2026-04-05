package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzgf$zzo;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzov {
    private final String zza;
    private final Map zzb;
    private final zzlu zzc;
    private final zzgf$zzo zzd;

    public final zzlu zza() {
        return this.zzc;
    }

    public final zzgf$zzo zzb() {
        return this.zzd;
    }

    public final String zzc() {
        return this.zza;
    }

    public final Map zzd() {
        Map map = this.zzb;
        return map == null ? Collections.emptyMap() : map;
    }

    zzov(String str, zzlu zzluVar) {
        this(str, Collections.emptyMap(), zzluVar, null);
    }

    zzov(String str, Map map, zzlu zzluVar) {
        this(str, map, zzluVar, null);
    }

    zzov(String str, Map map, zzlu zzluVar, zzgf$zzo zzgf_zzo) {
        this.zza = str;
        this.zzb = map;
        this.zzc = zzluVar;
        this.zzd = zzgf_zzo;
    }
}

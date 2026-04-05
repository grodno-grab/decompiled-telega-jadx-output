package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbb {
    private Map zza = new HashMap();
    private zzbq zzb = new zzbq();

    public final zzaq zza(zzh zzhVar, zzaq zzaqVar) {
        zzg.zza(zzhVar);
        if (!(zzaqVar instanceof zzat)) {
            return zzaqVar;
        }
        zzat zzatVar = (zzat) zzaqVar;
        ArrayList arrayListZzb = zzatVar.zzb();
        String strZza = zzatVar.zza();
        return (this.zza.containsKey(strZza) ? (zzay) this.zza.get(strZza) : this.zzb).zza(strZza, zzhVar, arrayListZzb);
    }

    public zzbb() {
        zza(new zzaw());
        zza(new zzba());
        zza(new zzbc());
        zza(new zzbg());
        zza(new zzbi());
        zza(new zzbo());
        zza(new zzbt());
    }

    private final void zza(zzay zzayVar) {
        Iterator it = zzayVar.zza.iterator();
        while (it.hasNext()) {
            this.zza.put(((zzbv) it.next()).toString(), zzayVar);
        }
    }
}

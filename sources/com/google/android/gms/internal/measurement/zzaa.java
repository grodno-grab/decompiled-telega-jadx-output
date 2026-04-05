package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzaa {
    private final TreeMap zza = new TreeMap();
    private final TreeMap zzb = new TreeMap();

    private static int zza(zzh zzhVar, zzar zzarVar, zzaq zzaqVar) {
        zzaq zzaqVarZza = zzarVar.zza(zzhVar, Collections.singletonList(zzaqVar));
        if (zzaqVarZza instanceof zzai) {
            return zzg.zzb(zzaqVarZza.zze().doubleValue());
        }
        return -1;
    }

    public final void zza(String str, int i, zzar zzarVar, String str2) {
        TreeMap treeMap;
        if ("create".equals(str2)) {
            treeMap = this.zzb;
        } else if ("edit".equals(str2)) {
            treeMap = this.zza;
        } else {
            throw new IllegalStateException("Unknown callback type: " + str2);
        }
        if (treeMap.containsKey(Integer.valueOf(i))) {
            i = ((Integer) treeMap.lastKey()).intValue() + 1;
        }
        treeMap.put(Integer.valueOf(i), zzarVar);
    }

    public final void zza(zzh zzhVar, zzac zzacVar) {
        zzn zznVar = new zzn(zzacVar);
        for (Integer num : this.zza.keySet()) {
            zzad zzadVar = (zzad) zzacVar.zzb().clone();
            int iZza = zza(zzhVar, (zzar) this.zza.get(num), zznVar);
            if (iZza == 2 || iZza == -1) {
                zzacVar.zzb(zzadVar);
            }
        }
        Iterator it = this.zzb.keySet().iterator();
        while (it.hasNext()) {
            zza(zzhVar, (zzar) this.zzb.get((Integer) it.next()), zznVar);
        }
    }
}

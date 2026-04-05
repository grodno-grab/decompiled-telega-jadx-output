package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzj {
    public static zzaq zza(zzgr$zzd zzgr_zzd) {
        if (zzgr_zzd == null) {
            return zzaq.zzc;
        }
        int i = zzi.zza[zzgr_zzd.zzb().ordinal()];
        if (i == 1) {
            return zzgr_zzd.zzj() ? new zzas(zzgr_zzd.zze()) : zzaq.zzj;
        }
        if (i == 2) {
            return zzgr_zzd.zzi() ? new zzai(Double.valueOf(zzgr_zzd.zza())) : new zzai(null);
        }
        if (i == 3) {
            return zzgr_zzd.zzh() ? new zzag(Boolean.valueOf(zzgr_zzd.zzg())) : new zzag(null);
        }
        if (i != 4) {
            if (i == 5) {
                throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
            }
            throw new IllegalStateException("Invalid entity: " + String.valueOf(zzgr_zzd));
        }
        List listZzf = zzgr_zzd.zzf();
        ArrayList arrayList = new ArrayList();
        Iterator it = listZzf.iterator();
        while (it.hasNext()) {
            arrayList.add(zza((zzgr$zzd) it.next()));
        }
        return new zzat(zzgr_zzd.zzd(), arrayList);
    }

    public static zzaq zza(Object obj) {
        if (obj == null) {
            return zzaq.zzd;
        }
        if (obj instanceof String) {
            return new zzas((String) obj);
        }
        if (obj instanceof Double) {
            return new zzai((Double) obj);
        }
        if (obj instanceof Long) {
            return new zzai(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new zzai(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new zzag((Boolean) obj);
        }
        if (obj instanceof Map) {
            zzap zzapVar = new zzap();
            Map map = (Map) obj;
            for (Object string : map.keySet()) {
                zzaq zzaqVarZza = zza(map.get(string));
                if (string != null) {
                    if (!(string instanceof String)) {
                        string = string.toString();
                    }
                    zzapVar.zza((String) string, zzaqVarZza);
                }
            }
            return zzapVar;
        }
        if (obj instanceof List) {
            zzaf zzafVar = new zzaf();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                zzafVar.zza(zza(it.next()));
            }
            return zzafVar;
        }
        throw new IllegalArgumentException("Invalid value type");
    }
}

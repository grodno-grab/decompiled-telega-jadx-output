package com.google.android.gms.internal.measurement;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzja implements Comparator {
    zzja() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        zziy zziyVar = (zziy) obj;
        zziy zziyVar2 = (zziy) obj2;
        zzje zzjeVar = (zzje) zziyVar.iterator();
        zzje zzjeVar2 = (zzje) zziyVar2.iterator();
        while (zzjeVar.hasNext() && zzjeVar2.hasNext()) {
            int iCompare = Integer.compare(zziy.zza(zzjeVar.zza()), zziy.zza(zzjeVar2.zza()));
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Integer.compare(zziyVar.zzb(), zziyVar2.zzb());
    }
}

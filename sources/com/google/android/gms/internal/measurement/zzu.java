package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzu extends zzal {
    private boolean zzk;
    private boolean zzl;
    private final /* synthetic */ zzr zzm;

    @Override // com.google.android.gms.internal.measurement.zzal
    public final zzaq zza(zzh zzhVar, List list) {
        zzg.zzb("log", 1, list);
        if (list.size() == 1) {
            this.zzm.zzk.zza(zzs.INFO, zzhVar.zza((zzaq) list.get(0)).zzf(), Collections.emptyList(), this.zzk, this.zzl);
            return zzaq.zzc;
        }
        zzs zzsVarZza = zzs.zza(zzg.zzb(zzhVar.zza((zzaq) list.get(0)).zze().doubleValue()));
        String strZzf = zzhVar.zza((zzaq) list.get(1)).zzf();
        if (list.size() == 2) {
            this.zzm.zzk.zza(zzsVarZza, strZzf, Collections.emptyList(), this.zzk, this.zzl);
            return zzaq.zzc;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 2; i < Math.min(list.size(), 5); i++) {
            arrayList.add(zzhVar.zza((zzaq) list.get(i)).zzf());
        }
        this.zzm.zzk.zza(zzsVarZza, strZzf, arrayList, this.zzk, this.zzl);
        return zzaq.zzc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzu(zzr zzrVar, boolean z, boolean z2) {
        super("log");
        this.zzm = zzrVar;
        this.zzk = z;
        this.zzl = z2;
    }
}

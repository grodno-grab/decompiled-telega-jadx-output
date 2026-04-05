package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzz extends zzal {
    private final zzl zzk;
    private final Map zzl;

    @Override // com.google.android.gms.internal.measurement.zzal
    public final zzaq zza(zzh zzhVar, List list) {
        zzg.zza("require", 1, list);
        String strZzf = zzhVar.zza((zzaq) list.get(0)).zzf();
        if (this.zzl.containsKey(strZzf)) {
            return (zzaq) this.zzl.get(strZzf);
        }
        zzaq zzaqVarZza = this.zzk.zza(strZzf);
        if (zzaqVarZza instanceof zzal) {
            this.zzl.put(strZzf, (zzal) zzaqVarZza);
        }
        return zzaqVarZza;
    }

    public zzz(zzl zzlVar) {
        super("require");
        this.zzl = new HashMap();
        this.zzk = zzlVar;
    }
}

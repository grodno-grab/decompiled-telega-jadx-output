package com.google.android.gms.measurement.internal;

import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzgf$zzf;
import com.google.android.gms.internal.measurement.zzgf$zzh;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzy {
    private zzgf$zzf zza;
    private Long zzb;
    private long zzc;
    private final /* synthetic */ zzx zzd;

    final zzgf$zzf zza(String str, zzgf$zzf zzgf_zzf) {
        Object obj;
        String strZzg = zzgf_zzf.zzg();
        List listZzh = zzgf_zzf.zzh();
        this.zzd.h_();
        Long l = (Long) zzpj.zzb(zzgf_zzf, "_eid");
        boolean z = l != null;
        if (z && strZzg.equals("_ep")) {
            Preconditions.checkNotNull(l);
            this.zzd.h_();
            strZzg = (String) zzpj.zzb(zzgf_zzf, "_en");
            if (TextUtils.isEmpty(strZzg)) {
                this.zzd.zzj().zzo().zza("Extra parameter without an event name. eventId", l);
                return null;
            }
            if (this.zza == null || this.zzb == null || l.longValue() != this.zzb.longValue()) {
                Pair pairZza = this.zzd.zzh().zza(str, l);
                if (pairZza == null || (obj = pairZza.first) == null) {
                    this.zzd.zzj().zzo().zza("Extra parameter without existing main event. eventName, eventId", strZzg, l);
                    return null;
                }
                this.zza = (zzgf$zzf) obj;
                this.zzc = ((Long) pairZza.second).longValue();
                this.zzd.h_();
                this.zzb = (Long) zzpj.zzb(this.zza, "_eid");
            }
            long j = this.zzc - 1;
            this.zzc = j;
            if (j <= 0) {
                zzar zzarVarZzh = this.zzd.zzh();
                zzarVarZzh.zzv();
                zzarVarZzh.zzj().zzq().zza("Clearing complex main event info. appId", str);
                try {
                    zzarVarZzh.f_().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                } catch (SQLiteException e) {
                    zzarVarZzh.zzj().zzg().zza("Error clearing complex main event", e);
                }
            } else {
                this.zzd.zzh().zza(str, l, this.zzc, this.zza);
            }
            ArrayList arrayList = new ArrayList();
            for (zzgf$zzh zzgf_zzh : this.zza.zzh()) {
                this.zzd.h_();
                if (zzpj.zza(zzgf_zzf, zzgf_zzh.zzg()) == null) {
                    arrayList.add(zzgf_zzh);
                }
            }
            if (arrayList.isEmpty()) {
                this.zzd.zzj().zzo().zza("No unique parameters in main event. eventName", strZzg);
            } else {
                arrayList.addAll(listZzh);
                listZzh = arrayList;
            }
        } else if (z) {
            this.zzb = l;
            this.zza = zzgf_zzf;
            this.zzd.h_();
            long jLongValue = ((Long) zzpj.zza(zzgf_zzf, "_epc", (Object) 0L)).longValue();
            this.zzc = jLongValue;
            if (jLongValue <= 0) {
                this.zzd.zzj().zzo().zza("Complex event with zero extra param count. eventName", strZzg);
            } else {
                this.zzd.zzh().zza(str, (Long) Preconditions.checkNotNull(l), this.zzc, zzgf_zzf);
            }
        }
        return (zzgf$zzf) ((com.google.android.gms.internal.measurement.zzkg) ((zzgf$zzf.zza) zzgf_zzf.zzch()).zza(strZzg).zzd().zza(listZzh).zzaj());
    }

    private zzy(zzx zzxVar) {
        this.zzd = zzxVar;
    }
}

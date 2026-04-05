package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import androidx.collection.LruCache;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.measurement.zzgc$zza;
import com.google.android.gms.internal.measurement.zzgc$zzb;
import com.google.android.gms.internal.measurement.zzgc$zzc;
import com.google.android.gms.internal.measurement.zzgc$zzd;
import com.google.android.gms.internal.measurement.zzgc$zzh;
import com.google.android.gms.internal.measurement.zzgr$zzb;
import com.google.android.gms.internal.measurement.zzgr$zzc;
import com.google.android.gms.measurement.internal.zzjj;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhm extends zzot implements zzak {
    final LruCache zza;
    private final Map zzb;
    private final Map zzc;
    private final Map zzd;
    private final Map zze;
    private final Map zzf;
    private final Map zzh;
    private final com.google.android.gms.internal.measurement.zzv zzi;
    private final Map zzj;
    private final Map zzk;
    private final Map zzl;

    final int zzb(String str, String str2) throws Throwable {
        Integer num;
        zzv();
        zzu(str);
        Map map = (Map) this.zzh.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    @Override // com.google.android.gms.measurement.internal.zzot
    protected final boolean zzc() {
        return false;
    }

    final long zza(String str) throws Throwable {
        String strZza = zza(str, "measurement.account.time_zone_offset_minutes");
        if (TextUtils.isEmpty(strZza)) {
            return 0L;
        }
        try {
            return Long.parseLong(strZza);
        } catch (NumberFormatException e) {
            zzj().zzr().zza("Unable to parse timezone offset. appId", zzgo.zza(str), e);
            return 0L;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    static /* synthetic */ com.google.android.gms.internal.measurement.zzb zza(zzhm zzhmVar, String str) throws Throwable {
        zzhmVar.zzam();
        Preconditions.checkNotEmpty(str);
        if (!zzhmVar.zzk(str)) {
            return null;
        }
        if (zzhmVar.zzf.containsKey(str) && zzhmVar.zzf.get(str) != null) {
            zzhmVar.zza(str, (zzgc$zzd) zzhmVar.zzf.get(str));
        } else {
            zzhmVar.zzu(str);
        }
        return (com.google.android.gms.internal.measurement.zzb) zzhmVar.zza.snapshot().get(str);
    }

    public static /* synthetic */ com.google.android.gms.internal.measurement.zzal zza(zzhm zzhmVar) {
        return new com.google.android.gms.internal.measurement.zzr(zzhmVar.zzi);
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    public final /* bridge */ /* synthetic */ zzx zzg() {
        return super.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ zzaf zzd() {
        return super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzai zze() {
        return super.zze();
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    public final /* bridge */ /* synthetic */ zzar zzh() {
        return super.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzbf zzf() {
        return super.zzf();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzgl zzi() {
        return super.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ zzgo zzj() {
        return super.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzha zzk() {
        return super.zzk();
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    public final /* bridge */ /* synthetic */ zzhm zzm() {
        return super.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ zzhv zzl() {
        return super.zzl();
    }

    final zzjm zza(String str, zzjj.zza zzaVar) {
        zzv();
        zzu(str);
        zzgc$zza zzgc_zzaZzb = zzb(str);
        if (zzgc_zzaZzb == null) {
            return zzjm.UNINITIALIZED;
        }
        for (zzgc$zza.zzb zzbVar : zzgc_zzaZzb.zzf()) {
            if (zza(zzbVar.zzc()) == zzaVar) {
                int i = zzht.zzc[zzbVar.zzb().ordinal()];
                if (i == 1) {
                    return zzjm.DENIED;
                }
                if (i == 2) {
                    return zzjm.GRANTED;
                }
                return zzjm.UNINITIALIZED;
            }
        }
        return zzjm.UNINITIALIZED;
    }

    final zzjj.zza zzb(String str, zzjj.zza zzaVar) {
        zzv();
        zzu(str);
        zzgc$zza zzgc_zzaZzb = zzb(str);
        if (zzgc_zzaZzb == null) {
            return null;
        }
        for (zzgc$zza.zzc zzcVar : zzgc_zzaZzb.zze()) {
            if (zzaVar == zza(zzcVar.zzc())) {
                return zza(zzcVar.zzb());
            }
        }
        return null;
    }

    private static zzjj.zza zza(zzgc$zza.zze zzeVar) {
        int i = zzht.zzb[zzeVar.ordinal()];
        if (i == 1) {
            return zzjj.zza.AD_STORAGE;
        }
        if (i == 2) {
            return zzjj.zza.ANALYTICS_STORAGE;
        }
        if (i == 3) {
            return zzjj.zza.AD_USER_DATA;
        }
        if (i != 4) {
            return null;
        }
        return zzjj.zza.AD_PERSONALIZATION;
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzlp zzn() {
        return super.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    public final /* bridge */ /* synthetic */ zznp zzo() {
        return super.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    public final /* bridge */ /* synthetic */ zzos zzp() {
        return super.zzp();
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    public final /* bridge */ /* synthetic */ zzpj h_() {
        return super.h_();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzpn zzs() {
        return super.zzs();
    }

    final zzgc$zza zzb(String str) throws Throwable {
        zzv();
        zzu(str);
        zzgc$zzd zzgc_zzdZzc = zzc(str);
        if (zzgc_zzdZzc == null || !zzgc_zzdZzc.zzo()) {
            return null;
        }
        return zzgc_zzdZzc.zzd();
    }

    protected final zzgc$zzd zzc(String str) {
        zzam();
        zzv();
        Preconditions.checkNotEmpty(str);
        zzu(str);
        return (zzgc$zzd) this.zzf.get(str);
    }

    private final zzgc$zzd zza(String str, byte[] bArr) {
        if (bArr == null) {
            return zzgc$zzd.zzg();
        }
        try {
            zzgc$zzd zzgc_zzd = (zzgc$zzd) ((com.google.android.gms.internal.measurement.zzkg) ((zzgc$zzd.zza) zzpj.zza(zzgc$zzd.zze(), bArr)).zzaj());
            zzj().zzq().zza("Parsed config. version, gmp_app_id", zzgc_zzd.zzr() ? Long.valueOf(zzgc_zzd.zzc()) : null, zzgc_zzd.zzp() ? zzgc_zzd.zzi() : null);
            return zzgc_zzd;
        } catch (com.google.android.gms.internal.measurement.zzkp e) {
            zzj().zzr().zza("Unable to merge remote config. appId", zzgo.zza(str), e);
            return zzgc$zzd.zzg();
        } catch (RuntimeException e2) {
            zzj().zzr().zza("Unable to merge remote config. appId", zzgo.zza(str), e2);
            return zzgc$zzd.zzg();
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzak
    public final String zza(String str, String str2) throws Throwable {
        zzv();
        zzu(str);
        Map map = (Map) this.zzb.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    protected final String zzd(String str) {
        zzv();
        return (String) this.zzl.get(str);
    }

    protected final String zze(String str) {
        zzv();
        return (String) this.zzk.get(str);
    }

    final String zzf(String str) {
        zzv();
        zzu(str);
        return (String) this.zzj.get(str);
    }

    private static Map zza(zzgc$zzd zzgc_zzd) {
        ArrayMap arrayMap = new ArrayMap();
        if (zzgc_zzd != null) {
            for (zzgc$zzh zzgc_zzh : zzgc_zzd.zzn()) {
                arrayMap.put(zzgc_zzh.zzb(), zzgc_zzh.zzc());
            }
        }
        return arrayMap;
    }

    final Set zzg(String str) {
        zzv();
        zzu(str);
        return (Set) this.zzc.get(str);
    }

    final SortedSet zzh(String str) {
        zzv();
        zzu(str);
        TreeSet treeSet = new TreeSet();
        zzgc$zza zzgc_zzaZzb = zzb(str);
        if (zzgc_zzaZzb == null) {
            return treeSet;
        }
        Iterator it = zzgc_zzaZzb.zzc().iterator();
        while (it.hasNext()) {
            treeSet.add(((zzgc$zza.zzf) it.next()).zzb());
        }
        return treeSet;
    }

    zzhm(zzou zzouVar) {
        super(zzouVar);
        this.zzb = new ArrayMap();
        this.zzc = new ArrayMap();
        this.zzd = new ArrayMap();
        this.zze = new ArrayMap();
        this.zzf = new ArrayMap();
        this.zzj = new ArrayMap();
        this.zzk = new ArrayMap();
        this.zzl = new ArrayMap();
        this.zzh = new ArrayMap();
        this.zza = new zzhs(this, 20);
        this.zzi = new zzhr(this);
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzt() {
        super.zzt();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzu() {
        super.zzu();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzv() {
        super.zzv();
    }

    protected final void zzi(String str) {
        zzv();
        this.zzk.put(str, null);
    }

    private final void zza(String str, zzgc$zzd.zza zzaVar) {
        HashSet hashSet = new HashSet();
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = new ArrayMap();
        ArrayMap arrayMap3 = new ArrayMap();
        if (zzaVar != null) {
            Iterator it = zzaVar.zze().iterator();
            while (it.hasNext()) {
                hashSet.add(((zzgc$zzb) it.next()).zzb());
            }
            for (int i = 0; i < zzaVar.zza(); i++) {
                zzgc$zzc.zza zzaVarZza = (zzgc$zzc.zza) zzaVar.zza(i).zzch();
                if (zzaVarZza.zzb().isEmpty()) {
                    zzj().zzr().zza("EventConfig contained null event name");
                } else {
                    String strZzb = zzaVarZza.zzb();
                    String strZzb2 = zzjp.zzb(zzaVarZza.zzb());
                    if (!TextUtils.isEmpty(strZzb2)) {
                        zzaVarZza = zzaVarZza.zza(strZzb2);
                        zzaVar.zza(i, zzaVarZza);
                    }
                    if (zzaVarZza.zze() && zzaVarZza.zzc()) {
                        arrayMap.put(strZzb, Boolean.TRUE);
                    }
                    if (zzaVarZza.zzf() && zzaVarZza.zzd()) {
                        arrayMap2.put(zzaVarZza.zzb(), Boolean.TRUE);
                    }
                    if (zzaVarZza.zzg()) {
                        if (zzaVarZza.zza() < 2 || zzaVarZza.zza() > 65535) {
                            zzj().zzr().zza("Invalid sampling rate. Event name, sample rate", zzaVarZza.zzb(), Integer.valueOf(zzaVarZza.zza()));
                        } else {
                            arrayMap3.put(zzaVarZza.zzb(), Integer.valueOf(zzaVarZza.zza()));
                        }
                    }
                }
            }
        }
        this.zzc.put(str, hashSet);
        this.zzd.put(str, arrayMap);
        this.zze.put(str, arrayMap2);
        this.zzh.put(str, arrayMap3);
    }

    private final void zzu(String str) throws Throwable {
        zzam();
        zzv();
        Preconditions.checkNotEmpty(str);
        if (this.zzf.get(str) == null) {
            zzat zzatVarZze = zzh().zze(str);
            if (zzatVarZze == null) {
                this.zzb.put(str, null);
                this.zzd.put(str, null);
                this.zzc.put(str, null);
                this.zze.put(str, null);
                this.zzf.put(str, null);
                this.zzj.put(str, null);
                this.zzk.put(str, null);
                this.zzl.put(str, null);
                this.zzh.put(str, null);
                return;
            }
            zzgc$zzd.zza zzaVar = (zzgc$zzd.zza) zza(str, zzatVarZze.zza).zzch();
            zza(str, zzaVar);
            this.zzb.put(str, zza((zzgc$zzd) ((com.google.android.gms.internal.measurement.zzkg) zzaVar.zzaj())));
            this.zzf.put(str, (zzgc$zzd) ((com.google.android.gms.internal.measurement.zzkg) zzaVar.zzaj()));
            zza(str, (zzgc$zzd) ((com.google.android.gms.internal.measurement.zzkg) zzaVar.zzaj()));
            this.zzj.put(str, zzaVar.zzc());
            this.zzk.put(str, zzatVarZze.zzb);
            this.zzl.put(str, zzatVarZze.zzc);
        }
    }

    private final void zza(final String str, zzgc$zzd zzgc_zzd) {
        if (zzgc_zzd.zza() == 0) {
            this.zza.remove(str);
            return;
        }
        zzj().zzq().zza("EES programs found", Integer.valueOf(zzgc_zzd.zza()));
        zzgr$zzc zzgr_zzc = (zzgr$zzc) zzgc_zzd.zzm().get(0);
        try {
            com.google.android.gms.internal.measurement.zzb zzbVar = new com.google.android.gms.internal.measurement.zzb();
            zzbVar.zza("internal.remoteConfig", new Callable() { // from class: com.google.android.gms.measurement.internal.zzho
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new com.google.android.gms.internal.measurement.zzm("internal.remoteConfig", new zzhu(this.zza, str));
                }
            });
            zzbVar.zza("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.zzhn
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    final zzhm zzhmVar = this.zza;
                    final String str2 = str;
                    return new com.google.android.gms.internal.measurement.zzx("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.zzhp
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            zzhm zzhmVar2 = zzhmVar;
                            String str3 = str2;
                            zzh zzhVarZzd = zzhmVar2.zzh().zzd(str3);
                            HashMap map = new HashMap();
                            map.put("platform", ConstantDeviceInfo.APP_PLATFORM);
                            map.put("package_name", str3);
                            map.put("gmp_version", 114010L);
                            if (zzhVarZzd != null) {
                                String strZzaf = zzhVarZzd.zzaf();
                                if (strZzaf != null) {
                                    map.put("app_version", strZzaf);
                                }
                                map.put("app_version_int", Long.valueOf(zzhVarZzd.zze()));
                                map.put("dynamite_version", Long.valueOf(zzhVarZzd.zzo()));
                            }
                            return map;
                        }
                    });
                }
            });
            zzbVar.zza("internal.logger", new Callable() { // from class: com.google.android.gms.measurement.internal.zzhq
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return zzhm.zza(this.zza);
                }
            });
            zzbVar.zza(zzgr_zzc);
            this.zza.put(str, zzbVar);
            zzj().zzq().zza("EES program loaded for appId, activities", str, Integer.valueOf(zzgr_zzc.zza().zza()));
            Iterator it = zzgr_zzc.zza().zzd().iterator();
            while (it.hasNext()) {
                zzj().zzq().zza("EES program activity", ((zzgr$zzb) it.next()).zzb());
            }
        } catch (com.google.android.gms.internal.measurement.zzc unused) {
            zzj().zzg().zza("Failed to load EES program. appId", str);
        }
    }

    final void zzj(String str) {
        zzv();
        this.zzf.remove(str);
    }

    public final boolean zzk(String str) {
        zzgc$zzd zzgc_zzd;
        return (TextUtils.isEmpty(str) || (zzgc_zzd = (zzgc$zzd) this.zzf.get(str)) == null || zzgc_zzd.zza() == 0) ? false : true;
    }

    final boolean zzl(String str) {
        return "1".equals(zza(str, "measurement.upload.blacklist_internal"));
    }

    final boolean zzc(String str, zzjj.zza zzaVar) throws Throwable {
        zzv();
        zzu(str);
        zzgc$zza zzgc_zzaZzb = zzb(str);
        if (zzgc_zzaZzb == null) {
            return false;
        }
        Iterator it = zzgc_zzaZzb.zzd().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            zzgc$zza.zzb zzbVar = (zzgc$zza.zzb) it.next();
            if (zzaVar == zza(zzbVar.zzc())) {
                if (zzbVar.zzb() == zzgc$zza.zzd.GRANTED) {
                    return true;
                }
            }
        }
        return false;
    }

    final boolean zzm(String str) {
        zzv();
        zzu(str);
        zzgc$zza zzgc_zzaZzb = zzb(str);
        return zzgc_zzaZzb == null || !zzgc_zzaZzb.zzh() || zzgc_zzaZzb.zzg();
    }

    final boolean zzc(String str, String str2) throws Throwable {
        Boolean bool;
        zzv();
        zzu(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.zze.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final boolean zzd(String str, String str2) throws Throwable {
        Boolean bool;
        zzv();
        zzu(str);
        if (zzl(str) && zzpn.zzf(str2)) {
            return true;
        }
        if (zzn(str) && zzpn.zzg(str2)) {
            return true;
        }
        Map map = (Map) this.zzd.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final boolean zzn(String str) {
        return "1".equals(zza(str, "measurement.upload.blacklist_public"));
    }

    protected final boolean zza(String str, byte[] bArr, String str2, String str3) {
        zzam();
        zzv();
        Preconditions.checkNotEmpty(str);
        zzgc$zzd.zza zzaVar = (zzgc$zzd.zza) zza(str, bArr).zzch();
        if (zzaVar == null) {
            return false;
        }
        zza(str, zzaVar);
        zza(str, (zzgc$zzd) ((com.google.android.gms.internal.measurement.zzkg) zzaVar.zzaj()));
        this.zzf.put(str, (zzgc$zzd) ((com.google.android.gms.internal.measurement.zzkg) zzaVar.zzaj()));
        this.zzj.put(str, zzaVar.zzc());
        this.zzk.put(str, str2);
        this.zzl.put(str, str3);
        this.zzb.put(str, zza((zzgc$zzd) ((com.google.android.gms.internal.measurement.zzkg) zzaVar.zzaj())));
        zzh().zza(str, new ArrayList(zzaVar.zzd()));
        try {
            zzaVar.zzb();
            bArr = ((zzgc$zzd) ((com.google.android.gms.internal.measurement.zzkg) zzaVar.zzaj())).zzce();
        } catch (RuntimeException e) {
            zzj().zzr().zza("Unable to serialize reduced-size config. Storing full config instead. appId", zzgo.zza(str), e);
        }
        zzar zzarVarZzh = zzh();
        Preconditions.checkNotEmpty(str);
        zzarVarZzh.zzv();
        zzarVarZzh.zzam();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        contentValues.put("e_tag", str3);
        try {
            if (zzarVarZzh.f_().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                zzarVarZzh.zzj().zzg().zza("Failed to update remote config (got 0). appId", zzgo.zza(str));
            }
        } catch (SQLiteException e2) {
            zzarVarZzh.zzj().zzg().zza("Error storing remote config. appId", zzgo.zza(str), e2);
        }
        this.zzf.put(str, (zzgc$zzd) ((com.google.android.gms.internal.measurement.zzkg) zzaVar.zzaj()));
        return true;
    }

    final boolean zzo(String str) throws Throwable {
        zzv();
        zzu(str);
        return this.zzc.get(str) != null && ((Set) this.zzc.get(str)).contains("app_instance_id");
    }

    final boolean zzp(String str) throws Throwable {
        zzv();
        zzu(str);
        if (this.zzc.get(str) != null) {
            return ((Set) this.zzc.get(str)).contains("device_model") || ((Set) this.zzc.get(str)).contains("device_info");
        }
        return false;
    }

    final boolean zzq(String str) throws Throwable {
        zzv();
        zzu(str);
        return this.zzc.get(str) != null && ((Set) this.zzc.get(str)).contains("enhanced_user_id");
    }

    final boolean zzr(String str) throws Throwable {
        zzv();
        zzu(str);
        return this.zzc.get(str) != null && ((Set) this.zzc.get(str)).contains("google_signals");
    }

    final boolean zzs(String str) throws Throwable {
        zzv();
        zzu(str);
        if (this.zzc.get(str) != null) {
            return ((Set) this.zzc.get(str)).contains(CommonUrlParts.OS_VERSION) || ((Set) this.zzc.get(str)).contains("device_info");
        }
        return false;
    }

    final boolean zzt(String str) throws Throwable {
        zzv();
        zzu(str);
        return this.zzc.get(str) != null && ((Set) this.zzc.get(str)).contains("user_id");
    }
}

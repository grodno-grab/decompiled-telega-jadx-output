package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzjj;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbd {
    private static final zzbd zza = new zzbd(null, 100);
    private final int zzb;
    private final String zzc;
    private final Boolean zzd;
    private final String zze;
    private final EnumMap zzf;

    public final int zza() {
        return this.zzb;
    }

    public final int hashCode() {
        Boolean bool = this.zzd;
        int i = bool == null ? 3 : bool == Boolean.TRUE ? 7 : 13;
        String str = this.zze;
        return this.zzc.hashCode() + (i * 29) + ((str == null ? 17 : str.hashCode()) * 137);
    }

    public final Bundle zzb() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.zzf.entrySet()) {
            String strZzb = zzjj.zzb((zzjm) entry.getValue());
            if (strZzb != null) {
                bundle.putString(((zzjj.zza) entry.getKey()).zze, strZzb);
            }
        }
        Boolean bool = this.zzd;
        if (bool != null) {
            bundle.putString("is_dma_region", bool.toString());
        }
        String str = this.zze;
        if (str != null) {
            bundle.putString("cps_display_str", str);
        }
        return bundle;
    }

    public static zzbd zza(Bundle bundle, int i) {
        if (bundle == null) {
            return new zzbd(null, i);
        }
        EnumMap enumMap = new EnumMap(zzjj.zza.class);
        for (zzjj.zza zzaVar : zzjl.DMA.zza()) {
            enumMap.put(zzaVar, zzjj.zza(bundle.getString(zzaVar.zze)));
        }
        return new zzbd(enumMap, i, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    static zzbd zza(zzjm zzjmVar, int i) {
        EnumMap enumMap = new EnumMap(zzjj.zza.class);
        enumMap.put(zzjj.zza.AD_USER_DATA, zzjmVar);
        return new zzbd(enumMap, -10, (Boolean) null, (String) null);
    }

    public static zzbd zza(String str) {
        if (str == null || str.length() <= 0) {
            return zza;
        }
        String[] strArrSplit = str.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
        int i = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(zzjj.zza.class);
        zzjj.zza[] zzaVarArrZza = zzjl.DMA.zza();
        int length = zzaVarArrZza.length;
        int i2 = 1;
        int i3 = 0;
        while (i3 < length) {
            enumMap.put(zzaVarArrZza[i3], zzjj.zza(strArrSplit[i2].charAt(0)));
            i3++;
            i2++;
        }
        return new zzbd(enumMap, i, (Boolean) null, (String) null);
    }

    public final zzjm zzc() {
        zzjm zzjmVar = (zzjm) this.zzf.get(zzjj.zza.AD_USER_DATA);
        return zzjmVar == null ? zzjm.UNINITIALIZED : zzjmVar;
    }

    public static Boolean zza(Bundle bundle) {
        zzjm zzjmVarZza;
        if (bundle == null || (zzjmVarZza = zzjj.zza(bundle.getString("ad_personalization"))) == null) {
            return null;
        }
        int i = zzbc.zza[zzjmVarZza.ordinal()];
        if (i == 3) {
            return Boolean.FALSE;
        }
        if (i != 4) {
            return null;
        }
        return Boolean.TRUE;
    }

    public final Boolean zzd() {
        return this.zzd;
    }

    private final String zzh() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.zzb);
        for (zzjj.zza zzaVar : zzjl.DMA.zza()) {
            sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb.append(zzjj.zza((zzjm) this.zzf.get(zzaVar)));
        }
        return sb.toString();
    }

    public final String zze() {
        return this.zze;
    }

    public final String zzf() {
        return this.zzc;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(zzjj.zza(this.zzb));
        for (zzjj.zza zzaVar : zzjl.DMA.zza()) {
            sb.append(StringUtils.COMMA);
            sb.append(zzaVar.zze);
            sb.append("=");
            zzjm zzjmVar = (zzjm) this.zzf.get(zzaVar);
            if (zzjmVar == null) {
                sb.append("uninitialized");
            } else {
                int i = zzbc.zza[zzjmVar.ordinal()];
                if (i == 1) {
                    sb.append("uninitialized");
                } else if (i == 2) {
                    sb.append("eu_consent_policy");
                } else if (i == 3) {
                    sb.append("denied");
                } else if (i == 4) {
                    sb.append("granted");
                }
            }
        }
        if (this.zzd != null) {
            sb.append(",isDmaRegion=");
            sb.append(this.zzd);
        }
        if (this.zze != null) {
            sb.append(",cpsDisplayStr=");
            sb.append(this.zze);
        }
        return sb.toString();
    }

    zzbd(Boolean bool, int i) {
        this((Boolean) null, i, (Boolean) null, (String) null);
    }

    zzbd(Boolean bool, int i, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(zzjj.zza.class);
        this.zzf = enumMap;
        enumMap.put(zzjj.zza.AD_USER_DATA, zzjj.zza(bool));
        this.zzb = i;
        this.zzc = zzh();
        this.zzd = bool2;
        this.zze = str;
    }

    private zzbd(EnumMap enumMap, int i, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(zzjj.zza.class);
        this.zzf = enumMap2;
        enumMap2.putAll(enumMap);
        this.zzb = i;
        this.zzc = zzh();
        this.zzd = bool;
        this.zze = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbd)) {
            return false;
        }
        zzbd zzbdVar = (zzbd) obj;
        if (this.zzc.equalsIgnoreCase(zzbdVar.zzc) && Objects.equals(this.zzd, zzbdVar.zzd)) {
            return Objects.equals(this.zze, zzbdVar.zze);
        }
        return false;
    }

    public final boolean zzg() {
        Iterator it = this.zzf.values().iterator();
        while (it.hasNext()) {
            if (((zzjm) it.next()) != zzjm.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }
}

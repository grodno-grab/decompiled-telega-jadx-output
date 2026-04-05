package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzgc$zzc;
import com.google.android.gms.internal.measurement.zzkg;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgc$zzd extends zzkg implements zzlo {
    private static final zzgc$zzd zzc;
    private static volatile zzlz zzd;
    private int zze;
    private long zzf;
    private int zzh;
    private boolean zzm;
    private zzgc$zza zzr;
    private zzgc$zzf zzs;
    private zzgc$zzi zzt;
    private zzgc$zzg zzu;
    private zzgc$zze zzv;
    private String zzg = "";
    private zzkm zzi = zzkg.zzcl();
    private zzkm zzj = zzkg.zzcl();
    private zzkm zzk = zzkg.zzcl();
    private String zzl = "";
    private zzkm zzn = zzkg.zzcl();
    private zzkm zzo = zzkg.zzcl();
    private String zzp = "";
    private String zzq = "";

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
    public static final class zza extends zzkg.zza implements zzlo {
        public final int zza() {
            return ((zzgc$zzd) this.zza).zzb();
        }

        public final zzgc$zzc zza(int i) {
            return ((zzgc$zzd) this.zza).zza(i);
        }

        public final zza zzb() {
            zzam();
            zzgc$zzd.zza((zzgc$zzd) this.zza);
            return this;
        }

        public final zza zza(int i, zzgc$zzc.zza zzaVar) {
            zzam();
            zzgc$zzd.zza((zzgc$zzd) this.zza, i, (zzgc$zzc) ((zzkg) zzaVar.zzaj()));
            return this;
        }

        public final String zzc() {
            return ((zzgc$zzd) this.zza).zzj();
        }

        public final List zzd() {
            return Collections.unmodifiableList(((zzgc$zzd) this.zza).zzk());
        }

        public final List zze() {
            return Collections.unmodifiableList(((zzgc$zzd) this.zza).zzl());
        }

        private zza() {
            super(zzgc$zzd.zzc);
        }
    }

    public final int zza() {
        return this.zzn.size();
    }

    public final int zzb() {
        return this.zzj.size();
    }

    public final long zzc() {
        return this.zzf;
    }

    public final zzgc$zza zzd() {
        zzgc$zza zzgc_zza = this.zzr;
        return zzgc_zza == null ? zzgc$zza.zzb() : zzgc_zza;
    }

    public final zzgc$zzc zza(int i) {
        return (zzgc$zzc) this.zzj.get(i);
    }

    public static zza zze() {
        return (zza) zzc.zzcg();
    }

    public static zzgc$zzd zzg() {
        return zzc;
    }

    public final zzgc$zzi zzh() {
        zzgc$zzi zzgc_zzi = this.zzt;
        return zzgc_zzi == null ? zzgc$zzi.zzc() : zzgc_zzi;
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzgb.zza[i - 1]) {
            case 1:
                return new zzgc$zzd();
            case 2:
                return new zza();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0011\u0000\u0001\u0001\u0013\u0011\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n\u0013ဉ\u000b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", zzgc$zzh.class, "zzj", zzgc$zzc.class, "zzk", zzfw$zza.class, "zzl", "zzm", "zzn", zzgr$zzc.class, "zzo", zzgc$zzb.class, "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv"});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzgc$zzd.class) {
                        try {
                            zzcVar = zzd;
                            if (zzcVar == null) {
                                zzcVar = new zzkg.zzc(zzc);
                                zzd = zzcVar;
                            }
                        } finally {
                        }
                        break;
                    }
                }
                return zzcVar;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }

    public final String zzi() {
        return this.zzg;
    }

    public final String zzj() {
        return this.zzp;
    }

    public final List zzk() {
        return this.zzk;
    }

    public final List zzl() {
        return this.zzo;
    }

    public final List zzm() {
        return this.zzn;
    }

    public final List zzn() {
        return this.zzi;
    }

    static /* synthetic */ void zza(zzgc$zzd zzgc_zzd) {
        zzgc_zzd.zzk = zzkg.zzcl();
    }

    static /* synthetic */ void zza(zzgc$zzd zzgc_zzd, int i, zzgc$zzc zzgc_zzc) {
        zzgc_zzc.getClass();
        zzkm zzkmVar = zzgc_zzd.zzj;
        if (!zzkmVar.zzc()) {
            zzgc_zzd.zzj = zzkg.zza(zzkmVar);
        }
        zzgc_zzd.zzj.set(i, zzgc_zzc);
    }

    static {
        zzgc$zzd zzgc_zzd = new zzgc$zzd();
        zzc = zzgc_zzd;
        zzkg.zza(zzgc$zzd.class, zzgc_zzd);
    }

    private zzgc$zzd() {
    }

    public final boolean zzo() {
        return (this.zze & 128) != 0;
    }

    public final boolean zzp() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzq() {
        return (this.zze & 512) != 0;
    }

    public final boolean zzr() {
        return (this.zze & 1) != 0;
    }
}

package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkg;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfw$zzb extends zzkg implements zzlo {
    private static final zzfw$zzb zzc;
    private static volatile zzlz zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private zzkm zzh = zzkg.zzcl();
    private boolean zzi;
    private zzfw$zzd zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
    public static final class zza extends zzkg.zza implements zzlo {
        public final int zza() {
            return ((zzfw$zzb) this.zza).zza();
        }

        public final zza zza(String str) {
            zzam();
            zzfw$zzb.zza((zzfw$zzb) this.zza, str);
            return this;
        }

        public final zza zza(int i, zzfw$zzc zzfw_zzc) {
            zzam();
            zzfw$zzb.zza((zzfw$zzb) this.zza, i, zzfw_zzc);
            return this;
        }

        public final zzfw$zzc zza(int i) {
            return ((zzfw$zzb) this.zza).zza(i);
        }

        public final String zzb() {
            return ((zzfw$zzb) this.zza).zzf();
        }

        private zza() {
            super(zzfw$zzb.zzc);
        }
    }

    public final int zza() {
        return this.zzh.size();
    }

    public final int zzb() {
        return this.zzf;
    }

    public static zza zzc() {
        return (zza) zzc.zzcg();
    }

    public final zzfw$zzc zza(int i) {
        return (zzfw$zzc) this.zzh.get(i);
    }

    public final zzfw$zzd zze() {
        zzfw$zzd zzfw_zzd = this.zzj;
        return zzfw_zzd == null ? zzfw$zzd.zzc() : zzfw_zzd;
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzfx.zza[i - 1]) {
            case 1:
                return new zzfw$zzb();
            case 2:
                return new zza();
            case 3:
                return zzkg.zza(zzc, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", zzfw$zzc.class, "zzi", "zzj", "zzk", "zzl", "zzm"});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzfw$zzb.class) {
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

    public final String zzf() {
        return this.zzg;
    }

    public final List zzg() {
        return this.zzh;
    }

    static /* synthetic */ void zza(zzfw$zzb zzfw_zzb, String str) {
        str.getClass();
        zzfw_zzb.zze |= 2;
        zzfw_zzb.zzg = str;
    }

    static /* synthetic */ void zza(zzfw$zzb zzfw_zzb, int i, zzfw$zzc zzfw_zzc) {
        zzfw_zzc.getClass();
        zzkm zzkmVar = zzfw_zzb.zzh;
        if (!zzkmVar.zzc()) {
            zzfw_zzb.zzh = zzkg.zza(zzkmVar);
        }
        zzfw_zzb.zzh.set(i, zzfw_zzc);
    }

    static {
        zzfw$zzb zzfw_zzb = new zzfw$zzb();
        zzc = zzfw_zzb;
        zzkg.zza(zzfw$zzb.class, zzfw_zzb);
    }

    private zzfw$zzb() {
    }

    public final boolean zzh() {
        return this.zzk;
    }

    public final boolean zzi() {
        return this.zzl;
    }

    public final boolean zzj() {
        return this.zzm;
    }

    public final boolean zzk() {
        return (this.zze & 8) != 0;
    }

    public final boolean zzl() {
        return (this.zze & 1) != 0;
    }

    public final boolean zzm() {
        return (this.zze & 64) != 0;
    }
}

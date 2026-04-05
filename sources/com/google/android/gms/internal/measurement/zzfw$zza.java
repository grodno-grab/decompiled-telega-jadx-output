package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzfw$zzb;
import com.google.android.gms.internal.measurement.zzfw$zze;
import com.google.android.gms.internal.measurement.zzkg;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfw$zza extends zzkg implements zzlo {
    private static final zzfw$zza zzc;
    private static volatile zzlz zzd;
    private int zze;
    private int zzf;
    private zzkm zzg = zzkg.zzcl();
    private zzkm zzh = zzkg.zzcl();
    private boolean zzi;
    private boolean zzj;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
    public static final class zza extends zzkg.zza implements zzlo {
        public final int zza() {
            return ((zzfw$zza) this.zza).zzb();
        }

        public final int zzb() {
            return ((zzfw$zza) this.zza).zzc();
        }

        public final zza zza(int i, zzfw$zzb.zza zzaVar) {
            zzam();
            zzfw$zza.zza((zzfw$zza) this.zza, i, (zzfw$zzb) ((zzkg) zzaVar.zzaj()));
            return this;
        }

        public final zza zza(int i, zzfw$zze.zza zzaVar) {
            zzam();
            zzfw$zza.zza((zzfw$zza) this.zza, i, (zzfw$zze) ((zzkg) zzaVar.zzaj()));
            return this;
        }

        public final zzfw$zzb zza(int i) {
            return ((zzfw$zza) this.zza).zza(i);
        }

        public final zzfw$zze zzb(int i) {
            return ((zzfw$zza) this.zza).zzb(i);
        }

        private zza() {
            super(zzfw$zza.zzc);
        }
    }

    public final int zza() {
        return this.zzf;
    }

    public final int zzb() {
        return this.zzh.size();
    }

    public final int zzc() {
        return this.zzg.size();
    }

    public final zzfw$zzb zza(int i) {
        return (zzfw$zzb) this.zzh.get(i);
    }

    public final zzfw$zze zzb(int i) {
        return (zzfw$zze) this.zzg.get(i);
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzfx.zza[i - 1]) {
            case 1:
                return new zzfw$zza();
            case 2:
                return new zza();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zze", "zzf", "zzg", zzfw$zze.class, "zzh", zzfw$zzb.class, "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzfw$zza.class) {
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

    public final List zze() {
        return this.zzh;
    }

    public final List zzf() {
        return this.zzg;
    }

    static /* synthetic */ void zza(zzfw$zza zzfw_zza, int i, zzfw$zzb zzfw_zzb) {
        zzfw_zzb.getClass();
        zzkm zzkmVar = zzfw_zza.zzh;
        if (!zzkmVar.zzc()) {
            zzfw_zza.zzh = zzkg.zza(zzkmVar);
        }
        zzfw_zza.zzh.set(i, zzfw_zzb);
    }

    static /* synthetic */ void zza(zzfw$zza zzfw_zza, int i, zzfw$zze zzfw_zze) {
        zzfw_zze.getClass();
        zzkm zzkmVar = zzfw_zza.zzg;
        if (!zzkmVar.zzc()) {
            zzfw_zza.zzg = zzkg.zza(zzkmVar);
        }
        zzfw_zza.zzg.set(i, zzfw_zze);
    }

    static {
        zzfw$zza zzfw_zza = new zzfw$zza();
        zzc = zzfw_zza;
        zzkg.zza(zzfw$zza.class, zzfw_zza);
    }

    private zzfw$zza() {
    }

    public final boolean zzg() {
        return (this.zze & 1) != 0;
    }
}

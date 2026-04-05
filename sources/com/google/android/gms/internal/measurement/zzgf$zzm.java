package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkg;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgf$zzm extends zzkg implements zzlo {
    private static final zzgf$zzm zzc;
    private static volatile zzlz zzd;
    private zzkn zze = zzkg.zzck();
    private zzkn zzf = zzkg.zzck();
    private zzkm zzg = zzkg.zzcl();
    private zzkm zzh = zzkg.zzcl();

    public final int zza() {
        return this.zzg.size();
    }

    public final int zzb() {
        return this.zzf.size();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
    public static final class zza extends zzkg.zza implements zzlo {
        public final zza zza(Iterable iterable) {
            zzam();
            zzgf$zzm.zza((zzgf$zzm) this.zza, iterable);
            return this;
        }

        public final zza zzb(Iterable iterable) {
            zzam();
            zzgf$zzm.zzb((zzgf$zzm) this.zza, iterable);
            return this;
        }

        public final zza zzc(Iterable iterable) {
            zzam();
            zzgf$zzm.zzc((zzgf$zzm) this.zza, iterable);
            return this;
        }

        public final zza zzd(Iterable iterable) {
            zzam();
            zzgf$zzm.zzd((zzgf$zzm) this.zza, iterable);
            return this;
        }

        public final zza zza() {
            zzam();
            zzgf$zzm.zza((zzgf$zzm) this.zza);
            return this;
        }

        public final zza zzb() {
            zzam();
            zzgf$zzm.zzb((zzgf$zzm) this.zza);
            return this;
        }

        public final zza zzc() {
            zzam();
            zzgf$zzm.zzc((zzgf$zzm) this.zza);
            return this;
        }

        public final zza zzd() {
            zzam();
            zzgf$zzm.zzd((zzgf$zzm) this.zza);
            return this;
        }

        private zza() {
            super(zzgf$zzm.zzc);
        }
    }

    public final int zzc() {
        return this.zzh.size();
    }

    public final int zzd() {
        return this.zze.size();
    }

    public static zza zze() {
        return (zza) zzc.zzcg();
    }

    public static zzgf$zzm zzg() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzgi.zza[i - 1]) {
            case 1:
                return new zzgf$zzm();
            case 2:
                return new zza();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zze", "zzf", "zzg", zzgf$zze.class, "zzh", zzgf$zzn.class});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzgf$zzm.class) {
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

    public final List zzh() {
        return this.zzg;
    }

    public final List zzi() {
        return this.zzf;
    }

    public final List zzj() {
        return this.zzh;
    }

    public final List zzk() {
        return this.zze;
    }

    static /* synthetic */ void zza(zzgf$zzm zzgf_zzm, Iterable iterable) {
        zzkm zzkmVar = zzgf_zzm.zzg;
        if (!zzkmVar.zzc()) {
            zzgf_zzm.zzg = zzkg.zza(zzkmVar);
        }
        zzio.zza(iterable, zzgf_zzm.zzg);
    }

    static /* synthetic */ void zzb(zzgf$zzm zzgf_zzm, Iterable iterable) {
        zzkn zzknVar = zzgf_zzm.zzf;
        if (!zzknVar.zzc()) {
            zzgf_zzm.zzf = zzkg.zza(zzknVar);
        }
        zzio.zza(iterable, zzgf_zzm.zzf);
    }

    static /* synthetic */ void zzc(zzgf$zzm zzgf_zzm, Iterable iterable) {
        zzkm zzkmVar = zzgf_zzm.zzh;
        if (!zzkmVar.zzc()) {
            zzgf_zzm.zzh = zzkg.zza(zzkmVar);
        }
        zzio.zza(iterable, zzgf_zzm.zzh);
    }

    static /* synthetic */ void zzd(zzgf$zzm zzgf_zzm, Iterable iterable) {
        zzkn zzknVar = zzgf_zzm.zze;
        if (!zzknVar.zzc()) {
            zzgf_zzm.zze = zzkg.zza(zzknVar);
        }
        zzio.zza(iterable, zzgf_zzm.zze);
    }

    static /* synthetic */ void zza(zzgf$zzm zzgf_zzm) {
        zzgf_zzm.zzg = zzkg.zzcl();
    }

    static /* synthetic */ void zzb(zzgf$zzm zzgf_zzm) {
        zzgf_zzm.zzf = zzkg.zzck();
    }

    static /* synthetic */ void zzc(zzgf$zzm zzgf_zzm) {
        zzgf_zzm.zzh = zzkg.zzcl();
    }

    static /* synthetic */ void zzd(zzgf$zzm zzgf_zzm) {
        zzgf_zzm.zze = zzkg.zzck();
    }

    static {
        zzgf$zzm zzgf_zzm = new zzgf$zzm();
        zzc = zzgf_zzm;
        zzkg.zza(zzgf$zzm.class, zzgf_zzm);
    }

    private zzgf$zzm() {
    }
}

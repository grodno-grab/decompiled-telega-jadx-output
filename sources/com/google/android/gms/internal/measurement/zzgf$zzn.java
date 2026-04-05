package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkg;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgf$zzn extends zzkg implements zzlo {
    private static final zzgf$zzn zzc;
    private static volatile zzlz zzd;
    private int zze;
    private int zzf;
    private zzkn zzg = zzkg.zzck();

    public final int zza() {
        return this.zzg.size();
    }

    public final int zzb() {
        return this.zzf;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
    public static final class zza extends zzkg.zza implements zzlo {
        public final zza zza(Iterable iterable) {
            zzam();
            zzgf$zzn.zza((zzgf$zzn) this.zza, iterable);
            return this;
        }

        public final zza zza(int i) {
            zzam();
            zzgf$zzn.zza((zzgf$zzn) this.zza, i);
            return this;
        }

        private zza() {
            super(zzgf$zzn.zzc);
        }
    }

    public final long zza(int i) {
        return this.zzg.zzb(i);
    }

    public static zza zzc() {
        return (zza) zzc.zzcg();
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzgi.zza[i - 1]) {
            case 1:
                return new zzgf$zzn();
            case 2:
                return new zza();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzgf$zzn.class) {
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
        return this.zzg;
    }

    static /* synthetic */ void zza(zzgf$zzn zzgf_zzn, Iterable iterable) {
        zzkn zzknVar = zzgf_zzn.zzg;
        if (!zzknVar.zzc()) {
            zzgf_zzn.zzg = zzkg.zza(zzknVar);
        }
        zzio.zza(iterable, zzgf_zzn.zzg);
    }

    static /* synthetic */ void zza(zzgf$zzn zzgf_zzn, int i) {
        zzgf_zzn.zze |= 1;
        zzgf_zzn.zzf = i;
    }

    static {
        zzgf$zzn zzgf_zzn = new zzgf$zzn();
        zzc = zzgf_zzn;
        zzkg.zza(zzgf$zzn.class, zzgf_zzn);
    }

    private zzgf$zzn() {
    }

    public final boolean zzf() {
        return (this.zze & 1) != 0;
    }
}

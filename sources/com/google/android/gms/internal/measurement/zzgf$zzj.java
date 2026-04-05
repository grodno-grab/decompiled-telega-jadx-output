package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzgf$zzk;
import com.google.android.gms.internal.measurement.zzkg;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgf$zzj extends zzkg implements zzlo {
    private static final zzgf$zzj zzc;
    private static volatile zzlz zzd;
    private int zze;
    private zzkm zzf = zzkg.zzcl();
    private String zzg = "";
    private String zzh = "";
    private int zzi;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
    public static final class zzb extends zzkg.zza implements zzlo {
        public final int zza() {
            return ((zzgf$zzj) this.zza).zza();
        }

        public final zzb zza(Iterable iterable) {
            zzam();
            zzgf$zzj.zza((zzgf$zzj) this.zza, iterable);
            return this;
        }

        public final zzb zza(zzgf$zzk.zza zzaVar) {
            zzam();
            zzgf$zzj.zza((zzgf$zzj) this.zza, (zzgf$zzk) ((zzkg) zzaVar.zzaj()));
            return this;
        }

        public final zzb zzb() {
            zzam();
            zzgf$zzj.zzb((zzgf$zzj) this.zza);
            return this;
        }

        public final zzb zza(int i, zzgf$zzk.zza zzaVar) {
            zzam();
            zzgf$zzj.zza((zzgf$zzj) this.zza, i, (zzgf$zzk) ((zzkg) zzaVar.zzaj()));
            return this;
        }

        public final zzb zza(String str) {
            zzam();
            zzgf$zzj.zza((zzgf$zzj) this.zza, str);
            return this;
        }

        public final zzb zzb(String str) {
            zzam();
            zzgf$zzj.zzb((zzgf$zzj) this.zza, str);
            return this;
        }

        public final zzgf$zzk zza(int i) {
            return ((zzgf$zzj) this.zza).zza(i);
        }

        public final String zzc() {
            return ((zzgf$zzj) this.zza).zzd();
        }

        public final List zzd() {
            return Collections.unmodifiableList(((zzgf$zzj) this.zza).zzf());
        }

        private zzb() {
            super(zzgf$zzj.zzc);
        }
    }

    public final int zza() {
        return this.zzf.size();
    }

    public static zzb zzb() {
        return (zzb) zzc.zzcg();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
    public enum zza implements zzki {
        SDK(0),
        SGTM(1);

        private final int zzd;

        @Override // com.google.android.gms.internal.measurement.zzki
        public final int zza() {
            return this.zzd;
        }

        public static zza zza(int i) {
            if (i == 0) {
                return SDK;
            }
            if (i != 1) {
                return null;
            }
            return SGTM;
        }

        public static zzkl zzb() {
            return zzgk.zza;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + '>';
        }

        zza(int i) {
            this.zzd = i;
        }
    }

    public static zzb zza(zzgf$zzj zzgf_zzj) {
        return (zzb) zzc.zza((zzkg) zzgf_zzj);
    }

    public final zzgf$zzk zza(int i) {
        return (zzgf$zzk) this.zzf.get(i);
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzgi.zza[i - 1]) {
            case 1:
                return new zzgf$zzj();
            case 2:
                return new zzb();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zze", "zzf", zzgf$zzk.class, "zzg", "zzh", "zzi", zza.zzb()});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzgf$zzj.class) {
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

    public final String zzd() {
        return this.zzg;
    }

    public final String zze() {
        return this.zzh;
    }

    public final List zzf() {
        return this.zzf;
    }

    static /* synthetic */ void zza(zzgf$zzj zzgf_zzj, Iterable iterable) {
        zzgf_zzj.zzi();
        zzio.zza(iterable, zzgf_zzj.zzf);
    }

    static /* synthetic */ void zza(zzgf$zzj zzgf_zzj, zzgf$zzk zzgf_zzk) {
        zzgf_zzk.getClass();
        zzgf_zzj.zzi();
        zzgf_zzj.zzf.add(zzgf_zzk);
    }

    static /* synthetic */ void zzb(zzgf$zzj zzgf_zzj) {
        zzgf_zzj.zzf = zzkg.zzcl();
    }

    static /* synthetic */ void zza(zzgf$zzj zzgf_zzj, int i, zzgf$zzk zzgf_zzk) {
        zzgf_zzk.getClass();
        zzgf_zzj.zzi();
        zzgf_zzj.zzf.set(i, zzgf_zzk);
    }

    static /* synthetic */ void zza(zzgf$zzj zzgf_zzj, String str) {
        str.getClass();
        zzgf_zzj.zze |= 1;
        zzgf_zzj.zzg = str;
    }

    static /* synthetic */ void zzb(zzgf$zzj zzgf_zzj, String str) {
        str.getClass();
        zzgf_zzj.zze |= 2;
        zzgf_zzj.zzh = str;
    }

    static {
        zzgf$zzj zzgf_zzj = new zzgf$zzj();
        zzc = zzgf_zzj;
        zzkg.zza(zzgf$zzj.class, zzgf_zzj);
    }

    private zzgf$zzj() {
    }

    private final void zzi() {
        zzkm zzkmVar = this.zzf;
        if (zzkmVar.zzc()) {
            return;
        }
        this.zzf = zzkg.zza(zzkmVar);
    }

    public final boolean zzg() {
        return (this.zze & 1) != 0;
    }

    public final boolean zzh() {
        return (this.zze & 2) != 0;
    }
}

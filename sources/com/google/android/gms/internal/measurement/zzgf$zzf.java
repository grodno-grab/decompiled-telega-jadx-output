package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzgf$zzh;
import com.google.android.gms.internal.measurement.zzkg;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgf$zzf extends zzkg implements zzlo {
    private static final zzgf$zzf zzc;
    private static volatile zzlz zzd;
    private int zze;
    private zzkm zzf = zzkg.zzcl();
    private String zzg = "";
    private long zzh;
    private long zzi;
    private int zzj;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
    public static final class zza extends zzkg.zza implements zzlo {
        public final int zza() {
            return ((zzgf$zzf) this.zza).zzb();
        }

        public final long zzb() {
            return ((zzgf$zzf) this.zza).zzc();
        }

        public final long zzc() {
            return ((zzgf$zzf) this.zza).zzd();
        }

        public final zza zza(Iterable iterable) {
            zzam();
            zzgf$zzf.zza((zzgf$zzf) this.zza, iterable);
            return this;
        }

        public final zza zza(zzgf$zzh.zza zzaVar) {
            zzam();
            zzgf$zzf.zza((zzgf$zzf) this.zza, (zzgf$zzh) ((zzkg) zzaVar.zzaj()));
            return this;
        }

        public final zza zza(zzgf$zzh zzgf_zzh) {
            zzam();
            zzgf$zzf.zza((zzgf$zzf) this.zza, zzgf_zzh);
            return this;
        }

        public final zza zzd() {
            zzam();
            zzgf$zzf.zza((zzgf$zzf) this.zza);
            return this;
        }

        public final zza zza(int i) {
            zzam();
            zzgf$zzf.zza((zzgf$zzf) this.zza, i);
            return this;
        }

        public final zza zza(String str) {
            zzam();
            zzgf$zzf.zza((zzgf$zzf) this.zza, str);
            return this;
        }

        public final zza zza(int i, zzgf$zzh.zza zzaVar) {
            zzam();
            zzgf$zzf.zza((zzgf$zzf) this.zza, i, (zzgf$zzh) ((zzkg) zzaVar.zzaj()));
            return this;
        }

        public final zza zza(int i, zzgf$zzh zzgf_zzh) {
            zzam();
            zzgf$zzf.zza((zzgf$zzf) this.zza, i, zzgf_zzh);
            return this;
        }

        public final zza zza(long j) {
            zzam();
            zzgf$zzf.zza((zzgf$zzf) this.zza, j);
            return this;
        }

        public final zza zzb(long j) {
            zzam();
            zzgf$zzf.zzb((zzgf$zzf) this.zza, j);
            return this;
        }

        public final zzgf$zzh zzb(int i) {
            return ((zzgf$zzf) this.zza).zza(i);
        }

        public final String zze() {
            return ((zzgf$zzf) this.zza).zzg();
        }

        public final List zzf() {
            return Collections.unmodifiableList(((zzgf$zzf) this.zza).zzh());
        }

        private zza() {
            super(zzgf$zzf.zzc);
        }

        public final boolean zzg() {
            return ((zzgf$zzf) this.zza).zzk();
        }
    }

    public final int zza() {
        return this.zzj;
    }

    public final int zzb() {
        return this.zzf.size();
    }

    public final long zzc() {
        return this.zzi;
    }

    public final long zzd() {
        return this.zzh;
    }

    public static zza zze() {
        return (zza) zzc.zzcg();
    }

    public final zzgf$zzh zza(int i) {
        return (zzgf$zzh) this.zzf.get(i);
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzgi.zza[i - 1]) {
            case 1:
                return new zzgf$zzf();
            case 2:
                return new zza();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zze", "zzf", zzgf$zzh.class, "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzgf$zzf.class) {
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

    public final String zzg() {
        return this.zzg;
    }

    public final List zzh() {
        return this.zzf;
    }

    static /* synthetic */ void zza(zzgf$zzf zzgf_zzf, Iterable iterable) {
        zzgf_zzf.zzl();
        zzio.zza(iterable, zzgf_zzf.zzf);
    }

    static /* synthetic */ void zza(zzgf$zzf zzgf_zzf, zzgf$zzh zzgf_zzh) {
        zzgf_zzh.getClass();
        zzgf_zzf.zzl();
        zzgf_zzf.zzf.add(zzgf_zzh);
    }

    static /* synthetic */ void zza(zzgf$zzf zzgf_zzf) {
        zzgf_zzf.zzf = zzkg.zzcl();
    }

    static /* synthetic */ void zza(zzgf$zzf zzgf_zzf, int i) {
        zzgf_zzf.zzl();
        zzgf_zzf.zzf.remove(i);
    }

    static /* synthetic */ void zza(zzgf$zzf zzgf_zzf, String str) {
        str.getClass();
        zzgf_zzf.zze |= 1;
        zzgf_zzf.zzg = str;
    }

    static /* synthetic */ void zza(zzgf$zzf zzgf_zzf, int i, zzgf$zzh zzgf_zzh) {
        zzgf_zzh.getClass();
        zzgf_zzf.zzl();
        zzgf_zzf.zzf.set(i, zzgf_zzh);
    }

    static /* synthetic */ void zza(zzgf$zzf zzgf_zzf, long j) {
        zzgf_zzf.zze |= 4;
        zzgf_zzf.zzi = j;
    }

    static /* synthetic */ void zzb(zzgf$zzf zzgf_zzf, long j) {
        zzgf_zzf.zze |= 2;
        zzgf_zzf.zzh = j;
    }

    static {
        zzgf$zzf zzgf_zzf = new zzgf$zzf();
        zzc = zzgf_zzf;
        zzkg.zza(zzgf$zzf.class, zzgf_zzf);
    }

    private zzgf$zzf() {
    }

    private final void zzl() {
        zzkm zzkmVar = this.zzf;
        if (zzkmVar.zzc()) {
            return;
        }
        this.zzf = zzkg.zza(zzkmVar);
    }

    public final boolean zzi() {
        return (this.zze & 8) != 0;
    }

    public final boolean zzj() {
        return (this.zze & 4) != 0;
    }

    public final boolean zzk() {
        return (this.zze & 2) != 0;
    }
}

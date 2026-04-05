package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkg;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfw$zzd extends zzkg implements zzlo {
    private static final zzfw$zzd zzc;
    private static volatile zzlz zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
    public static final class zzb extends zzkg.zza implements zzlo {
        private zzb() {
            super(zzfw$zzd.zzc);
        }
    }

    public final zza zza() {
        zza zzaVarZza = zza.zza(this.zzf);
        return zzaVarZza == null ? zza.UNKNOWN_COMPARISON_TYPE : zzaVarZza;
    }

    public static zzfw$zzd zzc() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzfx.zza[i - 1]) {
            case 1:
                return new zzfw$zzd();
            case 2:
                return new zzb();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zze", "zzf", zza.zzb(), "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzfw$zzd.class) {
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

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
    public enum zza implements zzki {
        UNKNOWN_COMPARISON_TYPE(0),
        LESS_THAN(1),
        GREATER_THAN(2),
        EQUAL(3),
        BETWEEN(4);

        private final int zzg;

        @Override // com.google.android.gms.internal.measurement.zzki
        public final int zza() {
            return this.zzg;
        }

        public static zza zza(int i) {
            if (i == 0) {
                return UNKNOWN_COMPARISON_TYPE;
            }
            if (i == 1) {
                return LESS_THAN;
            }
            if (i == 2) {
                return GREATER_THAN;
            }
            if (i == 3) {
                return EQUAL;
            }
            if (i != 4) {
                return null;
            }
            return BETWEEN;
        }

        public static zzkl zzb() {
            return zzfy.zza;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
        }

        zza(int i) {
            this.zzg = i;
        }
    }

    public final String zzd() {
        return this.zzh;
    }

    public final String zze() {
        return this.zzj;
    }

    public final String zzf() {
        return this.zzi;
    }

    static {
        zzfw$zzd zzfw_zzd = new zzfw$zzd();
        zzc = zzfw_zzd;
        zzkg.zza(zzfw$zzd.class, zzfw_zzd);
    }

    private zzfw$zzd() {
    }

    public final boolean zzg() {
        return this.zzg;
    }

    public final boolean zzh() {
        return (this.zze & 1) != 0;
    }

    public final boolean zzi() {
        return (this.zze & 4) != 0;
    }

    public final boolean zzj() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzk() {
        return (this.zze & 16) != 0;
    }

    public final boolean zzl() {
        return (this.zze & 8) != 0;
    }
}

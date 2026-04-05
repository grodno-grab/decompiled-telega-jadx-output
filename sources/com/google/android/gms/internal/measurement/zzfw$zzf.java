package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkg;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfw$zzf extends zzkg implements zzlo {
    private static final zzfw$zzf zzc;
    private static volatile zzlz zzd;
    private int zze;
    private int zzf;
    private boolean zzh;
    private String zzg = "";
    private zzkm zzi = zzkg.zzcl();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
    public static final class zzb extends zzkg.zza implements zzlo {
        private zzb() {
            super(zzfw$zzf.zzc);
        }
    }

    public final int zza() {
        return this.zzi.size();
    }

    public final zza zzb() {
        zza zzaVarZza = zza.zza(this.zzf);
        return zzaVarZza == null ? zza.UNKNOWN_MATCH_TYPE : zzaVarZza;
    }

    public static zzfw$zzf zzd() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzfx.zza[i - 1]) {
            case 1:
                return new zzfw$zzf();
            case 2:
                return new zzb();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zze", "zzf", zza.zzb(), "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzfw$zzf.class) {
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
        UNKNOWN_MATCH_TYPE(0),
        REGEXP(1),
        BEGINS_WITH(2),
        ENDS_WITH(3),
        PARTIAL(4),
        EXACT(5),
        IN_LIST(6);

        private final int zzi;

        @Override // com.google.android.gms.internal.measurement.zzki
        public final int zza() {
            return this.zzi;
        }

        public static zza zza(int i) {
            switch (i) {
                case 0:
                    return UNKNOWN_MATCH_TYPE;
                case 1:
                    return REGEXP;
                case 2:
                    return BEGINS_WITH;
                case 3:
                    return ENDS_WITH;
                case 4:
                    return PARTIAL;
                case 5:
                    return EXACT;
                case 6:
                    return IN_LIST;
                default:
                    return null;
            }
        }

        public static zzkl zzb() {
            return zzga.zza;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzi + " name=" + name() + '>';
        }

        zza(int i) {
            this.zzi = i;
        }
    }

    public final String zze() {
        return this.zzg;
    }

    public final List zzf() {
        return this.zzi;
    }

    static {
        zzfw$zzf zzfw_zzf = new zzfw$zzf();
        zzc = zzfw_zzf;
        zzkg.zza(zzfw$zzf.class, zzfw_zzf);
    }

    private zzfw$zzf() {
    }

    public final boolean zzg() {
        return this.zzh;
    }

    public final boolean zzh() {
        return (this.zze & 4) != 0;
    }

    public final boolean zzi() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzj() {
        return (this.zze & 1) != 0;
    }
}

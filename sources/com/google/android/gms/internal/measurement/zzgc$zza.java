package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkg;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgc$zza extends zzkg implements zzlo {
    private static final zzgc$zza zzc;
    private static volatile zzlz zzd;
    private int zze;
    private boolean zzi;
    private zzkm zzf = zzkg.zzcl();
    private zzkm zzg = zzkg.zzcl();
    private zzkm zzh = zzkg.zzcl();
    private zzkm zzj = zzkg.zzcl();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
    public static final class zza extends zzkg.zza implements zzlo {
        private zza() {
            super(zzgc$zza.zzc);
        }
    }

    public static zzgc$zza zzb() {
        return zzc;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
    public static final class zzb extends zzkg implements zzlo {
        private static final zzb zzc;
        private static volatile zzlz zzd;
        private int zze;
        private int zzf;
        private int zzg;

        /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
        public static final class zza extends zzkg.zza implements zzlo {
            private zza() {
                super(zzb.zzc);
            }
        }

        public final zzd zzb() {
            zzd zzdVarZza = zzd.zza(this.zzg);
            return zzdVarZza == null ? zzd.CONSENT_STATUS_UNSPECIFIED : zzdVarZza;
        }

        public final zze zzc() {
            zze zzeVarZza = zze.zza(this.zzf);
            return zzeVarZza == null ? zze.CONSENT_TYPE_UNSPECIFIED : zzeVarZza;
        }

        @Override // com.google.android.gms.internal.measurement.zzkg
        protected final Object zza(int i, Object obj, Object obj2) {
            switch (zzgb.zza[i - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza();
                case 3:
                    return zzkg.zza(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", zze.zzb(), "zzg", zzd.zzb()});
                case 4:
                    return zzc;
                case 5:
                    zzlz zzcVar = zzd;
                    if (zzcVar == null) {
                        synchronized (zzb.class) {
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

        static {
            zzb zzbVar = new zzb();
            zzc = zzbVar;
            zzkg.zza(zzb.class, zzbVar);
        }

        private zzb() {
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
    public static final class zzc extends zzkg implements zzlo {
        private static final zzc zzc;
        private static volatile zzlz zzd;
        private int zze;
        private int zzf;
        private int zzg;

        /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
        public static final class zza extends zzkg.zza implements zzlo {
            private zza() {
                super(zzc.zzc);
            }
        }

        public final zze zzb() {
            zze zzeVarZza = zze.zza(this.zzg);
            return zzeVarZza == null ? zze.CONSENT_TYPE_UNSPECIFIED : zzeVarZza;
        }

        public final zze zzc() {
            zze zzeVarZza = zze.zza(this.zzf);
            return zzeVarZza == null ? zze.CONSENT_TYPE_UNSPECIFIED : zzeVarZza;
        }

        @Override // com.google.android.gms.internal.measurement.zzkg
        protected final Object zza(int i, Object obj, Object obj2) {
            switch (zzgb.zza[i - 1]) {
                case 1:
                    return new zzc();
                case 2:
                    return new zza();
                case 3:
                    return zzkg.zza(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", zze.zzb(), "zzg", zze.zzb()});
                case 4:
                    return zzc;
                case 5:
                    zzlz zzcVar = zzd;
                    if (zzcVar == null) {
                        synchronized (zzc.class) {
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

        static {
            zzc zzcVar = new zzc();
            zzc = zzcVar;
            zzkg.zza(zzc.class, zzcVar);
        }

        private zzc() {
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzgb.zza[i - 1]) {
            case 1:
                return new zzgc$zza();
            case 2:
                return new zza();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zze", "zzf", zzb.class, "zzg", zzc.class, "zzh", zzf.class, "zzi", "zzj", zzb.class});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzgc$zza.class) {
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
    public enum zzd implements zzki {
        CONSENT_STATUS_UNSPECIFIED(0),
        GRANTED(1),
        DENIED(2);

        private final int zze;

        @Override // com.google.android.gms.internal.measurement.zzki
        public final int zza() {
            return this.zze;
        }

        public static zzd zza(int i) {
            if (i == 0) {
                return CONSENT_STATUS_UNSPECIFIED;
            }
            if (i == 1) {
                return GRANTED;
            }
            if (i != 2) {
                return null;
            }
            return DENIED;
        }

        public static zzkl zzb() {
            return zzgd.zza;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + zzd.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
        }

        zzd(int i) {
            this.zze = i;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
    public enum zze implements zzki {
        CONSENT_TYPE_UNSPECIFIED(0),
        AD_STORAGE(1),
        ANALYTICS_STORAGE(2),
        AD_USER_DATA(3),
        AD_PERSONALIZATION(4);

        private final int zzg;

        @Override // com.google.android.gms.internal.measurement.zzki
        public final int zza() {
            return this.zzg;
        }

        public static zze zza(int i) {
            if (i == 0) {
                return CONSENT_TYPE_UNSPECIFIED;
            }
            if (i == 1) {
                return AD_STORAGE;
            }
            if (i == 2) {
                return ANALYTICS_STORAGE;
            }
            if (i == 3) {
                return AD_USER_DATA;
            }
            if (i != 4) {
                return null;
            }
            return AD_PERSONALIZATION;
        }

        public static zzkl zzb() {
            return zzge.zza;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + zze.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
        }

        zze(int i) {
            this.zzg = i;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
    public static final class zzf extends zzkg implements zzlo {
        private static final zzf zzc;
        private static volatile zzlz zzd;
        private int zze;
        private String zzf = "";
        private String zzg = "";

        /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
        public static final class zza extends zzkg.zza implements zzlo {
            private zza() {
                super(zzf.zzc);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzkg
        protected final Object zza(int i, Object obj, Object obj2) {
            switch (zzgb.zza[i - 1]) {
                case 1:
                    return new zzf();
                case 2:
                    return new zza();
                case 3:
                    return zzkg.zza(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
                case 4:
                    return zzc;
                case 5:
                    zzlz zzcVar = zzd;
                    if (zzcVar == null) {
                        synchronized (zzf.class) {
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

        public final String zzb() {
            return this.zzf;
        }

        static {
            zzf zzfVar = new zzf();
            zzc = zzfVar;
            zzkg.zza(zzf.class, zzfVar);
        }

        private zzf() {
        }
    }

    public final List zzc() {
        return this.zzh;
    }

    public final List zzd() {
        return this.zzf;
    }

    public final List zze() {
        return this.zzg;
    }

    public final List zzf() {
        return this.zzj;
    }

    static {
        zzgc$zza zzgc_zza = new zzgc$zza();
        zzc = zzgc_zza;
        zzkg.zza(zzgc$zza.class, zzgc_zza);
    }

    private zzgc$zza() {
    }

    public final boolean zzg() {
        return this.zzi;
    }

    public final boolean zzh() {
        return (this.zze & 1) != 0;
    }
}

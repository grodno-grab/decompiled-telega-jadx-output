package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkg;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgc$zzc extends zzkg implements zzlo {
    private static final zzgc$zzc zzc;
    private static volatile zzlz zzd;
    private int zze;
    private String zzf = "";
    private boolean zzg;
    private boolean zzh;
    private int zzi;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
    public static final class zza extends zzkg.zza implements zzlo {
        public final int zza() {
            return ((zzgc$zzc) this.zza).zza();
        }

        public final zza zza(String str) {
            zzam();
            zzgc$zzc.zza((zzgc$zzc) this.zza, str);
            return this;
        }

        public final String zzb() {
            return ((zzgc$zzc) this.zza).zzc();
        }

        private zza() {
            super(zzgc$zzc.zzc);
        }

        public final boolean zzc() {
            return ((zzgc$zzc) this.zza).zzd();
        }

        public final boolean zzd() {
            return ((zzgc$zzc) this.zza).zze();
        }

        public final boolean zze() {
            return ((zzgc$zzc) this.zza).zzf();
        }

        public final boolean zzf() {
            return ((zzgc$zzc) this.zza).zzg();
        }

        public final boolean zzg() {
            return ((zzgc$zzc) this.zza).zzh();
        }
    }

    public final int zza() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzgb.zza[i - 1]) {
            case 1:
                return new zzgc$zzc();
            case 2:
                return new zza();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzgc$zzc.class) {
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

    public final String zzc() {
        return this.zzf;
    }

    static /* synthetic */ void zza(zzgc$zzc zzgc_zzc, String str) {
        str.getClass();
        zzgc_zzc.zze |= 1;
        zzgc_zzc.zzf = str;
    }

    static {
        zzgc$zzc zzgc_zzc = new zzgc$zzc();
        zzc = zzgc_zzc;
        zzkg.zza(zzgc$zzc.class, zzgc_zzc);
    }

    private zzgc$zzc() {
    }

    public final boolean zzd() {
        return this.zzg;
    }

    public final boolean zze() {
        return this.zzh;
    }

    public final boolean zzf() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzg() {
        return (this.zze & 4) != 0;
    }

    public final boolean zzh() {
        return (this.zze & 8) != 0;
    }
}

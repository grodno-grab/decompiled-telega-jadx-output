package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkg;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfw$zze extends zzkg implements zzlo {
    private static final zzfw$zze zzc;
    private static volatile zzlz zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private zzfw$zzc zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    public final int zza() {
        return this.zzf;
    }

    public final zzfw$zzc zzb() {
        zzfw$zzc zzfw_zzc = this.zzh;
        return zzfw_zzc == null ? zzfw$zzc.zzb() : zzfw_zzc;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
    public static final class zza extends zzkg.zza implements zzlo {
        public final zza zza(String str) {
            zzam();
            zzfw$zze.zza((zzfw$zze) this.zza, str);
            return this;
        }

        private zza() {
            super(zzfw$zze.zzc);
        }
    }

    public static zza zzc() {
        return (zza) zzc.zzcg();
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzfx.zza[i - 1]) {
            case 1:
                return new zzfw$zze();
            case 2:
                return new zza();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzfw$zze.class) {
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

    public final String zze() {
        return this.zzg;
    }

    static /* synthetic */ void zza(zzfw$zze zzfw_zze, String str) {
        str.getClass();
        zzfw_zze.zze |= 2;
        zzfw_zze.zzg = str;
    }

    static {
        zzfw$zze zzfw_zze = new zzfw$zze();
        zzc = zzfw_zze;
        zzkg.zza(zzfw$zze.class, zzfw_zze);
    }

    private zzfw$zze() {
    }

    public final boolean zzf() {
        return this.zzi;
    }

    public final boolean zzg() {
        return this.zzj;
    }

    public final boolean zzh() {
        return this.zzk;
    }

    public final boolean zzi() {
        return (this.zze & 1) != 0;
    }

    public final boolean zzj() {
        return (this.zze & 32) != 0;
    }
}

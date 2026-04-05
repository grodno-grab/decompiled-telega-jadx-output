package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzgf$zzg;
import com.google.android.gms.internal.measurement.zzkg;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgf$zzl extends zzkg implements zzlo {
    private static final zzgf$zzl zzc;
    private static volatile zzlz zzd;
    private int zze;
    private int zzf = 1;
    private zzkm zzg = zzkg.zzcl();

    public static zzb zza() {
        return (zzb) zzc.zzcg();
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzgi.zza[i - 1]) {
            case 1:
                return new zzgf$zzl();
            case 2:
                return new zzb();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zze", "zzf", zza.zzb(), "zzg", zzgf$zzg.class});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzgf$zzl.class) {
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

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
    public enum zza implements zzki {
        RADS(1),
        PROVISIONING(2);

        private final int zzd;

        @Override // com.google.android.gms.internal.measurement.zzki
        public final int zza() {
            return this.zzd;
        }

        public static zza zza(int i) {
            if (i == 1) {
                return RADS;
            }
            if (i != 2) {
                return null;
            }
            return PROVISIONING;
        }

        public static zzkl zzb() {
            return zzgl.zza;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + '>';
        }

        zza(int i) {
            this.zzd = i;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
    public static final class zzb extends zzkg.zza implements zzlo {
        public final zzb zza(zzgf$zzg.zza zzaVar) {
            zzam();
            zzgf$zzl.zza((zzgf$zzl) this.zza, (zzgf$zzg) ((zzkg) zzaVar.zzaj()));
            return this;
        }

        private zzb() {
            super(zzgf$zzl.zzc);
        }
    }

    static /* synthetic */ void zza(zzgf$zzl zzgf_zzl, zzgf$zzg zzgf_zzg) {
        zzgf_zzg.getClass();
        zzkm zzkmVar = zzgf_zzl.zzg;
        if (!zzkmVar.zzc()) {
            zzgf_zzl.zzg = zzkg.zza(zzkmVar);
        }
        zzgf_zzl.zzg.add(zzgf_zzg);
    }

    static {
        zzgf$zzl zzgf_zzl = new zzgf$zzl();
        zzc = zzgf_zzl;
        zzkg.zza(zzgf$zzl.class, zzgf_zzl);
    }

    private zzgf$zzl() {
    }
}

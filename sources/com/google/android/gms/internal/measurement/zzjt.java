package com.google.android.gms.internal.measurement;

import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import com.google.android.gms.internal.measurement.zzkg;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public class zzjt {
    static final zzjt zza = new zzjt(true);
    private static volatile zzjt zzc;
    private final Map zzd = Collections.emptyMap();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
    private static final class zza {
        private final Object zza;
        private final int zzb;

        public final int hashCode() {
            return (System.identityHashCode(this.zza) * 65535) + this.zzb;
        }

        zza(Object obj, int i) {
            this.zza = obj;
            this.zzb = i;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            return this.zza == zzaVar.zza && this.zzb == zzaVar.zzb;
        }
    }

    public static zzjt zza() {
        zzjt zzjtVar = zzc;
        if (zzjtVar != null) {
            return zzjtVar;
        }
        synchronized (zzjt.class) {
            try {
                zzjt zzjtVar2 = zzc;
                if (zzjtVar2 != null) {
                    return zzjtVar2;
                }
                zzjt zzjtVarZza = zzkf.zza(zzjt.class);
                zzc = zzjtVarZza;
                return zzjtVarZza;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zzkg.zzd zza(zzlm zzlmVar, int i) {
        WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(this.zzd.get(new zza(zzlmVar, i)));
        return null;
    }

    private zzjt(boolean z) {
    }
}

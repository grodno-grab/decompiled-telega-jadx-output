package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.telegram.tgnet.ConnectionsManager;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzkg extends zzio {
    private static Map<Class<?>, zzkg> zzc = new ConcurrentHashMap();
    private int zzd = -1;
    protected zzmx zzb = zzmx.zzc();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
    protected static class zzc extends zzip {
        public zzc(zzkg zzkgVar) {
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
    public static class zzd extends zzjr {
    }

    private final int zza() {
        return zzma.zza().zza(this).zzb(this);
    }

    protected abstract Object zza(int i, Object obj, Object obj2);

    private final int zzb(zzme zzmeVar) {
        if (zzmeVar == null) {
            return zzma.zza().zza(this).zza(this);
        }
        return zzmeVar.zza(this);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
    public static abstract class zza extends zzin {
        protected zzkg zza;
        private final zzkg zzb;

        @Override // com.google.android.gms.internal.measurement.zzin
        public final /* synthetic */ zzin zza(byte[] bArr, int i, int i2) {
            return zzb(bArr, 0, i2, zzjt.zza);
        }

        @Override // com.google.android.gms.internal.measurement.zzin
        public final /* synthetic */ zzin zza(byte[] bArr, int i, int i2, zzjt zzjtVar) {
            return zzb(bArr, 0, i2, zzjtVar);
        }

        public final zza zza(zzkg zzkgVar) {
            if (this.zzb.equals(zzkgVar)) {
                return this;
            }
            if (!this.zza.zzcq()) {
                zzan();
            }
            zza(this.zza, zzkgVar);
            return this;
        }

        private final zza zzb(byte[] bArr, int i, int i2, zzjt zzjtVar) throws zzkp {
            if (!this.zza.zzcq()) {
                zzan();
            }
            try {
                zzma.zza().zza(this.zza).zza(this.zza, bArr, 0, i2, new zzit(zzjtVar));
                return this;
            } catch (zzkp e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
            } catch (IndexOutOfBoundsException unused) {
                throw zzkp.zzi();
            }
        }

        /* JADX INFO: renamed from: zzah, reason: merged with bridge method [inline-methods] */
        public final zzkg zzaj() {
            zzkg zzkgVar = (zzkg) zzak();
            if (zzkgVar.j_()) {
                return zzkgVar;
            }
            throw new zzmv(zzkgVar);
        }

        @Override // com.google.android.gms.internal.measurement.zzlp
        /* JADX INFO: renamed from: zzai, reason: merged with bridge method [inline-methods] */
        public zzkg zzak() {
            if (!this.zza.zzcq()) {
                return this.zza;
            }
            this.zza.zzco();
            return this.zza;
        }

        @Override // com.google.android.gms.internal.measurement.zzin
        public /* synthetic */ Object clone() {
            zza zzaVar = (zza) this.zzb.zza(zzf.zze, (Object) null, (Object) null);
            zzaVar.zza = (zzkg) zzak();
            return zzaVar;
        }

        protected zza(zzkg zzkgVar) {
            this.zzb = zzkgVar;
            if (zzkgVar.zzcq()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.zza = zzkgVar.zzci();
        }

        protected final void zzam() {
            if (this.zza.zzcq()) {
                return;
            }
            zzan();
        }

        protected void zzan() {
            zzkg zzkgVarZzci = this.zzb.zzci();
            zza(zzkgVarZzci, this.zza);
            this.zza = zzkgVarZzci;
        }

        private static void zza(Object obj, Object obj2) {
            zzma.zza().zza(obj).zza(obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzio
    final int zzcc() {
        return this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // com.google.android.gms.internal.measurement.zzlm
    public final int zzcf() {
        return zza((zzme) null);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
    public enum zzf {
        public static final int zza = 1;
        public static final int zzb = 2;
        public static final int zzc = 3;
        public static final int zzd = 4;
        public static final int zze = 5;
        public static final int zzf = 6;
        public static final int zzg = 7;
        private static final /* synthetic */ int[] zzh = {1, 2, 3, 4, 5, 6, 7};

        public static int[] zza() {
            return (int[]) zzh.clone();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzio
    final int zza(zzme zzmeVar) {
        if (zzcq()) {
            int iZzb = zzb(zzmeVar);
            if (iZzb >= 0) {
                return iZzb;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iZzb);
        }
        if (zzcc() != Integer.MAX_VALUE) {
            return zzcc();
        }
        int iZzb2 = zzb(zzmeVar);
        zzc(iZzb2);
        return iZzb2;
    }

    public int hashCode() {
        if (zzcq()) {
            return zza();
        }
        if (this.zza == 0) {
            this.zza = zza();
        }
        return this.zza;
    }

    protected final zza zzcg() {
        return (zza) zza(zzf.zze, (Object) null, (Object) null);
    }

    protected final zza zza(zzkg zzkgVar) {
        return zzcg().zza(zzkgVar);
    }

    public final zza zzch() {
        return ((zza) zza(zzf.zze, (Object) null, (Object) null)).zza(this);
    }

    static zzkg zza(Class cls) {
        zzkg zzkgVar = zzc.get(cls);
        if (zzkgVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzkgVar = zzc.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzkgVar == null) {
            zzkgVar = (zzkg) ((zzkg) zzmz.zza(cls)).zza(zzf.zzf, (Object) null, (Object) null);
            if (zzkgVar == null) {
                throw new IllegalStateException();
            }
            zzc.put(cls, zzkgVar);
        }
        return zzkgVar;
    }

    final zzkg zzci() {
        return (zzkg) zza(zzf.zzd, (Object) null, (Object) null);
    }

    protected static zzkk zzcj() {
        return zzkh.zzd();
    }

    protected static zzkn zzck() {
        return zzlb.zzd();
    }

    protected static zzkn zza(zzkn zzknVar) {
        return zzknVar.zza(zzknVar.size() << 1);
    }

    protected static zzkm zzcl() {
        return zzmd.zzd();
    }

    protected static zzkm zza(zzkm zzkmVar) {
        return zzkmVar.zza(zzkmVar.size() << 1);
    }

    @Override // com.google.android.gms.internal.measurement.zzlm
    public final /* synthetic */ zzlp zzcm() {
        return (zza) zza(zzf.zze, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.measurement.zzlo
    public final /* synthetic */ zzlm zzal() {
        return (zzkg) zza(zzf.zzf, (Object) null, (Object) null);
    }

    static Object zza(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static Object zza(zzlm zzlmVar, String str, Object[] objArr) {
        return new zzmc(zzlmVar, str, objArr);
    }

    public String toString() {
        return zzlr.zza(this, super.toString());
    }

    protected final void zzco() {
        zzma.zza().zza(this).zzd(this);
        zzcp();
    }

    final void zzcp() {
        this.zzd &= ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    protected static void zza(Class cls, zzkg zzkgVar) {
        zzkgVar.zzcp();
        zzc.put(cls, zzkgVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzio
    final void zzc(int i) {
        if (i < 0) {
            throw new IllegalStateException("serialized size must be non-negative, was " + i);
        }
        this.zzd = (i & ConnectionsManager.DEFAULT_DATACENTER_ID) | (this.zzd & Integer.MIN_VALUE);
    }

    @Override // com.google.android.gms.internal.measurement.zzlm
    public final void zza(zzjn zzjnVar) {
        zzma.zza().zza(this).zza((Object) this, (zznl) zzjp.zza(zzjnVar));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return zzma.zza().zza(this).zzb(this, (zzkg) obj);
        }
        return false;
    }

    public final boolean j_() {
        return zzb(this, true);
    }

    private static final boolean zzb(zzkg zzkgVar, boolean z) {
        byte bByteValue = ((Byte) zzkgVar.zza(zzf.zza, (Object) null, (Object) null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZze = zzma.zza().zza(zzkgVar).zze(zzkgVar);
        if (z) {
            zzkgVar.zza(zzf.zzb, zZze ? zzkgVar : null, (Object) null);
        }
        return zZze;
    }

    final boolean zzcq() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }
}

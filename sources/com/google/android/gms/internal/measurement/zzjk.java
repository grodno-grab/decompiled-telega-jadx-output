package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzjk {
    private static volatile int zzd = 100;
    private int zze;

    public static long zza(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static int zze(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public abstract int zza(int i);

    public abstract int zzc();

    static zzjk zza(byte[] bArr, int i, int i2, boolean z) {
        zzjj zzjjVar = new zzjj(bArr, i2);
        try {
            zzjjVar.zza(i2);
            return zzjjVar;
        } catch (zzkp e) {
            throw new IllegalArgumentException(e);
        }
    }

    private zzjk() {
        this.zze = zzd;
    }
}

package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzio implements zzlm {
    protected int zza = 0;

    abstract int zza(zzme zzmeVar);

    abstract void zzc(int i);

    abstract int zzcc();

    protected static void zza(Iterable iterable, List list) {
        zzin.zza(iterable, list);
    }

    public final byte[] zzce() {
        try {
            byte[] bArr = new byte[zzcf()];
            zzjn zzjnVarZzb = zzjn.zzb(bArr);
            zza(zzjnVarZzb);
            zzjnVarZzb.zzb();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }
}

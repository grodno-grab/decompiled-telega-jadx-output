package com.google.android.gms.measurement.internal;

import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzge extends com.google.android.gms.internal.measurement.zzbx implements zzgf {
    public zzge() {
        super("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
    }

    @Override // com.google.android.gms.internal.measurement.zzbx
    protected final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 2) {
            return false;
        }
        zzor zzorVar = (zzor) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzor.CREATOR);
        com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
        zza(zzorVar);
        return true;
    }
}

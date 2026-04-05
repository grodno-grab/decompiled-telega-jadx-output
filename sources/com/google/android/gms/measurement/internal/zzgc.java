package com.google.android.gms.measurement.internal;

import android.os.IBinder;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgc extends com.google.android.gms.internal.measurement.zzbu implements zzga {
    zzgc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.ITriggerUrisCallback");
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    public final void zza(List list) {
        Parcel parcelB_ = b_();
        parcelB_.writeTypedList(list);
        zzc(2, parcelB_);
    }
}

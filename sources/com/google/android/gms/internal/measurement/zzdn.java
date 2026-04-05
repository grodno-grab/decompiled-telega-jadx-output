package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzdn extends zzbu implements zzdl {
    zzdn(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void beginAdUnitExposure(String str, long j) {
        Parcel parcelB_ = b_();
        parcelB_.writeString(str);
        parcelB_.writeLong(j);
        zzb(23, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel parcelB_ = b_();
        parcelB_.writeString(str);
        parcelB_.writeString(str2);
        zzbw.zza(parcelB_, bundle);
        zzb(9, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void endAdUnitExposure(String str, long j) {
        Parcel parcelB_ = b_();
        parcelB_.writeString(str);
        parcelB_.writeLong(j);
        zzb(24, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void generateEventId(zzdq zzdqVar) {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzdqVar);
        zzb(22, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void getCachedAppInstanceId(zzdq zzdqVar) {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzdqVar);
        zzb(19, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void getConditionalUserProperties(String str, String str2, zzdq zzdqVar) {
        Parcel parcelB_ = b_();
        parcelB_.writeString(str);
        parcelB_.writeString(str2);
        zzbw.zza(parcelB_, zzdqVar);
        zzb(10, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void getCurrentScreenClass(zzdq zzdqVar) {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzdqVar);
        zzb(17, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void getCurrentScreenName(zzdq zzdqVar) {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzdqVar);
        zzb(16, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void getGmpAppId(zzdq zzdqVar) {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzdqVar);
        zzb(21, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void getMaxUserProperties(String str, zzdq zzdqVar) {
        Parcel parcelB_ = b_();
        parcelB_.writeString(str);
        zzbw.zza(parcelB_, zzdqVar);
        zzb(6, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void getUserProperties(String str, String str2, boolean z, zzdq zzdqVar) {
        Parcel parcelB_ = b_();
        parcelB_.writeString(str);
        parcelB_.writeString(str2);
        zzbw.zza(parcelB_, z);
        zzbw.zza(parcelB_, zzdqVar);
        zzb(5, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void initialize(IObjectWrapper iObjectWrapper, zzdz zzdzVar, long j) {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, iObjectWrapper);
        zzbw.zza(parcelB_, zzdzVar);
        parcelB_.writeLong(j);
        zzb(1, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        Parcel parcelB_ = b_();
        parcelB_.writeString(str);
        parcelB_.writeString(str2);
        zzbw.zza(parcelB_, bundle);
        zzbw.zza(parcelB_, z);
        zzbw.zza(parcelB_, z2);
        parcelB_.writeLong(j);
        zzb(2, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void logHealthData(int i, String str, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) {
        Parcel parcelB_ = b_();
        parcelB_.writeInt(i);
        parcelB_.writeString(str);
        zzbw.zza(parcelB_, iObjectWrapper);
        zzbw.zza(parcelB_, iObjectWrapper2);
        zzbw.zza(parcelB_, iObjectWrapper3);
        zzb(33, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void onActivityCreatedByScionActivityInfo(zzeb zzebVar, Bundle bundle, long j) {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzebVar);
        zzbw.zza(parcelB_, bundle);
        parcelB_.writeLong(j);
        zzb(53, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void onActivityDestroyedByScionActivityInfo(zzeb zzebVar, long j) {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzebVar);
        parcelB_.writeLong(j);
        zzb(54, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void onActivityPausedByScionActivityInfo(zzeb zzebVar, long j) {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzebVar);
        parcelB_.writeLong(j);
        zzb(55, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void onActivityResumedByScionActivityInfo(zzeb zzebVar, long j) {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzebVar);
        parcelB_.writeLong(j);
        zzb(56, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void onActivitySaveInstanceStateByScionActivityInfo(zzeb zzebVar, zzdq zzdqVar, long j) {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzebVar);
        zzbw.zza(parcelB_, zzdqVar);
        parcelB_.writeLong(j);
        zzb(57, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void onActivityStartedByScionActivityInfo(zzeb zzebVar, long j) {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzebVar);
        parcelB_.writeLong(j);
        zzb(51, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void onActivityStoppedByScionActivityInfo(zzeb zzebVar, long j) {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzebVar);
        parcelB_.writeLong(j);
        zzb(52, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void registerOnMeasurementEventListener(zzdw zzdwVar) {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzdwVar);
        zzb(35, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void retrieveAndUploadBatches(zzdr zzdrVar) {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzdrVar);
        zzb(58, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void setConditionalUserProperty(Bundle bundle, long j) {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, bundle);
        parcelB_.writeLong(j);
        zzb(8, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void setCurrentScreenByScionActivityInfo(zzeb zzebVar, String str, String str2, long j) {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzebVar);
        parcelB_.writeString(str);
        parcelB_.writeString(str2);
        parcelB_.writeLong(j);
        zzb(50, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void setDataCollectionEnabled(boolean z) {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, z);
        zzb(39, parcelB_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void setUserProperty(String str, String str2, IObjectWrapper iObjectWrapper, boolean z, long j) {
        Parcel parcelB_ = b_();
        parcelB_.writeString(str);
        parcelB_.writeString(str2);
        zzbw.zza(parcelB_, iObjectWrapper);
        zzbw.zza(parcelB_, z);
        parcelB_.writeLong(j);
        zzb(4, parcelB_);
    }
}

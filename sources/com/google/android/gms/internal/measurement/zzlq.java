package com.google.android.gms.internal.measurement;

import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzlq implements zzme {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzmz.zzb();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzlm zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzlu zzn;
    private final zzkw zzo;
    private final zzmu zzp;
    private final zzjv zzq;
    private final zzlj zzr;

    private static double zza(Object obj, long j) {
        return ((Double) zzmz.zze(obj, j)).doubleValue();
    }

    private static boolean zzg(int i) {
        return (i & TLObject.FLAG_29) != 0;
    }

    private static float zzb(Object obj, long j) {
        return ((Float) zzmz.zze(obj, j)).floatValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.measurement.zzme
    public final int zza(Object obj) {
        int i;
        int i2;
        int i3;
        int iZza;
        int iZza2;
        int iZzd;
        boolean z;
        int iZzc;
        int iZzd2;
        int iZzf;
        int iZzg;
        Unsafe unsafe = zzb;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i7 < this.zzc.length) {
            int iZzc2 = zzc(i7);
            int i9 = (267386880 & iZzc2) >>> 20;
            int[] iArr = this.zzc;
            int i10 = iArr[i7];
            int i11 = iArr[i7 + 2];
            int i12 = i11 & i4;
            if (i9 <= 17) {
                if (i12 != i5) {
                    i6 = i12 == i4 ? 0 : unsafe.getInt(obj, i12);
                    i5 = i12;
                }
                i = i5;
                i2 = i6;
                i3 = 1 << (i11 >>> 20);
            } else {
                i = i5;
                i2 = i6;
                i3 = 0;
            }
            long j = iZzc2 & i4;
            if (i9 >= zzkb.zza.zza()) {
                zzkb.zzb.zza();
            }
            switch (i9) {
                case 0:
                    if (zza(obj, i7, i, i2, i3)) {
                        iZza = zzjn.zza(i10, 0.0d);
                        i8 += iZza;
                    }
                    break;
                case 1:
                    if (zza(obj, i7, i, i2, i3)) {
                        iZza = zzjn.zza(i10, 0.0f);
                        i8 += iZza;
                    }
                    break;
                case 2:
                    if (zza(obj, i7, i, i2, i3)) {
                        iZza = zzjn.zzb(i10, unsafe.getLong(obj, j));
                        i8 += iZza;
                    }
                    break;
                case 3:
                    if (zza(obj, i7, i, i2, i3)) {
                        iZza = zzjn.zze(i10, unsafe.getLong(obj, j));
                        i8 += iZza;
                    }
                    break;
                case 4:
                    if (zza(obj, i7, i, i2, i3)) {
                        iZza = zzjn.zzc(i10, unsafe.getInt(obj, j));
                        i8 += iZza;
                    }
                    break;
                case 5:
                    if (zza(obj, i7, i, i2, i3)) {
                        iZza = zzjn.zza(i10, 0L);
                        i8 += iZza;
                    }
                    break;
                case 6:
                    if (zza(obj, i7, i, i2, i3)) {
                        iZza = zzjn.zzb(i10, 0);
                        i8 += iZza;
                    }
                    break;
                case 7:
                    if (zza(obj, i7, i, i2, i3)) {
                        iZza2 = zzjn.zza(i10, true);
                        i8 += iZza2;
                    }
                    break;
                case 8:
                    if (zza(obj, i7, i, i2, i3)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zziy) {
                            iZza2 = zzjn.zza(i10, (zziy) object);
                        } else {
                            iZza2 = zzjn.zza(i10, (String) object);
                        }
                        i8 += iZza2;
                    }
                    break;
                case 9:
                    if (zza(obj, i7, i, i2, i3)) {
                        iZza2 = zzmg.zza(i10, unsafe.getObject(obj, j), zze(i7));
                        i8 += iZza2;
                    }
                    break;
                case 10:
                    if (zza(obj, i7, i, i2, i3)) {
                        iZza2 = zzjn.zza(i10, (zziy) unsafe.getObject(obj, j));
                        i8 += iZza2;
                    }
                    break;
                case 11:
                    if (zza(obj, i7, i, i2, i3)) {
                        iZza2 = zzjn.zzf(i10, unsafe.getInt(obj, j));
                        i8 += iZza2;
                    }
                    break;
                case 12:
                    if (zza(obj, i7, i, i2, i3)) {
                        iZza2 = zzjn.zza(i10, unsafe.getInt(obj, j));
                        i8 += iZza2;
                    }
                    break;
                case 13:
                    if (zza(obj, i7, i, i2, i3)) {
                        iZzd = zzjn.zzd(i10, 0);
                        i8 += iZzd;
                    }
                    break;
                case 14:
                    if (zza(obj, i7, i, i2, i3)) {
                        iZza2 = zzjn.zzc(i10, 0L);
                        i8 += iZza2;
                    }
                    break;
                case 15:
                    if (zza(obj, i7, i, i2, i3)) {
                        iZza2 = zzjn.zze(i10, unsafe.getInt(obj, j));
                        i8 += iZza2;
                    }
                    break;
                case 16:
                    if (zza(obj, i7, i, i2, i3)) {
                        iZza2 = zzjn.zzd(i10, unsafe.getLong(obj, j));
                        i8 += iZza2;
                    }
                    break;
                case 17:
                    if (zza(obj, i7, i, i2, i3)) {
                        iZza2 = zzjn.zza(i10, (zzlm) unsafe.getObject(obj, j), zze(i7));
                        i8 += iZza2;
                    }
                    break;
                case 18:
                    iZza2 = zzmg.zzd(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += iZza2;
                    break;
                case 19:
                    z = false;
                    iZzc = zzmg.zzc(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += iZzc;
                    break;
                case 20:
                    z = false;
                    iZzc = zzmg.zzf(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += iZzc;
                    break;
                case 21:
                    z = false;
                    iZzc = zzmg.zzj(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += iZzc;
                    break;
                case 22:
                    z = false;
                    iZzc = zzmg.zze(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += iZzc;
                    break;
                case 23:
                    z = false;
                    iZzc = zzmg.zzd(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += iZzc;
                    break;
                case 24:
                    z = false;
                    iZzc = zzmg.zzc(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += iZzc;
                    break;
                case 25:
                    z = false;
                    iZzc = zzmg.zza(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += iZzc;
                    break;
                case 26:
                    iZza2 = zzmg.zzb(i10, (List) unsafe.getObject(obj, j));
                    i8 += iZza2;
                    break;
                case 27:
                    iZza2 = zzmg.zzb(i10, (List) unsafe.getObject(obj, j), zze(i7));
                    i8 += iZza2;
                    break;
                case 28:
                    iZza2 = zzmg.zza(i10, (List) unsafe.getObject(obj, j));
                    i8 += iZza2;
                    break;
                case 29:
                    iZza2 = zzmg.zzi(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += iZza2;
                    break;
                case 30:
                    z = false;
                    iZzc = zzmg.zzb(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += iZzc;
                    break;
                case 31:
                    z = false;
                    iZzc = zzmg.zzc(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += iZzc;
                    break;
                case 32:
                    z = false;
                    iZzc = zzmg.zzd(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += iZzc;
                    break;
                case 33:
                    z = false;
                    iZzc = zzmg.zzg(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += iZzc;
                    break;
                case 34:
                    z = false;
                    iZzc = zzmg.zzh(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += iZzc;
                    break;
                case 35:
                    iZzd2 = zzmg.zzd((List) unsafe.getObject(obj, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 36:
                    iZzd2 = zzmg.zzc((List) unsafe.getObject(obj, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 37:
                    iZzd2 = zzmg.zzf((List) unsafe.getObject(obj, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 38:
                    iZzd2 = zzmg.zzj((List) unsafe.getObject(obj, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 39:
                    iZzd2 = zzmg.zze((List) unsafe.getObject(obj, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 40:
                    iZzd2 = zzmg.zzd((List) unsafe.getObject(obj, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 41:
                    iZzd2 = zzmg.zzc((List) unsafe.getObject(obj, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 42:
                    iZzd2 = zzmg.zza((List) unsafe.getObject(obj, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 43:
                    iZzd2 = zzmg.zzi((List) unsafe.getObject(obj, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 44:
                    iZzd2 = zzmg.zzb((List) unsafe.getObject(obj, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 45:
                    iZzd2 = zzmg.zzc((List) unsafe.getObject(obj, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 46:
                    iZzd2 = zzmg.zzd((List) unsafe.getObject(obj, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 47:
                    iZzd2 = zzmg.zzg((List) unsafe.getObject(obj, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 48:
                    iZzd2 = zzmg.zzh((List) unsafe.getObject(obj, j));
                    if (iZzd2 > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd2);
                        iZzd = iZzf + iZzg + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 49:
                    iZza2 = zzmg.zza(i10, (List) unsafe.getObject(obj, j), zze(i7));
                    i8 += iZza2;
                    break;
                case 50:
                    iZza2 = this.zzr.zza(i10, unsafe.getObject(obj, j), zzf(i7));
                    i8 += iZza2;
                    break;
                case 51:
                    if (zzc(obj, i10, i7)) {
                        iZza2 = zzjn.zza(i10, 0.0d);
                        i8 += iZza2;
                    }
                    break;
                case 52:
                    if (zzc(obj, i10, i7)) {
                        iZza2 = zzjn.zza(i10, 0.0f);
                        i8 += iZza2;
                    }
                    break;
                case 53:
                    if (zzc(obj, i10, i7)) {
                        iZza2 = zzjn.zzb(i10, zzd(obj, j));
                        i8 += iZza2;
                    }
                    break;
                case 54:
                    if (zzc(obj, i10, i7)) {
                        iZza2 = zzjn.zze(i10, zzd(obj, j));
                        i8 += iZza2;
                    }
                    break;
                case 55:
                    if (zzc(obj, i10, i7)) {
                        iZza2 = zzjn.zzc(i10, zzc(obj, j));
                        i8 += iZza2;
                    }
                    break;
                case 56:
                    if (zzc(obj, i10, i7)) {
                        iZza2 = zzjn.zza(i10, 0L);
                        i8 += iZza2;
                    }
                    break;
                case 57:
                    if (zzc(obj, i10, i7)) {
                        iZzd = zzjn.zzb(i10, 0);
                        i8 += iZzd;
                    }
                    break;
                case 58:
                    if (zzc(obj, i10, i7)) {
                        iZza2 = zzjn.zza(i10, true);
                        i8 += iZza2;
                    }
                    break;
                case 59:
                    if (zzc(obj, i10, i7)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zziy) {
                            iZza2 = zzjn.zza(i10, (zziy) object2);
                        } else {
                            iZza2 = zzjn.zza(i10, (String) object2);
                        }
                        i8 += iZza2;
                    }
                    break;
                case 60:
                    if (zzc(obj, i10, i7)) {
                        iZza2 = zzmg.zza(i10, unsafe.getObject(obj, j), zze(i7));
                        i8 += iZza2;
                    }
                    break;
                case 61:
                    if (zzc(obj, i10, i7)) {
                        iZza2 = zzjn.zza(i10, (zziy) unsafe.getObject(obj, j));
                        i8 += iZza2;
                    }
                    break;
                case 62:
                    if (zzc(obj, i10, i7)) {
                        iZza2 = zzjn.zzf(i10, zzc(obj, j));
                        i8 += iZza2;
                    }
                    break;
                case 63:
                    if (zzc(obj, i10, i7)) {
                        iZza2 = zzjn.zza(i10, zzc(obj, j));
                        i8 += iZza2;
                    }
                    break;
                case 64:
                    if (zzc(obj, i10, i7)) {
                        iZzd = zzjn.zzd(i10, 0);
                        i8 += iZzd;
                    }
                    break;
                case 65:
                    if (zzc(obj, i10, i7)) {
                        iZza2 = zzjn.zzc(i10, 0L);
                        i8 += iZza2;
                    }
                    break;
                case 66:
                    if (zzc(obj, i10, i7)) {
                        iZza2 = zzjn.zze(i10, zzc(obj, j));
                        i8 += iZza2;
                    }
                    break;
                case 67:
                    if (zzc(obj, i10, i7)) {
                        iZza2 = zzjn.zzd(i10, zzd(obj, j));
                        i8 += iZza2;
                    }
                    break;
                case 68:
                    if (zzc(obj, i10, i7)) {
                        iZza2 = zzjn.zza(i10, (zzlm) unsafe.getObject(obj, j), zze(i7));
                        i8 += iZza2;
                    }
                    break;
            }
            i7 += 3;
            i5 = i;
            i6 = i2;
            i4 = 1048575;
        }
        int iZza3 = 0;
        zzmu zzmuVar = this.zzp;
        int iZza4 = i8 + zzmuVar.zza(zzmuVar.zzd(obj));
        if (!this.zzh) {
            return iZza4;
        }
        zzjw zzjwVarZza = this.zzq.zza(obj);
        int iZzb = zzjwVarZza.zza.zzb();
        for (int i13 = 0; i13 < iZzb; i13++) {
            Map.Entry entryZza = zzjwVarZza.zza.zza(i13);
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(entryZza.getKey());
            iZza3 += zzjw.zza((zzjy) null, entryZza.getValue());
        }
        for (Map.Entry entry : zzjwVarZza.zza.zzc()) {
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(entry.getKey());
            iZza3 += zzjw.zza((zzjy) null, entry.getValue());
        }
        return iZza4 + iZza3;
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final int zzb(Object obj) {
        int i;
        int iZza;
        int length = this.zzc.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iZzc = zzc(i3);
            int i4 = this.zzc[i3];
            long j = 1048575 & iZzc;
            int iHashCode = 37;
            switch ((iZzc & 267386880) >>> 20) {
                case 0:
                    i = i2 * 53;
                    iZza = zzkj.zza(Double.doubleToLongBits(zzmz.zza(obj, j)));
                    i2 = i + iZza;
                    break;
                case 1:
                    i = i2 * 53;
                    iZza = Float.floatToIntBits(zzmz.zzb(obj, j));
                    i2 = i + iZza;
                    break;
                case 2:
                    i = i2 * 53;
                    iZza = zzkj.zza(zzmz.zzd(obj, j));
                    i2 = i + iZza;
                    break;
                case 3:
                    i = i2 * 53;
                    iZza = zzkj.zza(zzmz.zzd(obj, j));
                    i2 = i + iZza;
                    break;
                case 4:
                    i = i2 * 53;
                    iZza = zzmz.zzc(obj, j);
                    i2 = i + iZza;
                    break;
                case 5:
                    i = i2 * 53;
                    iZza = zzkj.zza(zzmz.zzd(obj, j));
                    i2 = i + iZza;
                    break;
                case 6:
                    i = i2 * 53;
                    iZza = zzmz.zzc(obj, j);
                    i2 = i + iZza;
                    break;
                case 7:
                    i = i2 * 53;
                    iZza = zzkj.zza(zzmz.zzh(obj, j));
                    i2 = i + iZza;
                    break;
                case 8:
                    i = i2 * 53;
                    iZza = ((String) zzmz.zze(obj, j)).hashCode();
                    i2 = i + iZza;
                    break;
                case 9:
                    Object objZze = zzmz.zze(obj, j);
                    if (objZze != null) {
                        iHashCode = objZze.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iZza = zzmz.zze(obj, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 11:
                    i = i2 * 53;
                    iZza = zzmz.zzc(obj, j);
                    i2 = i + iZza;
                    break;
                case 12:
                    i = i2 * 53;
                    iZza = zzmz.zzc(obj, j);
                    i2 = i + iZza;
                    break;
                case 13:
                    i = i2 * 53;
                    iZza = zzmz.zzc(obj, j);
                    i2 = i + iZza;
                    break;
                case 14:
                    i = i2 * 53;
                    iZza = zzkj.zza(zzmz.zzd(obj, j));
                    i2 = i + iZza;
                    break;
                case 15:
                    i = i2 * 53;
                    iZza = zzmz.zzc(obj, j);
                    i2 = i + iZza;
                    break;
                case 16:
                    i = i2 * 53;
                    iZza = zzkj.zza(zzmz.zzd(obj, j));
                    i2 = i + iZza;
                    break;
                case 17:
                    Object objZze2 = zzmz.zze(obj, j);
                    if (objZze2 != null) {
                        iHashCode = objZze2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    iZza = zzmz.zze(obj, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 50:
                    i = i2 * 53;
                    iZza = zzmz.zze(obj, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 51:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzkj.zza(Double.doubleToLongBits(zza(obj, j)));
                        i2 = i + iZza;
                    }
                    break;
                case 52:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = Float.floatToIntBits(zzb(obj, j));
                        i2 = i + iZza;
                    }
                    break;
                case 53:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzkj.zza(zzd(obj, j));
                        i2 = i + iZza;
                    }
                    break;
                case 54:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzkj.zza(zzd(obj, j));
                        i2 = i + iZza;
                    }
                    break;
                case 55:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(obj, j);
                        i2 = i + iZza;
                    }
                    break;
                case 56:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzkj.zza(zzd(obj, j));
                        i2 = i + iZza;
                    }
                    break;
                case 57:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(obj, j);
                        i2 = i + iZza;
                    }
                    break;
                case 58:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzkj.zza(zze(obj, j));
                        i2 = i + iZza;
                    }
                    break;
                case 59:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = ((String) zzmz.zze(obj, j)).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 60:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzmz.zze(obj, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 61:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzmz.zze(obj, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 62:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(obj, j);
                        i2 = i + iZza;
                    }
                    break;
                case 63:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(obj, j);
                        i2 = i + iZza;
                    }
                    break;
                case 64:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(obj, j);
                        i2 = i + iZza;
                    }
                    break;
                case 65:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzkj.zza(zzd(obj, j));
                        i2 = i + iZza;
                    }
                    break;
                case 66:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(obj, j);
                        i2 = i + iZza;
                    }
                    break;
                case 67:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzkj.zza(zzd(obj, j));
                        i2 = i + iZza;
                    }
                    break;
                case 68:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzmz.zze(obj, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.zzp.zzd(obj).hashCode();
        return this.zzh ? (iHashCode2 * 53) + this.zzq.zza(obj).hashCode() : iHashCode2;
    }

    private static int zzc(Object obj, long j) {
        return ((Integer) zzmz.zze(obj, j)).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:457:0x0b50 A[PHI: r4 r8 r9 r20 r27
      0x0b50: PHI (r4v78 com.google.android.gms.internal.measurement.zzit) = 
      (r4v51 com.google.android.gms.internal.measurement.zzit)
      (r4v52 com.google.android.gms.internal.measurement.zzit)
      (r4v53 com.google.android.gms.internal.measurement.zzit)
      (r4v54 com.google.android.gms.internal.measurement.zzit)
      (r4v55 com.google.android.gms.internal.measurement.zzit)
      (r4v57 com.google.android.gms.internal.measurement.zzit)
      (r4v58 com.google.android.gms.internal.measurement.zzit)
      (r4v59 com.google.android.gms.internal.measurement.zzit)
      (r4v68 com.google.android.gms.internal.measurement.zzit)
      (r4v73 com.google.android.gms.internal.measurement.zzit)
      (r4v79 com.google.android.gms.internal.measurement.zzit)
     binds: [B:455:0x0b3c, B:452:0x0b20, B:449:0x0b04, B:446:0x0ae9, B:443:0x0ace, B:439:0x0ab0, B:432:0x0a8a, B:430:0x0a7e, B:398:0x09b5, B:394:0x098f, B:385:0x0932] A[DONT_GENERATE, DONT_INLINE]
      0x0b50: PHI (r8v78 int) = 
      (r8v56 int)
      (r8v57 int)
      (r8v58 int)
      (r8v59 int)
      (r8v60 int)
      (r8v62 int)
      (r8v63 int)
      (r8v64 int)
      (r8v70 int)
      (r8v73 int)
      (r8v79 int)
     binds: [B:455:0x0b3c, B:452:0x0b20, B:449:0x0b04, B:446:0x0ae9, B:443:0x0ace, B:439:0x0ab0, B:432:0x0a8a, B:430:0x0a7e, B:398:0x09b5, B:394:0x098f, B:385:0x0932] A[DONT_GENERATE, DONT_INLINE]
      0x0b50: PHI (r9v84 int) = 
      (r9v59 int)
      (r9v60 int)
      (r9v61 int)
      (r9v62 int)
      (r9v63 int)
      (r9v65 int)
      (r9v66 int)
      (r9v67 int)
      (r9v76 int)
      (r9v78 int)
      (r9v85 int)
     binds: [B:455:0x0b3c, B:452:0x0b20, B:449:0x0b04, B:446:0x0ae9, B:443:0x0ace, B:439:0x0ab0, B:432:0x0a8a, B:430:0x0a7e, B:398:0x09b5, B:394:0x098f, B:385:0x0932] A[DONT_GENERATE, DONT_INLINE]
      0x0b50: PHI (r20v52 int) = 
      (r20v31 int)
      (r20v32 int)
      (r20v33 int)
      (r20v34 int)
      (r20v35 int)
      (r20v37 int)
      (r20v38 int)
      (r20v39 int)
      (r20v44 int)
      (r20v47 int)
      (r20v53 int)
     binds: [B:455:0x0b3c, B:452:0x0b20, B:449:0x0b04, B:446:0x0ae9, B:443:0x0ace, B:439:0x0ab0, B:432:0x0a8a, B:430:0x0a7e, B:398:0x09b5, B:394:0x098f, B:385:0x0932] A[DONT_GENERATE, DONT_INLINE]
      0x0b50: PHI (r27v13 sun.misc.Unsafe) = 
      (r27v7 sun.misc.Unsafe)
      (r27v7 sun.misc.Unsafe)
      (r27v7 sun.misc.Unsafe)
      (r27v7 sun.misc.Unsafe)
      (r27v7 sun.misc.Unsafe)
      (r27v7 sun.misc.Unsafe)
      (r27v7 sun.misc.Unsafe)
      (r27v8 sun.misc.Unsafe)
      (r27v7 sun.misc.Unsafe)
      (r27v7 sun.misc.Unsafe)
      (r27v7 sun.misc.Unsafe)
     binds: [B:455:0x0b3c, B:452:0x0b20, B:449:0x0b04, B:446:0x0ae9, B:443:0x0ace, B:439:0x0ab0, B:432:0x0a8a, B:430:0x0a7e, B:398:0x09b5, B:394:0x098f, B:385:0x0932] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:459:0x0b53  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x08ae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:537:0x0bd4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:579:0x089e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final int zza(java.lang.Object r31, byte[] r32, int r33, int r34, int r35, com.google.android.gms.internal.measurement.zzit r36) throws com.google.android.gms.internal.measurement.zzkp {
        /*
            Method dump skipped, instruction units count: 3278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlq.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.zzit):int");
    }

    private final int zza(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zza(i, 0);
    }

    private final int zzb(int i) {
        return this.zzc[i + 2];
    }

    private final int zza(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private final int zzc(int i) {
        return this.zzc[i + 1];
    }

    private static long zzd(Object obj, long j) {
        return ((Long) zzmz.zze(obj, j)).longValue();
    }

    private final zzkl zzd(int i) {
        return (zzkl) this.zzd[((i / 3) << 1) + 1];
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x038c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static com.google.android.gms.internal.measurement.zzlq zza(java.lang.Class r32, com.google.android.gms.internal.measurement.zzlk r33, com.google.android.gms.internal.measurement.zzlu r34, com.google.android.gms.internal.measurement.zzkw r35, com.google.android.gms.internal.measurement.zzmu r36, com.google.android.gms.internal.measurement.zzjv r37, com.google.android.gms.internal.measurement.zzlj r38) {
        /*
            Method dump skipped, instruction units count: 1043
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlq.zza(java.lang.Class, com.google.android.gms.internal.measurement.zzlk, com.google.android.gms.internal.measurement.zzlu, com.google.android.gms.internal.measurement.zzkw, com.google.android.gms.internal.measurement.zzmu, com.google.android.gms.internal.measurement.zzjv, com.google.android.gms.internal.measurement.zzlj):com.google.android.gms.internal.measurement.zzlq");
    }

    private final zzme zze(int i) {
        int i2 = (i / 3) << 1;
        zzme zzmeVar = (zzme) this.zzd[i2];
        if (zzmeVar != null) {
            return zzmeVar;
        }
        zzme zzmeVarZza = zzma.zza().zza((Class) this.zzd[i2 + 1]);
        this.zzd[i2] = zzmeVarZza;
        return zzmeVarZza;
    }

    static zzmx zzc(Object obj) {
        zzkg zzkgVar = (zzkg) obj;
        zzmx zzmxVar = zzkgVar.zzb;
        if (zzmxVar != zzmx.zzc()) {
            return zzmxVar;
        }
        zzmx zzmxVarZzd = zzmx.zzd();
        zzkgVar.zzb = zzmxVarZzd;
        return zzmxVarZzd;
    }

    private final Object zza(Object obj, int i, Object obj2, zzmu zzmuVar, Object obj3) {
        zzkl zzklVarZzd;
        int i2 = this.zzc[i];
        Object objZze = zzmz.zze(obj, zzc(i) & 1048575);
        return (objZze == null || (zzklVarZzd = zzd(i)) == null) ? obj2 : zza(i, i2, this.zzr.zze(objZze), zzklVarZzd, obj2, zzmuVar, obj3);
    }

    private final Object zza(int i, int i2, Map map, zzkl zzklVar, Object obj, zzmu zzmuVar, Object obj2) {
        this.zzr.zza(zzf(i));
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!zzklVar.zza(((Integer) entry.getValue()).intValue())) {
                if (obj == null) {
                    obj = zzmuVar.zzc(obj2);
                }
                zzjd zzjdVarZzc = zziy.zzc(zzle.zza(null, entry.getKey(), entry.getValue()));
                try {
                    zzle.zza(zzjdVarZzc.zzb(), null, entry.getKey(), entry.getValue());
                    zzmuVar.zza(obj, i2, zzjdVarZzc.zza());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return obj;
    }

    private final Object zzf(int i) {
        return this.zzd[(i / 3) << 1];
    }

    private final Object zza(Object obj, int i) {
        zzme zzmeVarZze = zze(i);
        long jZzc = zzc(i) & 1048575;
        if (!zzc(obj, i)) {
            return zzmeVarZze.zza();
        }
        Object object = zzb.getObject(obj, jZzc);
        if (zzg(object)) {
            return object;
        }
        Object objZza = zzmeVarZze.zza();
        if (object != null) {
            zzmeVarZze.zza(objZza, object);
        }
        return objZza;
    }

    private final Object zza(Object obj, int i, int i2) {
        zzme zzmeVarZze = zze(i2);
        if (!zzc(obj, i, i2)) {
            return zzmeVarZze.zza();
        }
        Object object = zzb.getObject(obj, zzc(i2) & 1048575);
        if (zzg(object)) {
            return object;
        }
        Object objZza = zzmeVarZze.zza();
        if (object != null) {
            zzmeVarZze.zza(objZza, object);
        }
        return objZza;
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final Object zza() {
        return this.zzn.zza(this.zzg);
    }

    private static Field zza(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private zzlq(int[] iArr, Object[] objArr, int i, int i2, zzlm zzlmVar, boolean z, int[] iArr2, int i3, int i4, zzlu zzluVar, zzkw zzkwVar, zzmu zzmuVar, zzjv zzjvVar, zzlj zzljVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzlmVar instanceof zzkg;
        this.zzh = zzjvVar != null && zzjvVar.zza(zzlmVar);
        this.zzj = false;
        this.zzk = iArr2;
        this.zzl = i3;
        this.zzm = i4;
        this.zzn = zzluVar;
        this.zzo = zzkwVar;
        this.zzp = zzmuVar;
        this.zzq = zzjvVar;
        this.zzg = zzlmVar;
        this.zzr = zzljVar;
    }

    private static void zzf(Object obj) {
        if (zzg(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + String.valueOf(obj));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    @Override // com.google.android.gms.internal.measurement.zzme
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzd(java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlq.zzd(java.lang.Object):void");
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final void zza(Object obj, Object obj2) {
        zzf(obj);
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzc = zzc(i);
            long j = 1048575 & iZzc;
            int i2 = this.zzc[i];
            switch ((iZzc & 267386880) >>> 20) {
                case 0:
                    if (zzc(obj2, i)) {
                        zzmz.zza(obj, j, zzmz.zza(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 1:
                    if (zzc(obj2, i)) {
                        zzmz.zza(obj, j, zzmz.zzb(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 2:
                    if (zzc(obj2, i)) {
                        zzmz.zza(obj, j, zzmz.zzd(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 3:
                    if (zzc(obj2, i)) {
                        zzmz.zza(obj, j, zzmz.zzd(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 4:
                    if (zzc(obj2, i)) {
                        zzmz.zza(obj, j, zzmz.zzc(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 5:
                    if (zzc(obj2, i)) {
                        zzmz.zza(obj, j, zzmz.zzd(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 6:
                    if (zzc(obj2, i)) {
                        zzmz.zza(obj, j, zzmz.zzc(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 7:
                    if (zzc(obj2, i)) {
                        zzmz.zzc(obj, j, zzmz.zzh(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 8:
                    if (zzc(obj2, i)) {
                        zzmz.zza(obj, j, zzmz.zze(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 9:
                    zza(obj, obj2, i);
                    break;
                case 10:
                    if (zzc(obj2, i)) {
                        zzmz.zza(obj, j, zzmz.zze(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 11:
                    if (zzc(obj2, i)) {
                        zzmz.zza(obj, j, zzmz.zzc(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 12:
                    if (zzc(obj2, i)) {
                        zzmz.zza(obj, j, zzmz.zzc(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 13:
                    if (zzc(obj2, i)) {
                        zzmz.zza(obj, j, zzmz.zzc(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 14:
                    if (zzc(obj2, i)) {
                        zzmz.zza(obj, j, zzmz.zzd(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 15:
                    if (zzc(obj2, i)) {
                        zzmz.zza(obj, j, zzmz.zzc(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 16:
                    if (zzc(obj2, i)) {
                        zzmz.zza(obj, j, zzmz.zzd(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 17:
                    zza(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzo.zza(obj, obj2, j);
                    break;
                case 50:
                    zzmg.zza(this.zzr, obj, obj2, j);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzc(obj2, i2, i)) {
                        zzmz.zza(obj, j, zzmz.zze(obj2, j));
                        zzb(obj, i2, i);
                    }
                    break;
                case 60:
                    zzb(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzc(obj2, i2, i)) {
                        zzmz.zza(obj, j, zzmz.zze(obj2, j));
                        zzb(obj, i2, i);
                    }
                    break;
                case 68:
                    zzb(obj, obj2, i);
                    break;
            }
        }
        zzmg.zza(this.zzp, obj, obj2);
        if (this.zzh) {
            zzmg.zza(this.zzq, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final void zza(Object obj, byte[] bArr, int i, int i2, zzit zzitVar) throws zzkp {
        zza(obj, bArr, i, i2, 0, zzitVar);
    }

    private final void zza(Object obj, Object obj2, int i) {
        if (zzc(obj2, i)) {
            long jZzc = zzc(i) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(obj2, jZzc);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + String.valueOf(obj2));
            }
            zzme zzmeVarZze = zze(i);
            if (!zzc(obj, i)) {
                if (!zzg(object)) {
                    unsafe.putObject(obj, jZzc, object);
                } else {
                    Object objZza = zzmeVarZze.zza();
                    zzmeVarZze.zza(objZza, object);
                    unsafe.putObject(obj, jZzc, objZza);
                }
                zzb(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, jZzc);
            if (!zzg(object2)) {
                Object objZza2 = zzmeVarZze.zza();
                zzmeVarZze.zza(objZza2, object2);
                unsafe.putObject(obj, jZzc, objZza2);
                object2 = objZza2;
            }
            zzmeVarZze.zza(object2, object);
        }
    }

    private final void zzb(Object obj, Object obj2, int i) {
        int i2 = this.zzc[i];
        if (zzc(obj2, i2, i)) {
            long jZzc = zzc(i) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(obj2, jZzc);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + String.valueOf(obj2));
            }
            zzme zzmeVarZze = zze(i);
            if (!zzc(obj, i2, i)) {
                if (!zzg(object)) {
                    unsafe.putObject(obj, jZzc, object);
                } else {
                    Object objZza = zzmeVarZze.zza();
                    zzmeVarZze.zza(objZza, object);
                    unsafe.putObject(obj, jZzc, objZza);
                }
                zzb(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, jZzc);
            if (!zzg(object2)) {
                Object objZza2 = zzmeVarZze.zza();
                zzmeVarZze.zza(objZza2, object2);
                unsafe.putObject(obj, jZzc, objZza2);
                object2 = objZza2;
            }
            zzmeVarZze.zza(object2, object);
        }
    }

    private final void zzb(Object obj, int i) {
        int iZzb = zzb(i);
        long j = 1048575 & iZzb;
        if (j == 1048575) {
            return;
        }
        zzmz.zza(obj, j, (1 << (iZzb >>> 20)) | zzmz.zzc(obj, j));
    }

    private final void zzb(Object obj, int i, int i2) {
        zzmz.zza(obj, zzb(i2) & 1048575, i);
    }

    private final void zza(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzc(i) & 1048575, obj2);
        zzb(obj, i);
    }

    private final void zza(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzc(i2) & 1048575, obj2);
        zzb(obj, i, i2);
    }

    private final void zza(zznl zznlVar, int i, Object obj, int i2) {
        if (obj != null) {
            this.zzr.zza(zzf(i2));
            zznlVar.zza(i, (zzlh) null, this.zzr.zzd(obj));
        }
    }

    private static void zza(int i, Object obj, zznl zznlVar) {
        if (obj instanceof String) {
            zznlVar.zza(i, (String) obj);
        } else {
            zznlVar.zza(i, (zziy) obj);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:176:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    @Override // com.google.android.gms.internal.measurement.zzme
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(java.lang.Object r24, com.google.android.gms.internal.measurement.zznl r25) {
        /*
            Method dump skipped, instruction units count: 3272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlq.zza(java.lang.Object, com.google.android.gms.internal.measurement.zznl):void");
    }

    private static void zza(zzmu zzmuVar, Object obj, zznl zznlVar) {
        zzmuVar.zzb(zzmuVar.zzd(obj), zznlVar);
    }

    private final boolean zzc(Object obj, Object obj2, int i) {
        return zzc(obj, i) == zzc(obj2, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    @Override // com.google.android.gms.internal.measurement.zzme
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzb(java.lang.Object r10, java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlq.zzb(java.lang.Object, java.lang.Object):boolean");
    }

    private final boolean zzc(Object obj, int i) {
        int iZzb = zzb(i);
        long j = iZzb & 1048575;
        if (j != 1048575) {
            return (zzmz.zzc(obj, j) & (1 << (iZzb >>> 20))) != 0;
        }
        int iZzc = zzc(i);
        long j2 = iZzc & 1048575;
        switch ((iZzc & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(zzmz.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzmz.zzb(obj, j2)) != 0;
            case 2:
                return zzmz.zzd(obj, j2) != 0;
            case 3:
                return zzmz.zzd(obj, j2) != 0;
            case 4:
                return zzmz.zzc(obj, j2) != 0;
            case 5:
                return zzmz.zzd(obj, j2) != 0;
            case 6:
                return zzmz.zzc(obj, j2) != 0;
            case 7:
                return zzmz.zzh(obj, j2);
            case 8:
                Object objZze = zzmz.zze(obj, j2);
                if (objZze instanceof String) {
                    return !((String) objZze).isEmpty();
                }
                if (objZze instanceof zziy) {
                    return !zziy.zza.equals(objZze);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzmz.zze(obj, j2) != null;
            case 10:
                return !zziy.zza.equals(zzmz.zze(obj, j2));
            case 11:
                return zzmz.zzc(obj, j2) != 0;
            case 12:
                return zzmz.zzc(obj, j2) != 0;
            case 13:
                return zzmz.zzc(obj, j2) != 0;
            case 14:
                return zzmz.zzd(obj, j2) != 0;
            case 15:
                return zzmz.zzc(obj, j2) != 0;
            case 16:
                return zzmz.zzd(obj, j2) != 0;
            case 17:
                return zzmz.zze(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zza(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzc(obj, i);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a2  */
    @Override // com.google.android.gms.internal.measurement.zzme
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zze(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlq.zze(java.lang.Object):boolean");
    }

    private static boolean zza(Object obj, int i, zzme zzmeVar) {
        return zzmeVar.zze(zzmz.zze(obj, i & 1048575));
    }

    private static boolean zzg(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzkg) {
            return ((zzkg) obj).zzcq();
        }
        return true;
    }

    private final boolean zzc(Object obj, int i, int i2) {
        return zzmz.zzc(obj, (long) (zzb(i2) & 1048575)) == i;
    }

    private static boolean zze(Object obj, long j) {
        return ((Boolean) zzmz.zze(obj, j)).booleanValue();
    }
}

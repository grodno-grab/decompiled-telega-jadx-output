package com.google.android.gms.internal.vision;

import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class zzko implements zzlc {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzma.zzc();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzkk zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final boolean zzk;
    private final int[] zzl;
    private final int zzm;
    private final int zzn;
    private final zzks zzo;
    private final zzju zzp;
    private final zzlu zzq;
    private final zziq zzr;
    private final zzkh zzs;

    private zzko(int[] iArr, Object[] objArr, int i, int i2, zzkk zzkkVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, zzks zzksVar, zzju zzjuVar, zzlu zzluVar, zziq zziqVar, zzkh zzkhVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzkkVar instanceof zzjb;
        this.zzj = z;
        this.zzh = zziqVar != null && zziqVar.zza(zzkkVar);
        this.zzk = false;
        this.zzl = iArr2;
        this.zzm = i3;
        this.zzn = i4;
        this.zzo = zzksVar;
        this.zzp = zzjuVar;
        this.zzq = zzluVar;
        this.zzr = zziqVar;
        this.zzg = zzkkVar;
        this.zzs = zzkhVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x038b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static com.google.android.gms.internal.vision.zzko zza(java.lang.Class r31, com.google.android.gms.internal.vision.zzki r32, com.google.android.gms.internal.vision.zzks r33, com.google.android.gms.internal.vision.zzju r34, com.google.android.gms.internal.vision.zzlu r35, com.google.android.gms.internal.vision.zziq r36, com.google.android.gms.internal.vision.zzkh r37) {
        /*
            Method dump skipped, instruction units count: 1032
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzko.zza(java.lang.Class, com.google.android.gms.internal.vision.zzki, com.google.android.gms.internal.vision.zzks, com.google.android.gms.internal.vision.zzju, com.google.android.gms.internal.vision.zzlu, com.google.android.gms.internal.vision.zziq, com.google.android.gms.internal.vision.zzkh):com.google.android.gms.internal.vision.zzko");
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
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40 + name.length() + String.valueOf(string).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(string);
            throw new RuntimeException(sb.toString());
        }
    }

    @Override // com.google.android.gms.internal.vision.zzlc
    public final Object zza() {
        return this.zzo.zza(this.zzg);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    @Override // com.google.android.gms.internal.vision.zzlc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zza(java.lang.Object r10, java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzko.zza(java.lang.Object, java.lang.Object):boolean");
    }

    @Override // com.google.android.gms.internal.vision.zzlc
    public final int zza(Object obj) {
        int i;
        int iZza;
        int length = this.zzc.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iZzd = zzd(i3);
            int i4 = this.zzc[i3];
            long j = 1048575 & iZzd;
            int iHashCode = 37;
            switch ((iZzd & 267386880) >>> 20) {
                case 0:
                    i = i2 * 53;
                    iZza = zzjf.zza(Double.doubleToLongBits(zzma.zze(obj, j)));
                    i2 = i + iZza;
                    break;
                case 1:
                    i = i2 * 53;
                    iZza = Float.floatToIntBits(zzma.zzd(obj, j));
                    i2 = i + iZza;
                    break;
                case 2:
                    i = i2 * 53;
                    iZza = zzjf.zza(zzma.zzb(obj, j));
                    i2 = i + iZza;
                    break;
                case 3:
                    i = i2 * 53;
                    iZza = zzjf.zza(zzma.zzb(obj, j));
                    i2 = i + iZza;
                    break;
                case 4:
                    i = i2 * 53;
                    iZza = zzma.zza(obj, j);
                    i2 = i + iZza;
                    break;
                case 5:
                    i = i2 * 53;
                    iZza = zzjf.zza(zzma.zzb(obj, j));
                    i2 = i + iZza;
                    break;
                case 6:
                    i = i2 * 53;
                    iZza = zzma.zza(obj, j);
                    i2 = i + iZza;
                    break;
                case 7:
                    i = i2 * 53;
                    iZza = zzjf.zza(zzma.zzc(obj, j));
                    i2 = i + iZza;
                    break;
                case 8:
                    i = i2 * 53;
                    iZza = ((String) zzma.zzf(obj, j)).hashCode();
                    i2 = i + iZza;
                    break;
                case 9:
                    Object objZzf = zzma.zzf(obj, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iZza = zzma.zzf(obj, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 11:
                    i = i2 * 53;
                    iZza = zzma.zza(obj, j);
                    i2 = i + iZza;
                    break;
                case 12:
                    i = i2 * 53;
                    iZza = zzma.zza(obj, j);
                    i2 = i + iZza;
                    break;
                case 13:
                    i = i2 * 53;
                    iZza = zzma.zza(obj, j);
                    i2 = i + iZza;
                    break;
                case 14:
                    i = i2 * 53;
                    iZza = zzjf.zza(zzma.zzb(obj, j));
                    i2 = i + iZza;
                    break;
                case 15:
                    i = i2 * 53;
                    iZza = zzma.zza(obj, j);
                    i2 = i + iZza;
                    break;
                case 16:
                    i = i2 * 53;
                    iZza = zzjf.zza(zzma.zzb(obj, j));
                    i2 = i + iZza;
                    break;
                case 17:
                    Object objZzf2 = zzma.zzf(obj, j);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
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
                    iZza = zzma.zzf(obj, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 50:
                    i = i2 * 53;
                    iZza = zzma.zzf(obj, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 51:
                    if (zza(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjf.zza(Double.doubleToLongBits(zzb(obj, j)));
                        i2 = i + iZza;
                    }
                    break;
                case 52:
                    if (zza(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = Float.floatToIntBits(zzc(obj, j));
                        i2 = i + iZza;
                    }
                    break;
                case 53:
                    if (zza(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjf.zza(zze(obj, j));
                        i2 = i + iZza;
                    }
                    break;
                case 54:
                    if (zza(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjf.zza(zze(obj, j));
                        i2 = i + iZza;
                    }
                    break;
                case 55:
                    if (zza(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(obj, j);
                        i2 = i + iZza;
                    }
                    break;
                case 56:
                    if (zza(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjf.zza(zze(obj, j));
                        i2 = i + iZza;
                    }
                    break;
                case 57:
                    if (zza(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(obj, j);
                        i2 = i + iZza;
                    }
                    break;
                case 58:
                    if (zza(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjf.zza(zzf(obj, j));
                        i2 = i + iZza;
                    }
                    break;
                case 59:
                    if (zza(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = ((String) zzma.zzf(obj, j)).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 60:
                    if (zza(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzma.zzf(obj, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 61:
                    if (zza(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzma.zzf(obj, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 62:
                    if (zza(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(obj, j);
                        i2 = i + iZza;
                    }
                    break;
                case 63:
                    if (zza(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(obj, j);
                        i2 = i + iZza;
                    }
                    break;
                case 64:
                    if (zza(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(obj, j);
                        i2 = i + iZza;
                    }
                    break;
                case 65:
                    if (zza(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjf.zza(zze(obj, j));
                        i2 = i + iZza;
                    }
                    break;
                case 66:
                    if (zza(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(obj, j);
                        i2 = i + iZza;
                    }
                    break;
                case 67:
                    if (zza(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjf.zza(zze(obj, j));
                        i2 = i + iZza;
                    }
                    break;
                case 68:
                    if (zza(obj, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzma.zzf(obj, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.zzq.zzb(obj).hashCode();
        return this.zzh ? (iHashCode2 * 53) + this.zzr.zza(obj).hashCode() : iHashCode2;
    }

    @Override // com.google.android.gms.internal.vision.zzlc
    public final void zzb(Object obj, Object obj2) {
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzd = zzd(i);
            long j = 1048575 & iZzd;
            int i2 = this.zzc[i];
            switch ((iZzd & 267386880) >>> 20) {
                case 0:
                    if (zza(obj2, i)) {
                        zzma.zza(obj, j, zzma.zze(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 1:
                    if (zza(obj2, i)) {
                        zzma.zza(obj, j, zzma.zzd(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 2:
                    if (zza(obj2, i)) {
                        zzma.zza(obj, j, zzma.zzb(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 3:
                    if (zza(obj2, i)) {
                        zzma.zza(obj, j, zzma.zzb(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 4:
                    if (zza(obj2, i)) {
                        zzma.zza(obj, j, zzma.zza(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 5:
                    if (zza(obj2, i)) {
                        zzma.zza(obj, j, zzma.zzb(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 6:
                    if (zza(obj2, i)) {
                        zzma.zza(obj, j, zzma.zza(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 7:
                    if (zza(obj2, i)) {
                        zzma.zza(obj, j, zzma.zzc(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 8:
                    if (zza(obj2, i)) {
                        zzma.zza(obj, j, zzma.zzf(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 9:
                    zza(obj, obj2, i);
                    break;
                case 10:
                    if (zza(obj2, i)) {
                        zzma.zza(obj, j, zzma.zzf(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 11:
                    if (zza(obj2, i)) {
                        zzma.zza(obj, j, zzma.zza(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 12:
                    if (zza(obj2, i)) {
                        zzma.zza(obj, j, zzma.zza(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 13:
                    if (zza(obj2, i)) {
                        zzma.zza(obj, j, zzma.zza(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 14:
                    if (zza(obj2, i)) {
                        zzma.zza(obj, j, zzma.zzb(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 15:
                    if (zza(obj2, i)) {
                        zzma.zza(obj, j, zzma.zza(obj2, j));
                        zzb(obj, i);
                    }
                    break;
                case 16:
                    if (zza(obj2, i)) {
                        zzma.zza(obj, j, zzma.zzb(obj2, j));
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
                    this.zzp.zza(obj, obj2, j);
                    break;
                case 50:
                    zzle.zza(this.zzs, obj, obj2, j);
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
                    if (zza(obj2, i2, i)) {
                        zzma.zza(obj, j, zzma.zzf(obj2, j));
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
                    if (zza(obj2, i2, i)) {
                        zzma.zza(obj, j, zzma.zzf(obj2, j));
                        zzb(obj, i2, i);
                    }
                    break;
                case 68:
                    zzb(obj, obj2, i);
                    break;
            }
        }
        zzle.zza(this.zzq, obj, obj2);
        if (this.zzh) {
            zzle.zza(this.zzr, obj, obj2);
        }
    }

    private final void zza(Object obj, Object obj2, int i) {
        long jZzd = zzd(i) & 1048575;
        if (zza(obj2, i)) {
            Object objZzf = zzma.zzf(obj, jZzd);
            Object objZzf2 = zzma.zzf(obj2, jZzd);
            if (objZzf != null && objZzf2 != null) {
                zzma.zza(obj, jZzd, zzjf.zza(objZzf, objZzf2));
                zzb(obj, i);
            } else if (objZzf2 != null) {
                zzma.zza(obj, jZzd, objZzf2);
                zzb(obj, i);
            }
        }
    }

    private final void zzb(Object obj, Object obj2, int i) {
        int iZzd = zzd(i);
        int i2 = this.zzc[i];
        long j = iZzd & 1048575;
        if (zza(obj2, i2, i)) {
            Object objZzf = zza(obj, i2, i) ? zzma.zzf(obj, j) : null;
            Object objZzf2 = zzma.zzf(obj2, j);
            if (objZzf != null && objZzf2 != null) {
                zzma.zza(obj, j, zzjf.zza(objZzf, objZzf2));
                zzb(obj, i2, i);
            } else if (objZzf2 != null) {
                zzma.zza(obj, j, objZzf2);
                zzb(obj, i2, i);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.vision.zzlc
    public final int zzb(Object obj) {
        int i;
        boolean z;
        int i2;
        long j;
        int iZzd;
        int iZzb;
        int iZzb2;
        int iZzh;
        int iZzi;
        int iZze;
        int iZzg;
        int iZzb3;
        int iZzi2;
        int iZze2;
        int iZzg2;
        int i3 = 267386880;
        int i4 = 1048575;
        int i5 = 1;
        int i6 = 0;
        if (this.zzj) {
            Unsafe unsafe = zzb;
            int i7 = 0;
            int i8 = 0;
            while (i7 < this.zzc.length) {
                int iZzd2 = zzd(i7);
                int i9 = (iZzd2 & i3) >>> 20;
                int i10 = this.zzc[i7];
                long j2 = iZzd2 & 1048575;
                if (i9 >= zziv.zza.zza() && i9 <= zziv.zzb.zza()) {
                    int i11 = this.zzc[i7 + 2];
                }
                switch (i9) {
                    case 0:
                        if (zza(obj, i7)) {
                            iZzb3 = zzii.zzb(i10, 0.0d);
                            i8 += iZzb3;
                        }
                        break;
                    case 1:
                        if (zza(obj, i7)) {
                            iZzb3 = zzii.zzb(i10, 0.0f);
                            i8 += iZzb3;
                        }
                        break;
                    case 2:
                        if (zza(obj, i7)) {
                            iZzb3 = zzii.zzd(i10, zzma.zzb(obj, j2));
                            i8 += iZzb3;
                        }
                        break;
                    case 3:
                        if (zza(obj, i7)) {
                            iZzb3 = zzii.zze(i10, zzma.zzb(obj, j2));
                            i8 += iZzb3;
                        }
                        break;
                    case 4:
                        if (zza(obj, i7)) {
                            iZzb3 = zzii.zzf(i10, zzma.zza(obj, j2));
                            i8 += iZzb3;
                        }
                        break;
                    case 5:
                        if (zza(obj, i7)) {
                            iZzb3 = zzii.zzg(i10, 0L);
                            i8 += iZzb3;
                        }
                        break;
                    case 6:
                        if (zza(obj, i7)) {
                            iZzb3 = zzii.zzi(i10, 0);
                            i8 += iZzb3;
                        }
                        break;
                    case 7:
                        if (zza(obj, i7)) {
                            iZzb3 = zzii.zzb(i10, true);
                            i8 += iZzb3;
                        }
                        break;
                    case 8:
                        if (zza(obj, i7)) {
                            Object objZzf = zzma.zzf(obj, j2);
                            if (objZzf instanceof zzht) {
                                iZzb3 = zzii.zzc(i10, (zzht) objZzf);
                            } else {
                                iZzb3 = zzii.zzb(i10, (String) objZzf);
                            }
                            i8 += iZzb3;
                        }
                        break;
                    case 9:
                        if (zza(obj, i7)) {
                            iZzb3 = zzle.zza(i10, zzma.zzf(obj, j2), zza(i7));
                            i8 += iZzb3;
                        }
                        break;
                    case 10:
                        if (zza(obj, i7)) {
                            iZzb3 = zzii.zzc(i10, (zzht) zzma.zzf(obj, j2));
                            i8 += iZzb3;
                        }
                        break;
                    case 11:
                        if (zza(obj, i7)) {
                            iZzb3 = zzii.zzg(i10, zzma.zza(obj, j2));
                            i8 += iZzb3;
                        }
                        break;
                    case 12:
                        if (zza(obj, i7)) {
                            iZzb3 = zzii.zzk(i10, zzma.zza(obj, j2));
                            i8 += iZzb3;
                        }
                        break;
                    case 13:
                        if (zza(obj, i7)) {
                            iZzb3 = zzii.zzj(i10, 0);
                            i8 += iZzb3;
                        }
                        break;
                    case 14:
                        if (zza(obj, i7)) {
                            iZzb3 = zzii.zzh(i10, 0L);
                            i8 += iZzb3;
                        }
                        break;
                    case 15:
                        if (zza(obj, i7)) {
                            iZzb3 = zzii.zzh(i10, zzma.zza(obj, j2));
                            i8 += iZzb3;
                        }
                        break;
                    case 16:
                        if (zza(obj, i7)) {
                            iZzb3 = zzii.zzf(i10, zzma.zzb(obj, j2));
                            i8 += iZzb3;
                        }
                        break;
                    case 17:
                        if (zza(obj, i7)) {
                            iZzb3 = zzii.zzc(i10, (zzkk) zzma.zzf(obj, j2), zza(i7));
                            i8 += iZzb3;
                        }
                        break;
                    case 18:
                        iZzb3 = zzle.zzi(i10, zza(obj, j2), false);
                        i8 += iZzb3;
                        break;
                    case 19:
                        iZzb3 = zzle.zzh(i10, zza(obj, j2), false);
                        i8 += iZzb3;
                        break;
                    case 20:
                        iZzb3 = zzle.zza(i10, zza(obj, j2), false);
                        i8 += iZzb3;
                        break;
                    case 21:
                        iZzb3 = zzle.zzb(i10, zza(obj, j2), false);
                        i8 += iZzb3;
                        break;
                    case 22:
                        iZzb3 = zzle.zze(i10, zza(obj, j2), false);
                        i8 += iZzb3;
                        break;
                    case 23:
                        iZzb3 = zzle.zzi(i10, zza(obj, j2), false);
                        i8 += iZzb3;
                        break;
                    case 24:
                        iZzb3 = zzle.zzh(i10, zza(obj, j2), false);
                        i8 += iZzb3;
                        break;
                    case 25:
                        iZzb3 = zzle.zzj(i10, zza(obj, j2), false);
                        i8 += iZzb3;
                        break;
                    case 26:
                        iZzb3 = zzle.zza(i10, zza(obj, j2));
                        i8 += iZzb3;
                        break;
                    case 27:
                        iZzb3 = zzle.zza(i10, zza(obj, j2), zza(i7));
                        i8 += iZzb3;
                        break;
                    case 28:
                        iZzb3 = zzle.zzb(i10, zza(obj, j2));
                        i8 += iZzb3;
                        break;
                    case 29:
                        iZzb3 = zzle.zzf(i10, zza(obj, j2), false);
                        i8 += iZzb3;
                        break;
                    case 30:
                        iZzb3 = zzle.zzd(i10, zza(obj, j2), false);
                        i8 += iZzb3;
                        break;
                    case 31:
                        iZzb3 = zzle.zzh(i10, zza(obj, j2), false);
                        i8 += iZzb3;
                        break;
                    case 32:
                        iZzb3 = zzle.zzi(i10, zza(obj, j2), false);
                        i8 += iZzb3;
                        break;
                    case 33:
                        iZzb3 = zzle.zzg(i10, zza(obj, j2), false);
                        i8 += iZzb3;
                        break;
                    case 34:
                        iZzb3 = zzle.zzc(i10, zza(obj, j2), false);
                        i8 += iZzb3;
                        break;
                    case 35:
                        iZzi2 = zzle.zzi((List) unsafe.getObject(obj, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb3 = iZze2 + iZzg2 + iZzi2;
                            i8 += iZzb3;
                        }
                        break;
                    case 36:
                        iZzi2 = zzle.zzh((List) unsafe.getObject(obj, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb3 = iZze2 + iZzg2 + iZzi2;
                            i8 += iZzb3;
                        }
                        break;
                    case 37:
                        iZzi2 = zzle.zza((List) unsafe.getObject(obj, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb3 = iZze2 + iZzg2 + iZzi2;
                            i8 += iZzb3;
                        }
                        break;
                    case 38:
                        iZzi2 = zzle.zzb((List) unsafe.getObject(obj, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb3 = iZze2 + iZzg2 + iZzi2;
                            i8 += iZzb3;
                        }
                        break;
                    case 39:
                        iZzi2 = zzle.zze((List) unsafe.getObject(obj, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb3 = iZze2 + iZzg2 + iZzi2;
                            i8 += iZzb3;
                        }
                        break;
                    case 40:
                        iZzi2 = zzle.zzi((List) unsafe.getObject(obj, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb3 = iZze2 + iZzg2 + iZzi2;
                            i8 += iZzb3;
                        }
                        break;
                    case 41:
                        iZzi2 = zzle.zzh((List) unsafe.getObject(obj, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb3 = iZze2 + iZzg2 + iZzi2;
                            i8 += iZzb3;
                        }
                        break;
                    case 42:
                        iZzi2 = zzle.zzj((List) unsafe.getObject(obj, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb3 = iZze2 + iZzg2 + iZzi2;
                            i8 += iZzb3;
                        }
                        break;
                    case 43:
                        iZzi2 = zzle.zzf((List) unsafe.getObject(obj, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb3 = iZze2 + iZzg2 + iZzi2;
                            i8 += iZzb3;
                        }
                        break;
                    case 44:
                        iZzi2 = zzle.zzd((List) unsafe.getObject(obj, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb3 = iZze2 + iZzg2 + iZzi2;
                            i8 += iZzb3;
                        }
                        break;
                    case 45:
                        iZzi2 = zzle.zzh((List) unsafe.getObject(obj, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb3 = iZze2 + iZzg2 + iZzi2;
                            i8 += iZzb3;
                        }
                        break;
                    case 46:
                        iZzi2 = zzle.zzi((List) unsafe.getObject(obj, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb3 = iZze2 + iZzg2 + iZzi2;
                            i8 += iZzb3;
                        }
                        break;
                    case 47:
                        iZzi2 = zzle.zzg((List) unsafe.getObject(obj, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb3 = iZze2 + iZzg2 + iZzi2;
                            i8 += iZzb3;
                        }
                        break;
                    case 48:
                        iZzi2 = zzle.zzc((List) unsafe.getObject(obj, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzii.zze(i10);
                            iZzg2 = zzii.zzg(iZzi2);
                            iZzb3 = iZze2 + iZzg2 + iZzi2;
                            i8 += iZzb3;
                        }
                        break;
                    case 49:
                        iZzb3 = zzle.zzb(i10, zza(obj, j2), zza(i7));
                        i8 += iZzb3;
                        break;
                    case 50:
                        iZzb3 = this.zzs.zza(i10, zzma.zzf(obj, j2), zzb(i7));
                        i8 += iZzb3;
                        break;
                    case 51:
                        if (zza(obj, i10, i7)) {
                            iZzb3 = zzii.zzb(i10, 0.0d);
                            i8 += iZzb3;
                        }
                        break;
                    case 52:
                        if (zza(obj, i10, i7)) {
                            iZzb3 = zzii.zzb(i10, 0.0f);
                            i8 += iZzb3;
                        }
                        break;
                    case 53:
                        if (zza(obj, i10, i7)) {
                            iZzb3 = zzii.zzd(i10, zze(obj, j2));
                            i8 += iZzb3;
                        }
                        break;
                    case 54:
                        if (zza(obj, i10, i7)) {
                            iZzb3 = zzii.zze(i10, zze(obj, j2));
                            i8 += iZzb3;
                        }
                        break;
                    case 55:
                        if (zza(obj, i10, i7)) {
                            iZzb3 = zzii.zzf(i10, zzd(obj, j2));
                            i8 += iZzb3;
                        }
                        break;
                    case 56:
                        if (zza(obj, i10, i7)) {
                            iZzb3 = zzii.zzg(i10, 0L);
                            i8 += iZzb3;
                        }
                        break;
                    case 57:
                        if (zza(obj, i10, i7)) {
                            iZzb3 = zzii.zzi(i10, 0);
                            i8 += iZzb3;
                        }
                        break;
                    case 58:
                        if (zza(obj, i10, i7)) {
                            iZzb3 = zzii.zzb(i10, true);
                            i8 += iZzb3;
                        }
                        break;
                    case 59:
                        if (zza(obj, i10, i7)) {
                            Object objZzf2 = zzma.zzf(obj, j2);
                            if (objZzf2 instanceof zzht) {
                                iZzb3 = zzii.zzc(i10, (zzht) objZzf2);
                            } else {
                                iZzb3 = zzii.zzb(i10, (String) objZzf2);
                            }
                            i8 += iZzb3;
                        }
                        break;
                    case 60:
                        if (zza(obj, i10, i7)) {
                            iZzb3 = zzle.zza(i10, zzma.zzf(obj, j2), zza(i7));
                            i8 += iZzb3;
                        }
                        break;
                    case 61:
                        if (zza(obj, i10, i7)) {
                            iZzb3 = zzii.zzc(i10, (zzht) zzma.zzf(obj, j2));
                            i8 += iZzb3;
                        }
                        break;
                    case 62:
                        if (zza(obj, i10, i7)) {
                            iZzb3 = zzii.zzg(i10, zzd(obj, j2));
                            i8 += iZzb3;
                        }
                        break;
                    case 63:
                        if (zza(obj, i10, i7)) {
                            iZzb3 = zzii.zzk(i10, zzd(obj, j2));
                            i8 += iZzb3;
                        }
                        break;
                    case 64:
                        if (zza(obj, i10, i7)) {
                            iZzb3 = zzii.zzj(i10, 0);
                            i8 += iZzb3;
                        }
                        break;
                    case 65:
                        if (zza(obj, i10, i7)) {
                            iZzb3 = zzii.zzh(i10, 0L);
                            i8 += iZzb3;
                        }
                        break;
                    case 66:
                        if (zza(obj, i10, i7)) {
                            iZzb3 = zzii.zzh(i10, zzd(obj, j2));
                            i8 += iZzb3;
                        }
                        break;
                    case 67:
                        if (zza(obj, i10, i7)) {
                            iZzb3 = zzii.zzf(i10, zze(obj, j2));
                            i8 += iZzb3;
                        }
                        break;
                    case 68:
                        if (zza(obj, i10, i7)) {
                            iZzb3 = zzii.zzc(i10, (zzkk) zzma.zzf(obj, j2), zza(i7));
                            i8 += iZzb3;
                        }
                        break;
                }
                i7 += 3;
                i3 = 267386880;
            }
            return i8 + zza(this.zzq, obj);
        }
        Unsafe unsafe2 = zzb;
        int i12 = 1048575;
        int i13 = 0;
        int iZzb4 = 0;
        int i14 = 0;
        while (i13 < this.zzc.length) {
            int iZzd3 = zzd(i13);
            int[] iArr = this.zzc;
            int i15 = iArr[i13];
            int i16 = (iZzd3 & 267386880) >>> 20;
            if (i16 <= 17) {
                int i17 = iArr[i13 + 2];
                int i18 = i17 & i4;
                i = i5 << (i17 >>> 20);
                if (i18 != i12) {
                    i14 = unsafe2.getInt(obj, i18);
                    i12 = i18;
                }
            } else {
                i = 0;
            }
            long j3 = iZzd3 & i4;
            switch (i16) {
                case 0:
                    z = false;
                    i2 = 0;
                    j = 0;
                    if ((i14 & i) != 0) {
                        iZzb4 += zzii.zzb(i15, 0.0d);
                    }
                    break;
                case 1:
                    i2 = 0;
                    j = 0;
                    if ((i14 & i) != 0) {
                        z = false;
                        iZzb4 += zzii.zzb(i15, 0.0f);
                    } else {
                        z = false;
                    }
                    break;
                case 2:
                    i2 = 0;
                    j = 0;
                    if ((i & i14) != 0) {
                        iZzd = zzii.zzd(i15, unsafe2.getLong(obj, j3));
                        iZzb4 += iZzd;
                    }
                    z = false;
                    break;
                case 3:
                    i2 = 0;
                    j = 0;
                    if ((i & i14) != 0) {
                        iZzd = zzii.zze(i15, unsafe2.getLong(obj, j3));
                        iZzb4 += iZzd;
                    }
                    z = false;
                    break;
                case 4:
                    i2 = 0;
                    j = 0;
                    if ((i & i14) != 0) {
                        iZzd = zzii.zzf(i15, unsafe2.getInt(obj, j3));
                        iZzb4 += iZzd;
                    }
                    z = false;
                    break;
                case 5:
                    i2 = 0;
                    j = 0;
                    if ((i14 & i) != 0) {
                        iZzd = zzii.zzg(i15, 0L);
                        iZzb4 += iZzd;
                    }
                    z = false;
                    break;
                case 6:
                    i2 = 0;
                    if ((i14 & i) != 0) {
                        iZzb4 += zzii.zzi(i15, 0);
                    }
                    z = false;
                    j = 0;
                    break;
                case 7:
                    if ((i14 & i) != 0) {
                        iZzb = zzii.zzb(i15, true);
                        iZzb4 += iZzb;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 8:
                    if ((i14 & i) != 0) {
                        Object object = unsafe2.getObject(obj, j3);
                        if (object instanceof zzht) {
                            iZzb2 = zzii.zzc(i15, (zzht) object);
                        } else {
                            iZzb2 = zzii.zzb(i15, (String) object);
                        }
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 9:
                    if ((i14 & i) != 0) {
                        iZzb2 = zzle.zza(i15, unsafe2.getObject(obj, j3), zza(i13));
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 10:
                    if ((i14 & i) != 0) {
                        iZzb2 = zzii.zzc(i15, (zzht) unsafe2.getObject(obj, j3));
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 11:
                    if ((i14 & i) != 0) {
                        iZzb2 = zzii.zzg(i15, unsafe2.getInt(obj, j3));
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 12:
                    if ((i14 & i) != 0) {
                        iZzb2 = zzii.zzk(i15, unsafe2.getInt(obj, j3));
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 13:
                    if ((i14 & i) != 0) {
                        iZzb = zzii.zzj(i15, 0);
                        iZzb4 += iZzb;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 14:
                    if ((i14 & i) != 0) {
                        iZzb2 = zzii.zzh(i15, 0L);
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 15:
                    if ((i14 & i) != 0) {
                        iZzb2 = zzii.zzh(i15, unsafe2.getInt(obj, j3));
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 16:
                    if ((i14 & i) != 0) {
                        iZzb2 = zzii.zzf(i15, unsafe2.getLong(obj, j3));
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 17:
                    if ((i14 & i) != 0) {
                        iZzb2 = zzii.zzc(i15, (zzkk) unsafe2.getObject(obj, j3), zza(i13));
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 18:
                    iZzb2 = zzle.zzi(i15, (List) unsafe2.getObject(obj, j3), false);
                    iZzb4 += iZzb2;
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 19:
                    i2 = 0;
                    iZzh = zzle.zzh(i15, (List) unsafe2.getObject(obj, j3), false);
                    iZzb4 += iZzh;
                    z = false;
                    j = 0;
                    break;
                case 20:
                    i2 = 0;
                    iZzh = zzle.zza(i15, (List) unsafe2.getObject(obj, j3), false);
                    iZzb4 += iZzh;
                    z = false;
                    j = 0;
                    break;
                case 21:
                    i2 = 0;
                    iZzh = zzle.zzb(i15, (List) unsafe2.getObject(obj, j3), false);
                    iZzb4 += iZzh;
                    z = false;
                    j = 0;
                    break;
                case 22:
                    i2 = 0;
                    iZzh = zzle.zze(i15, (List) unsafe2.getObject(obj, j3), false);
                    iZzb4 += iZzh;
                    z = false;
                    j = 0;
                    break;
                case 23:
                    i2 = 0;
                    iZzh = zzle.zzi(i15, (List) unsafe2.getObject(obj, j3), false);
                    iZzb4 += iZzh;
                    z = false;
                    j = 0;
                    break;
                case 24:
                    i2 = 0;
                    iZzh = zzle.zzh(i15, (List) unsafe2.getObject(obj, j3), false);
                    iZzb4 += iZzh;
                    z = false;
                    j = 0;
                    break;
                case 25:
                    i2 = 0;
                    iZzh = zzle.zzj(i15, (List) unsafe2.getObject(obj, j3), false);
                    iZzb4 += iZzh;
                    z = false;
                    j = 0;
                    break;
                case 26:
                    iZzb2 = zzle.zza(i15, (List) unsafe2.getObject(obj, j3));
                    iZzb4 += iZzb2;
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 27:
                    iZzb2 = zzle.zza(i15, (List) unsafe2.getObject(obj, j3), zza(i13));
                    iZzb4 += iZzb2;
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 28:
                    iZzb2 = zzle.zzb(i15, (List) unsafe2.getObject(obj, j3));
                    iZzb4 += iZzb2;
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 29:
                    iZzb2 = zzle.zzf(i15, (List) unsafe2.getObject(obj, j3), false);
                    iZzb4 += iZzb2;
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 30:
                    i2 = 0;
                    iZzh = zzle.zzd(i15, (List) unsafe2.getObject(obj, j3), false);
                    iZzb4 += iZzh;
                    z = false;
                    j = 0;
                    break;
                case 31:
                    i2 = 0;
                    iZzh = zzle.zzh(i15, (List) unsafe2.getObject(obj, j3), false);
                    iZzb4 += iZzh;
                    z = false;
                    j = 0;
                    break;
                case 32:
                    i2 = 0;
                    iZzh = zzle.zzi(i15, (List) unsafe2.getObject(obj, j3), false);
                    iZzb4 += iZzh;
                    z = false;
                    j = 0;
                    break;
                case 33:
                    i2 = 0;
                    iZzh = zzle.zzg(i15, (List) unsafe2.getObject(obj, j3), false);
                    iZzb4 += iZzh;
                    z = false;
                    j = 0;
                    break;
                case 34:
                    i2 = 0;
                    iZzh = zzle.zzc(i15, (List) unsafe2.getObject(obj, j3), false);
                    iZzb4 += iZzh;
                    z = false;
                    j = 0;
                    break;
                case 35:
                    iZzi = zzle.zzi((List) unsafe2.getObject(obj, j3));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb4 += iZzb;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 36:
                    iZzi = zzle.zzh((List) unsafe2.getObject(obj, j3));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb4 += iZzb;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 37:
                    iZzi = zzle.zza((List) unsafe2.getObject(obj, j3));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb4 += iZzb;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 38:
                    iZzi = zzle.zzb((List) unsafe2.getObject(obj, j3));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb4 += iZzb;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 39:
                    iZzi = zzle.zze((List) unsafe2.getObject(obj, j3));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb4 += iZzb;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 40:
                    iZzi = zzle.zzi((List) unsafe2.getObject(obj, j3));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb4 += iZzb;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 41:
                    iZzi = zzle.zzh((List) unsafe2.getObject(obj, j3));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb4 += iZzb;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 42:
                    iZzi = zzle.zzj((List) unsafe2.getObject(obj, j3));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb4 += iZzb;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 43:
                    iZzi = zzle.zzf((List) unsafe2.getObject(obj, j3));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb4 += iZzb;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 44:
                    iZzi = zzle.zzd((List) unsafe2.getObject(obj, j3));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb4 += iZzb;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 45:
                    iZzi = zzle.zzh((List) unsafe2.getObject(obj, j3));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb4 += iZzb;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 46:
                    iZzi = zzle.zzi((List) unsafe2.getObject(obj, j3));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb4 += iZzb;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 47:
                    iZzi = zzle.zzg((List) unsafe2.getObject(obj, j3));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb4 += iZzb;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 48:
                    iZzi = zzle.zzc((List) unsafe2.getObject(obj, j3));
                    if (iZzi > 0) {
                        iZze = zzii.zze(i15);
                        iZzg = zzii.zzg(iZzi);
                        iZzb = iZze + iZzg + iZzi;
                        iZzb4 += iZzb;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 49:
                    iZzb2 = zzle.zzb(i15, (List) unsafe2.getObject(obj, j3), zza(i13));
                    iZzb4 += iZzb2;
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 50:
                    iZzb2 = this.zzs.zza(i15, unsafe2.getObject(obj, j3), zzb(i13));
                    iZzb4 += iZzb2;
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 51:
                    if (zza(obj, i15, i13)) {
                        iZzb2 = zzii.zzb(i15, 0.0d);
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 52:
                    if (zza(obj, i15, i13)) {
                        iZzb = zzii.zzb(i15, 0.0f);
                        iZzb4 += iZzb;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 53:
                    if (zza(obj, i15, i13)) {
                        iZzb2 = zzii.zzd(i15, zze(obj, j3));
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 54:
                    if (zza(obj, i15, i13)) {
                        iZzb2 = zzii.zze(i15, zze(obj, j3));
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 55:
                    if (zza(obj, i15, i13)) {
                        iZzb2 = zzii.zzf(i15, zzd(obj, j3));
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 56:
                    if (zza(obj, i15, i13)) {
                        iZzb2 = zzii.zzg(i15, 0L);
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 57:
                    if (zza(obj, i15, i13)) {
                        iZzb = zzii.zzi(i15, 0);
                        iZzb4 += iZzb;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 58:
                    if (zza(obj, i15, i13)) {
                        iZzb = zzii.zzb(i15, true);
                        iZzb4 += iZzb;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 59:
                    if (zza(obj, i15, i13)) {
                        Object object2 = unsafe2.getObject(obj, j3);
                        if (object2 instanceof zzht) {
                            iZzb2 = zzii.zzc(i15, (zzht) object2);
                        } else {
                            iZzb2 = zzii.zzb(i15, (String) object2);
                        }
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 60:
                    if (zza(obj, i15, i13)) {
                        iZzb2 = zzle.zza(i15, unsafe2.getObject(obj, j3), zza(i13));
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 61:
                    if (zza(obj, i15, i13)) {
                        iZzb2 = zzii.zzc(i15, (zzht) unsafe2.getObject(obj, j3));
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 62:
                    if (zza(obj, i15, i13)) {
                        iZzb2 = zzii.zzg(i15, zzd(obj, j3));
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 63:
                    if (zza(obj, i15, i13)) {
                        iZzb2 = zzii.zzk(i15, zzd(obj, j3));
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 64:
                    if (zza(obj, i15, i13)) {
                        iZzb = zzii.zzj(i15, 0);
                        iZzb4 += iZzb;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 65:
                    if (zza(obj, i15, i13)) {
                        iZzb2 = zzii.zzh(i15, 0L);
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 66:
                    if (zza(obj, i15, i13)) {
                        iZzb2 = zzii.zzh(i15, zzd(obj, j3));
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 67:
                    if (zza(obj, i15, i13)) {
                        iZzb2 = zzii.zzf(i15, zze(obj, j3));
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                case 68:
                    if (zza(obj, i15, i13)) {
                        iZzb2 = zzii.zzc(i15, (zzkk) unsafe2.getObject(obj, j3), zza(i13));
                        iZzb4 += iZzb2;
                    }
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
                default:
                    z = false;
                    i2 = 0;
                    j = 0;
                    break;
            }
            i13 += 3;
            i6 = i2;
            i4 = 1048575;
            i5 = 1;
        }
        int iZzc = i6;
        int iZza = iZzb4 + zza(this.zzq, obj);
        if (!this.zzh) {
            return iZza;
        }
        zziu zziuVarZza = this.zzr.zza(obj);
        for (int i19 = iZzc; i19 < zziuVarZza.zza.zzc(); i19++) {
            Map.Entry entryZzb = zziuVarZza.zza.zzb(i19);
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(entryZzb.getKey());
            iZzc += zziu.zzc(null, entryZzb.getValue());
        }
        for (Map.Entry entry : zziuVarZza.zza.zzd()) {
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(entry.getKey());
            iZzc += zziu.zzc(null, entry.getValue());
        }
        return iZza + iZzc;
    }

    private static int zza(zzlu zzluVar, Object obj) {
        return zzluVar.zzf(zzluVar.zzb(obj));
    }

    private static List zza(Object obj, long j) {
        return (List) zzma.zzf(obj, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    @Override // com.google.android.gms.internal.vision.zzlc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(java.lang.Object r14, com.google.android.gms.internal.vision.zzmr r15) {
        /*
            Method dump skipped, instruction units count: 2916
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzko.zza(java.lang.Object, com.google.android.gms.internal.vision.zzmr):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzb(java.lang.Object r18, com.google.android.gms.internal.vision.zzmr r19) {
        /*
            Method dump skipped, instruction units count: 1334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzko.zzb(java.lang.Object, com.google.android.gms.internal.vision.zzmr):void");
    }

    private final void zza(zzmr zzmrVar, int i, Object obj, int i2) {
        if (obj != null) {
            this.zzs.zzb(zzb(i2));
            zzmrVar.zza(i, (zzkf) null, this.zzs.zzc(obj));
        }
    }

    private static void zza(zzlu zzluVar, Object obj, zzmr zzmrVar) {
        zzluVar.zza(zzluVar.zzb(obj), zzmrVar);
    }

    private static zzlx zze(Object obj) {
        zzjb zzjbVar = (zzjb) obj;
        zzlx zzlxVar = zzjbVar.zzb;
        if (zzlxVar != zzlx.zza()) {
            return zzlxVar;
        }
        zzlx zzlxVarZzb = zzlx.zzb();
        zzjbVar.zzb = zzlxVarZzb;
        return zzlxVarZzb;
    }

    private final int zza(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzhn zzhnVar) throws zzjk {
        int iZza;
        int iZza2 = i;
        Unsafe unsafe = zzb;
        zzjl zzjlVarZza = (zzjl) unsafe.getObject(obj, j2);
        if (!zzjlVarZza.zza()) {
            int size = zzjlVarZza.size();
            zzjlVarZza = zzjlVarZza.zza(size == 0 ? 10 : size << 1);
            unsafe.putObject(obj, j2, zzjlVarZza);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    int iZza3 = zzhl.zza(bArr, iZza2, zzhnVar);
                    int i8 = zzhnVar.zza + iZza3;
                    if (iZza3 < i8) {
                        zzhl.zzc(bArr, iZza3);
                        throw null;
                    }
                    if (iZza3 == i8) {
                        return iZza3;
                    }
                    throw zzjk.zza();
                }
                if (i5 == 1) {
                    zzhl.zzc(bArr, i);
                    throw null;
                }
                break;
            case 19:
            case 36:
                if (i5 == 2) {
                    int iZza4 = zzhl.zza(bArr, iZza2, zzhnVar);
                    int i9 = zzhnVar.zza + iZza4;
                    if (iZza4 < i9) {
                        zzhl.zzd(bArr, iZza4);
                        throw null;
                    }
                    if (iZza4 == i9) {
                        return iZza4;
                    }
                    throw zzjk.zza();
                }
                if (i5 == 5) {
                    zzhl.zzd(bArr, i);
                    throw null;
                }
                break;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    int iZza5 = zzhl.zza(bArr, iZza2, zzhnVar);
                    int i10 = zzhnVar.zza + iZza5;
                    if (iZza5 < i10) {
                        zzhl.zzb(bArr, iZza5, zzhnVar);
                        throw null;
                    }
                    if (iZza5 == i10) {
                        return iZza5;
                    }
                    throw zzjk.zza();
                }
                if (i5 == 0) {
                    zzhl.zzb(bArr, iZza2, zzhnVar);
                    long j3 = zzhnVar.zzb;
                    throw null;
                }
                break;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return zzhl.zza(bArr, iZza2, zzjlVarZza, zzhnVar);
                }
                if (i5 == 0) {
                    return zzhl.zza(i3, bArr, i, i2, zzjlVarZza, zzhnVar);
                }
                break;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    int iZza6 = zzhl.zza(bArr, iZza2, zzhnVar);
                    int i11 = zzhnVar.zza + iZza6;
                    if (iZza6 < i11) {
                        zzhl.zzb(bArr, iZza6);
                        throw null;
                    }
                    if (iZza6 == i11) {
                        return iZza6;
                    }
                    throw zzjk.zza();
                }
                if (i5 == 1) {
                    zzhl.zzb(bArr, i);
                    throw null;
                }
                break;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    zzjd zzjdVar = (zzjd) zzjlVarZza;
                    int iZza7 = zzhl.zza(bArr, iZza2, zzhnVar);
                    int i12 = zzhnVar.zza + iZza7;
                    while (iZza7 < i12) {
                        zzjdVar.zzc(zzhl.zza(bArr, iZza7));
                        iZza7 += 4;
                    }
                    if (iZza7 == i12) {
                        return iZza7;
                    }
                    throw zzjk.zza();
                }
                if (i5 == 5) {
                    zzjd zzjdVar2 = (zzjd) zzjlVarZza;
                    zzjdVar2.zzc(zzhl.zza(bArr, i));
                    while (true) {
                        int i13 = iZza2 + 4;
                        if (i13 >= i2) {
                            return i13;
                        }
                        iZza2 = zzhl.zza(bArr, i13, zzhnVar);
                        if (i3 != zzhnVar.zza) {
                            return i13;
                        }
                        zzjdVar2.zzc(zzhl.zza(bArr, iZza2));
                    }
                }
                break;
            case 25:
            case 42:
                if (i5 == 2) {
                    int iZza8 = zzhl.zza(bArr, iZza2, zzhnVar);
                    int i14 = zzhnVar.zza + iZza8;
                    if (iZza8 < i14) {
                        zzhl.zzb(bArr, iZza8, zzhnVar);
                        throw null;
                    }
                    if (iZza8 == i14) {
                        return iZza8;
                    }
                    throw zzjk.zza();
                }
                if (i5 == 0) {
                    zzhl.zzb(bArr, iZza2, zzhnVar);
                    long j4 = zzhnVar.zzb;
                    throw null;
                }
                break;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int iZza9 = zzhl.zza(bArr, iZza2, zzhnVar);
                        int i15 = zzhnVar.zza;
                        if (i15 < 0) {
                            throw zzjk.zzb();
                        }
                        if (i15 == 0) {
                            zzjlVarZza.add("");
                        } else {
                            zzjlVarZza.add(new String(bArr, iZza9, i15, zzjf.zza));
                            iZza9 += i15;
                        }
                        while (iZza9 < i2) {
                            int iZza10 = zzhl.zza(bArr, iZza9, zzhnVar);
                            if (i3 != zzhnVar.zza) {
                                return iZza9;
                            }
                            iZza9 = zzhl.zza(bArr, iZza10, zzhnVar);
                            int i16 = zzhnVar.zza;
                            if (i16 < 0) {
                                throw zzjk.zzb();
                            }
                            if (i16 == 0) {
                                zzjlVarZza.add("");
                            } else {
                                zzjlVarZza.add(new String(bArr, iZza9, i16, zzjf.zza));
                                iZza9 += i16;
                            }
                        }
                        return iZza9;
                    }
                    int iZza11 = zzhl.zza(bArr, iZza2, zzhnVar);
                    int i17 = zzhnVar.zza;
                    if (i17 < 0) {
                        throw zzjk.zzb();
                    }
                    if (i17 == 0) {
                        zzjlVarZza.add("");
                    } else {
                        int i18 = iZza11 + i17;
                        if (!zzmd.zza(bArr, iZza11, i18)) {
                            throw zzjk.zzh();
                        }
                        zzjlVarZza.add(new String(bArr, iZza11, i17, zzjf.zza));
                        iZza11 = i18;
                    }
                    while (iZza11 < i2) {
                        int iZza12 = zzhl.zza(bArr, iZza11, zzhnVar);
                        if (i3 != zzhnVar.zza) {
                            return iZza11;
                        }
                        iZza11 = zzhl.zza(bArr, iZza12, zzhnVar);
                        int i19 = zzhnVar.zza;
                        if (i19 < 0) {
                            throw zzjk.zzb();
                        }
                        if (i19 == 0) {
                            zzjlVarZza.add("");
                        } else {
                            int i20 = iZza11 + i19;
                            if (!zzmd.zza(bArr, iZza11, i20)) {
                                throw zzjk.zzh();
                            }
                            zzjlVarZza.add(new String(bArr, iZza11, i19, zzjf.zza));
                            iZza11 = i20;
                        }
                    }
                    return iZza11;
                }
                break;
            case 27:
                if (i5 == 2) {
                    return zzhl.zza(zza(i6), i3, bArr, i, i2, zzjlVarZza, zzhnVar);
                }
                break;
            case 28:
                if (i5 == 2) {
                    int iZza13 = zzhl.zza(bArr, iZza2, zzhnVar);
                    int i21 = zzhnVar.zza;
                    if (i21 < 0) {
                        throw zzjk.zzb();
                    }
                    if (i21 > bArr.length - iZza13) {
                        throw zzjk.zza();
                    }
                    if (i21 == 0) {
                        zzjlVarZza.add(zzht.zza);
                    } else {
                        zzjlVarZza.add(zzht.zza(bArr, iZza13, i21));
                        iZza13 += i21;
                    }
                    while (iZza13 < i2) {
                        int iZza14 = zzhl.zza(bArr, iZza13, zzhnVar);
                        if (i3 != zzhnVar.zza) {
                            return iZza13;
                        }
                        iZza13 = zzhl.zza(bArr, iZza14, zzhnVar);
                        int i22 = zzhnVar.zza;
                        if (i22 < 0) {
                            throw zzjk.zzb();
                        }
                        if (i22 > bArr.length - iZza13) {
                            throw zzjk.zza();
                        }
                        if (i22 == 0) {
                            zzjlVarZza.add(zzht.zza);
                        } else {
                            zzjlVarZza.add(zzht.zza(bArr, iZza13, i22));
                            iZza13 += i22;
                        }
                    }
                    return iZza13;
                }
                break;
            case 30:
            case 44:
                if (i5 == 2) {
                    iZza = zzhl.zza(bArr, iZza2, zzjlVarZza, zzhnVar);
                } else if (i5 == 0) {
                    iZza = zzhl.zza(i3, bArr, i, i2, zzjlVarZza, zzhnVar);
                }
                zzjb zzjbVar = (zzjb) obj;
                zzlx zzlxVar = zzjbVar.zzb;
                zzlx zzlxVar2 = (zzlx) zzle.zza(i4, zzjlVarZza, zzc(i6), zzlxVar != zzlx.zza() ? zzlxVar : null, this.zzq);
                if (zzlxVar2 != null) {
                    zzjbVar.zzb = zzlxVar2;
                }
                return iZza;
            case 33:
            case 47:
                if (i5 == 2) {
                    zzjd zzjdVar3 = (zzjd) zzjlVarZza;
                    int iZza15 = zzhl.zza(bArr, iZza2, zzhnVar);
                    int i23 = zzhnVar.zza + iZza15;
                    while (iZza15 < i23) {
                        iZza15 = zzhl.zza(bArr, iZza15, zzhnVar);
                        zzjdVar3.zzc(zzif.zze(zzhnVar.zza));
                    }
                    if (iZza15 == i23) {
                        return iZza15;
                    }
                    throw zzjk.zza();
                }
                if (i5 == 0) {
                    zzjd zzjdVar4 = (zzjd) zzjlVarZza;
                    int iZza16 = zzhl.zza(bArr, iZza2, zzhnVar);
                    zzjdVar4.zzc(zzif.zze(zzhnVar.zza));
                    while (iZza16 < i2) {
                        int iZza17 = zzhl.zza(bArr, iZza16, zzhnVar);
                        if (i3 != zzhnVar.zza) {
                            return iZza16;
                        }
                        iZza16 = zzhl.zza(bArr, iZza17, zzhnVar);
                        zzjdVar4.zzc(zzif.zze(zzhnVar.zza));
                    }
                    return iZza16;
                }
                break;
            case 34:
            case 48:
                if (i5 == 2) {
                    int iZza18 = zzhl.zza(bArr, iZza2, zzhnVar);
                    int i24 = zzhnVar.zza + iZza18;
                    if (iZza18 >= i24) {
                        if (iZza18 == i24) {
                            return iZza18;
                        }
                        throw zzjk.zza();
                    }
                    zzhl.zzb(bArr, iZza18, zzhnVar);
                    zzif.zza(zzhnVar.zzb);
                    throw null;
                }
                if (i5 == 0) {
                    zzhl.zzb(bArr, iZza2, zzhnVar);
                    zzif.zza(zzhnVar.zzb);
                    throw null;
                }
                break;
            case 49:
                if (i5 == 3) {
                    zzlc zzlcVarZza = zza(i6);
                    int i25 = (i3 & (-8)) | 4;
                    iZza2 = zzhl.zza(zzlcVarZza, bArr, i, i2, i25, zzhnVar);
                    zzjlVarZza.add(zzhnVar.zzc);
                    while (iZza2 < i2) {
                        int iZza19 = zzhl.zza(bArr, iZza2, zzhnVar);
                        if (i3 == zzhnVar.zza) {
                            iZza2 = zzhl.zza(zzlcVarZza, bArr, iZza19, i2, i25, zzhnVar);
                            zzjlVarZza.add(zzhnVar.zzc);
                        }
                    }
                }
                break;
        }
        return iZza2;
    }

    private final int zza(Object obj, byte[] bArr, int i, int i2, int i3, long j, zzhn zzhnVar) throws zzjk {
        Unsafe unsafe = zzb;
        Object objZzb = zzb(i3);
        Object object = unsafe.getObject(obj, j);
        if (this.zzs.zzd(object)) {
            Object objZzf = this.zzs.zzf(objZzb);
            this.zzs.zza(objZzf, object);
            unsafe.putObject(obj, j, objZzf);
            object = objZzf;
        }
        this.zzs.zzb(objZzb);
        this.zzs.zza(object);
        int iZza = zzhl.zza(bArr, i, zzhnVar);
        int i4 = zzhnVar.zza;
        if (i4 < 0 || i4 > i2 - iZza) {
            throw zzjk.zza();
        }
        throw null;
    }

    private final int zza(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzhn zzhnVar) throws zzjk {
        int iZzb;
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(zzhl.zzc(bArr, i)));
                iZzb = i + 8;
                unsafe.putInt(obj, j2, i4);
                return iZzb;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(zzhl.zzd(bArr, i)));
                iZzb = i + 4;
                unsafe.putInt(obj, j2, i4);
                return iZzb;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzhl.zzb(bArr, i, zzhnVar);
                unsafe.putObject(obj, j, Long.valueOf(zzhnVar.zzb));
                unsafe.putInt(obj, j2, i4);
                return iZzb;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzhl.zza(bArr, i, zzhnVar);
                unsafe.putObject(obj, j, Integer.valueOf(zzhnVar.zza));
                unsafe.putInt(obj, j2, i4);
                return iZzb;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(zzhl.zzb(bArr, i)));
                iZzb = i + 8;
                unsafe.putInt(obj, j2, i4);
                return iZzb;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(zzhl.zza(bArr, i)));
                iZzb = i + 4;
                unsafe.putInt(obj, j2, i4);
                return iZzb;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzhl.zzb(bArr, i, zzhnVar);
                unsafe.putObject(obj, j, Boolean.valueOf(zzhnVar.zzb != 0));
                unsafe.putInt(obj, j2, i4);
                return iZzb;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iZza = zzhl.zza(bArr, i, zzhnVar);
                int i9 = zzhnVar.zza;
                if (i9 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & TLObject.FLAG_29) != 0 && !zzmd.zza(bArr, iZza, iZza + i9)) {
                        throw zzjk.zzh();
                    }
                    unsafe.putObject(obj, j, new String(bArr, iZza, i9, zzjf.zza));
                    iZza += i9;
                }
                unsafe.putInt(obj, j2, i4);
                return iZza;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int iZza2 = zzhl.zza(zza(i8), bArr, i, i2, zzhnVar);
                Object object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                if (object == null) {
                    unsafe.putObject(obj, j, zzhnVar.zzc);
                } else {
                    unsafe.putObject(obj, j, zzjf.zza(object, zzhnVar.zzc));
                }
                unsafe.putInt(obj, j2, i4);
                return iZza2;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                iZzb = zzhl.zze(bArr, i, zzhnVar);
                unsafe.putObject(obj, j, zzhnVar.zzc);
                unsafe.putInt(obj, j2, i4);
                return iZzb;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iZza3 = zzhl.zza(bArr, i, zzhnVar);
                int i10 = zzhnVar.zza;
                zzjg zzjgVarZzc = zzc(i8);
                if (zzjgVarZzc == null || zzjgVarZzc.zza(i10)) {
                    unsafe.putObject(obj, j, Integer.valueOf(i10));
                    iZzb = iZza3;
                    unsafe.putInt(obj, j2, i4);
                    return iZzb;
                }
                zze(obj).zza(i3, Long.valueOf(i10));
                return iZza3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzhl.zza(bArr, i, zzhnVar);
                unsafe.putObject(obj, j, Integer.valueOf(zzif.zze(zzhnVar.zza)));
                unsafe.putInt(obj, j2, i4);
                return iZzb;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzhl.zzb(bArr, i, zzhnVar);
                unsafe.putObject(obj, j, Long.valueOf(zzif.zza(zzhnVar.zzb)));
                unsafe.putInt(obj, j2, i4);
                return iZzb;
            case 68:
                if (i5 != 3) {
                    return i;
                }
                iZzb = zzhl.zza(zza(i8), bArr, i, i2, (i3 & (-8)) | 4, zzhnVar);
                Object object2 = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                if (object2 == null) {
                    unsafe.putObject(obj, j, zzhnVar.zzc);
                } else {
                    unsafe.putObject(obj, j, zzjf.zza(object2, zzhnVar.zzc));
                }
                unsafe.putInt(obj, j2, i4);
                return iZzb;
            default:
                return i;
        }
    }

    private final zzlc zza(int i) {
        int i2 = (i / 3) << 1;
        zzlc zzlcVar = (zzlc) this.zzd[i2];
        if (zzlcVar != null) {
            return zzlcVar;
        }
        zzlc zzlcVarZza = zzky.zza().zza((Class) this.zzd[i2 + 1]);
        this.zzd[i2] = zzlcVarZza;
        return zzlcVarZza;
    }

    private final Object zzb(int i) {
        return this.zzd[(i / 3) << 1];
    }

    private final zzjg zzc(int i) {
        return (zzjg) this.zzd[((i / 3) << 1) + 1];
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x008d. Please report as an issue. */
    /* JADX WARN: Type update failed for variable: r28v0 'this'  ??, new type: com.google.android.gms.internal.vision.zzko
    jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12861. Try increasing type updates limit count.
    	at jadx.core.dex.visitors.typeinference.TypeUpdateInfo.requestUpdate(TypeUpdateInfo.java:37)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:224)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.ifListener(TypeUpdate.java:640)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.suggestAllSameListener(TypeUpdate.java:513)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.arithListener(TypeUpdate.java:497)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.suggestAllSameListener(TypeUpdate.java:513)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.arithListener(TypeUpdate.java:497)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.ifListener(TypeUpdate.java:640)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyInvokeTypes(TypeUpdate.java:381)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.invokeListener(TypeUpdate.java:364)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:86)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:72)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
     */
    final int zza(Object obj, byte[] bArr, int i, int i2, int i3, zzhn zzhnVar) throws zzjk {
        Unsafe unsafe;
        int i4;
        zzko zzkoVar;
        int i5;
        Object obj2;
        int i6;
        int iZzg;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        zzhn zzhnVar2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int iZzb;
        int i18;
        int i19;
        int i20;
        int i21;
        zzko zzkoVar2 = this;
        Object obj3 = obj;
        byte[] bArr2 = bArr;
        int i22 = i2;
        int i23 = i3;
        zzhn zzhnVar3 = zzhnVar;
        Unsafe unsafe2 = zzb;
        int iZza = i;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = -1;
        int i28 = 1048575;
        while (true) {
            if (iZza < i22) {
                int i29 = iZza + 1;
                byte b = bArr2[iZza];
                if (b < 0) {
                    int iZza2 = zzhl.zza(b, bArr2, i29, zzhnVar3);
                    i6 = zzhnVar3.zza;
                    i29 = iZza2;
                } else {
                    i6 = b;
                }
                int i30 = i6 >>> 3;
                int i31 = i6 & 7;
                if (i30 > i27) {
                    iZzg = zzkoVar2.zza(i30, i24 / 3);
                } else {
                    iZzg = zzkoVar2.zzg(i30);
                }
                int i32 = iZzg;
                if (i32 == -1) {
                    i7 = i30;
                    i8 = i29;
                    i9 = i6;
                    i10 = i26;
                    unsafe = unsafe2;
                    i4 = i23;
                    i11 = 0;
                } else {
                    int[] iArr = zzkoVar2.zzc;
                    int i33 = iArr[i32 + 1];
                    int i34 = (i33 & 267386880) >>> 20;
                    int i35 = i6;
                    long j = i33 & 1048575;
                    if (i34 <= 17) {
                        int i36 = iArr[i32 + 2];
                        int i37 = 1 << (i36 >>> 20);
                        int i38 = i36 & 1048575;
                        if (i38 != i28) {
                            if (i28 != 1048575) {
                                unsafe2.putInt(obj3, i28, i26);
                            }
                            i26 = unsafe2.getInt(obj3, i38);
                            i13 = i38;
                        } else {
                            i13 = i28;
                        }
                        int i39 = i26;
                        switch (i34) {
                            case 0:
                                i14 = i30;
                                i15 = i13;
                                i16 = i35;
                                bArr2 = bArr;
                                i17 = i32;
                                if (i31 == 1) {
                                    zzma.zza(obj3, j, zzhl.zzc(bArr2, i29));
                                    iZza = i29 + 8;
                                    i26 = i39 | i37;
                                    i28 = i15;
                                    i25 = i16;
                                    i27 = i14;
                                    i24 = i17;
                                    i22 = i2;
                                    i23 = i3;
                                } else {
                                    i8 = i29;
                                    i10 = i39;
                                    i9 = i16;
                                    unsafe = unsafe2;
                                    i11 = i17;
                                    i28 = i15;
                                    i4 = i3;
                                    i7 = i14;
                                }
                                break;
                            case 1:
                                i14 = i30;
                                i15 = i13;
                                i16 = i35;
                                bArr2 = bArr;
                                i17 = i32;
                                if (i31 == 5) {
                                    zzma.zza(obj3, j, zzhl.zzd(bArr2, i29));
                                    iZza = i29 + 4;
                                    i26 = i39 | i37;
                                    i28 = i15;
                                    i25 = i16;
                                    i27 = i14;
                                    i24 = i17;
                                    i22 = i2;
                                    i23 = i3;
                                } else {
                                    i8 = i29;
                                    i10 = i39;
                                    i9 = i16;
                                    unsafe = unsafe2;
                                    i11 = i17;
                                    i28 = i15;
                                    i4 = i3;
                                    i7 = i14;
                                }
                                break;
                            case 2:
                            case 3:
                                i14 = i30;
                                i15 = i13;
                                i16 = i35;
                                bArr2 = bArr;
                                i17 = i32;
                                if (i31 == 0) {
                                    iZzb = zzhl.zzb(bArr2, i29, zzhnVar3);
                                    unsafe2.putLong(obj, j, zzhnVar3.zzb);
                                    i26 = i39 | i37;
                                    i28 = i15;
                                    i25 = i16;
                                    iZza = iZzb;
                                    i27 = i14;
                                    i24 = i17;
                                    i22 = i2;
                                    i23 = i3;
                                } else {
                                    i8 = i29;
                                    i10 = i39;
                                    i9 = i16;
                                    unsafe = unsafe2;
                                    i11 = i17;
                                    i28 = i15;
                                    i4 = i3;
                                    i7 = i14;
                                }
                                break;
                            case 4:
                            case 11:
                                i14 = i30;
                                i15 = i13;
                                i16 = i35;
                                bArr2 = bArr;
                                i17 = i32;
                                if (i31 == 0) {
                                    iZza = zzhl.zza(bArr2, i29, zzhnVar3);
                                    unsafe2.putInt(obj3, j, zzhnVar3.zza);
                                    i26 = i39 | i37;
                                    i28 = i15;
                                    i25 = i16;
                                    i27 = i14;
                                    i24 = i17;
                                    i22 = i2;
                                    i23 = i3;
                                } else {
                                    i8 = i29;
                                    i10 = i39;
                                    i9 = i16;
                                    unsafe = unsafe2;
                                    i11 = i17;
                                    i28 = i15;
                                    i4 = i3;
                                    i7 = i14;
                                }
                                break;
                            case 5:
                            case 14:
                                i14 = i30;
                                i15 = i13;
                                i16 = i35;
                                bArr2 = bArr;
                                i17 = i32;
                                if (i31 == 1) {
                                    unsafe2.putLong(obj, j, zzhl.zzb(bArr2, i29));
                                    iZza = i29 + 8;
                                    i26 = i39 | i37;
                                    i28 = i15;
                                    i25 = i16;
                                    i27 = i14;
                                    i24 = i17;
                                    i22 = i2;
                                    i23 = i3;
                                } else {
                                    i8 = i29;
                                    i10 = i39;
                                    i9 = i16;
                                    unsafe = unsafe2;
                                    i11 = i17;
                                    i28 = i15;
                                    i4 = i3;
                                    i7 = i14;
                                }
                                break;
                            case 6:
                            case 13:
                                i14 = i30;
                                i15 = i13;
                                i16 = i35;
                                bArr2 = bArr;
                                i17 = i32;
                                i18 = i2;
                                if (i31 == 5) {
                                    unsafe2.putInt(obj3, j, zzhl.zza(bArr2, i29));
                                    iZza = i29 + 4;
                                    i26 = i39 | i37;
                                    i28 = i15;
                                    i25 = i16;
                                    i27 = i14;
                                    i23 = i3;
                                    int i40 = i17;
                                    i22 = i18;
                                    i24 = i40;
                                } else {
                                    i8 = i29;
                                    i10 = i39;
                                    i9 = i16;
                                    unsafe = unsafe2;
                                    i11 = i17;
                                    i28 = i15;
                                    i4 = i3;
                                    i7 = i14;
                                }
                                break;
                            case 7:
                                i14 = i30;
                                i15 = i13;
                                i16 = i35;
                                bArr2 = bArr;
                                i17 = i32;
                                i18 = i2;
                                if (i31 == 0) {
                                    int iZzb2 = zzhl.zzb(bArr2, i29, zzhnVar3);
                                    zzma.zza(obj3, j, zzhnVar3.zzb != 0);
                                    i26 = i39 | i37;
                                    i28 = i15;
                                    iZza = iZzb2;
                                    i25 = i16;
                                    i27 = i14;
                                    i23 = i3;
                                    int i402 = i17;
                                    i22 = i18;
                                    i24 = i402;
                                } else {
                                    i8 = i29;
                                    i10 = i39;
                                    i9 = i16;
                                    unsafe = unsafe2;
                                    i11 = i17;
                                    i28 = i15;
                                    i4 = i3;
                                    i7 = i14;
                                }
                                break;
                            case 8:
                                i14 = i30;
                                i15 = i13;
                                i16 = i35;
                                bArr2 = bArr;
                                i17 = i32;
                                i18 = i2;
                                if (i31 == 2) {
                                    if ((i33 & TLObject.FLAG_29) == 0) {
                                        iZza = zzhl.zzc(bArr2, i29, zzhnVar3);
                                    } else {
                                        iZza = zzhl.zzd(bArr2, i29, zzhnVar3);
                                    }
                                    unsafe2.putObject(obj3, j, zzhnVar3.zzc);
                                    i26 = i39 | i37;
                                    i28 = i15;
                                    i25 = i16;
                                    i27 = i14;
                                    i23 = i3;
                                    int i4022 = i17;
                                    i22 = i18;
                                    i24 = i4022;
                                } else {
                                    i8 = i29;
                                    i10 = i39;
                                    i9 = i16;
                                    unsafe = unsafe2;
                                    i11 = i17;
                                    i28 = i15;
                                    i4 = i3;
                                    i7 = i14;
                                }
                                break;
                            case 9:
                                i14 = i30;
                                i15 = i13;
                                i16 = i35;
                                bArr2 = bArr;
                                i17 = i32;
                                if (i31 == 2) {
                                    i18 = i2;
                                    iZza = zzhl.zza(zzkoVar2.zza(i17), bArr2, i29, i18, zzhnVar3);
                                    if ((i39 & i37) == 0) {
                                        unsafe2.putObject(obj3, j, zzhnVar3.zzc);
                                    } else {
                                        unsafe2.putObject(obj3, j, zzjf.zza(unsafe2.getObject(obj3, j), zzhnVar3.zzc));
                                    }
                                    i26 = i39 | i37;
                                    i28 = i15;
                                    i25 = i16;
                                    i27 = i14;
                                    i23 = i3;
                                    int i40222 = i17;
                                    i22 = i18;
                                    i24 = i40222;
                                } else {
                                    i8 = i29;
                                    i10 = i39;
                                    i9 = i16;
                                    unsafe = unsafe2;
                                    i11 = i17;
                                    i28 = i15;
                                    i4 = i3;
                                    i7 = i14;
                                }
                                break;
                            case 10:
                                i14 = i30;
                                i15 = i13;
                                i16 = i35;
                                bArr2 = bArr;
                                i17 = i32;
                                if (i31 == 2) {
                                    iZza = zzhl.zze(bArr2, i29, zzhnVar3);
                                    unsafe2.putObject(obj3, j, zzhnVar3.zzc);
                                    i26 = i39 | i37;
                                    i28 = i15;
                                    i25 = i16;
                                    i27 = i14;
                                    i24 = i17;
                                    i22 = i2;
                                    i23 = i3;
                                } else {
                                    i8 = i29;
                                    i10 = i39;
                                    i9 = i16;
                                    unsafe = unsafe2;
                                    i11 = i17;
                                    i28 = i15;
                                    i4 = i3;
                                    i7 = i14;
                                }
                                break;
                            case 12:
                                i14 = i30;
                                i15 = i13;
                                i16 = i35;
                                bArr2 = bArr;
                                i17 = i32;
                                if (i31 == 0) {
                                    iZza = zzhl.zza(bArr2, i29, zzhnVar3);
                                    int i41 = zzhnVar3.zza;
                                    zzjg zzjgVarZzc = zzkoVar2.zzc(i17);
                                    if (zzjgVarZzc == null || zzjgVarZzc.zza(i41)) {
                                        unsafe2.putInt(obj3, j, i41);
                                        i26 = i39 | i37;
                                        i28 = i15;
                                        i25 = i16;
                                        i27 = i14;
                                        i24 = i17;
                                        i22 = i2;
                                        i23 = i3;
                                    } else {
                                        zze(obj).zza(i16, Long.valueOf(i41));
                                        i26 = i39;
                                        i25 = i16;
                                        i27 = i14;
                                        i24 = i17;
                                        i28 = i15;
                                        i22 = i2;
                                        i23 = i3;
                                    }
                                } else {
                                    i8 = i29;
                                    i10 = i39;
                                    i9 = i16;
                                    unsafe = unsafe2;
                                    i11 = i17;
                                    i28 = i15;
                                    i4 = i3;
                                    i7 = i14;
                                }
                                break;
                            case 15:
                                i14 = i30;
                                i15 = i13;
                                i16 = i35;
                                bArr2 = bArr;
                                i17 = i32;
                                if (i31 == 0) {
                                    iZza = zzhl.zza(bArr2, i29, zzhnVar3);
                                    unsafe2.putInt(obj3, j, zzif.zze(zzhnVar3.zza));
                                    i26 = i39 | i37;
                                    i28 = i15;
                                    i25 = i16;
                                    i27 = i14;
                                    i24 = i17;
                                    i22 = i2;
                                    i23 = i3;
                                } else {
                                    i8 = i29;
                                    i10 = i39;
                                    i9 = i16;
                                    unsafe = unsafe2;
                                    i11 = i17;
                                    i28 = i15;
                                    i4 = i3;
                                    i7 = i14;
                                }
                                break;
                            case 16:
                                i14 = i30;
                                i15 = i13;
                                i16 = i35;
                                if (i31 == 0) {
                                    bArr2 = bArr;
                                    iZzb = zzhl.zzb(bArr2, i29, zzhnVar3);
                                    i17 = i32;
                                    unsafe2.putLong(obj, j, zzif.zza(zzhnVar3.zzb));
                                    i26 = i39 | i37;
                                    i28 = i15;
                                    i25 = i16;
                                    iZza = iZzb;
                                    i27 = i14;
                                    i24 = i17;
                                    i22 = i2;
                                    i23 = i3;
                                } else {
                                    i17 = i32;
                                    i8 = i29;
                                    i10 = i39;
                                    i9 = i16;
                                    unsafe = unsafe2;
                                    i11 = i17;
                                    i28 = i15;
                                    i4 = i3;
                                    i7 = i14;
                                }
                                break;
                            case 17:
                                if (i31 == 3) {
                                    int i42 = i13;
                                    iZza = zzhl.zza(zzkoVar2.zza(i32), bArr, i29, i2, (i30 << 3) | 4, zzhnVar);
                                    if ((i39 & i37) == 0) {
                                        unsafe2.putObject(obj3, j, zzhnVar3.zzc);
                                    } else {
                                        unsafe2.putObject(obj3, j, zzjf.zza(unsafe2.getObject(obj3, j), zzhnVar3.zzc));
                                    }
                                    i26 = i39 | i37;
                                    bArr2 = bArr;
                                    i28 = i42;
                                    i22 = i2;
                                    i25 = i35;
                                    i24 = i32;
                                    i27 = i30;
                                    i23 = i3;
                                } else {
                                    i14 = i30;
                                    i15 = i13;
                                    i16 = i35;
                                    i17 = i32;
                                    i8 = i29;
                                    i10 = i39;
                                    i9 = i16;
                                    unsafe = unsafe2;
                                    i11 = i17;
                                    i28 = i15;
                                    i4 = i3;
                                    i7 = i14;
                                }
                                break;
                            default:
                                i14 = i30;
                                i17 = i32;
                                i15 = i13;
                                i16 = i35;
                                i8 = i29;
                                i10 = i39;
                                i9 = i16;
                                unsafe = unsafe2;
                                i11 = i17;
                                i28 = i15;
                                i4 = i3;
                                i7 = i14;
                                break;
                        }
                    } else {
                        bArr2 = bArr;
                        if (i34 != 27) {
                            i10 = i26;
                            i19 = i28;
                            if (i34 <= 49) {
                                int i43 = i29;
                                i7 = i30;
                                i21 = i35;
                                unsafe = unsafe2;
                                i11 = i32;
                                iZza = zza(obj, bArr, i29, i2, i35, i7, i31, i32, i33, i34, j, zzhnVar);
                                if (iZza == i43) {
                                    i4 = i3;
                                    i8 = iZza;
                                    i28 = i19;
                                    i9 = i21;
                                } else {
                                    zzkoVar2 = this;
                                    obj3 = obj;
                                    bArr2 = bArr;
                                    i27 = i7;
                                    i22 = i2;
                                    i23 = i3;
                                    zzhnVar3 = zzhnVar;
                                    i24 = i11;
                                    i26 = i10;
                                    i28 = i19;
                                    i25 = i21;
                                    unsafe2 = unsafe;
                                }
                            } else {
                                i20 = i29;
                                i7 = i30;
                                i21 = i35;
                                unsafe = unsafe2;
                                i11 = i32;
                                if (i34 != 50) {
                                    iZza = zza(obj, bArr, i20, i2, i21, i7, i31, i33, i34, j, i11, zzhnVar);
                                    if (iZza != i20) {
                                        zzkoVar2 = this;
                                        obj3 = obj;
                                        bArr2 = bArr;
                                        i22 = i2;
                                        zzhnVar3 = zzhnVar;
                                        i25 = i21;
                                        i27 = i7;
                                        i24 = i11;
                                        i26 = i10;
                                        i28 = i19;
                                        unsafe2 = unsafe;
                                        i23 = i3;
                                    }
                                } else if (i31 == 2) {
                                    iZza = zza(obj, bArr, i20, i2, i11, j, zzhnVar);
                                    if (iZza != i20) {
                                        zzkoVar2 = this;
                                        obj3 = obj;
                                        bArr2 = bArr;
                                        i27 = i7;
                                        i22 = i2;
                                        i23 = i3;
                                        zzhnVar3 = zzhnVar;
                                        i24 = i11;
                                        i26 = i10;
                                        i28 = i19;
                                        i25 = i21;
                                        unsafe2 = unsafe;
                                    }
                                }
                                i4 = i3;
                                i8 = iZza;
                                i28 = i19;
                                i9 = i21;
                            }
                        } else if (i31 == 2) {
                            zzjl zzjlVarZza = (zzjl) unsafe2.getObject(obj3, j);
                            if (!zzjlVarZza.zza()) {
                                int size = zzjlVarZza.size();
                                zzjlVarZza = zzjlVarZza.zza(size == 0 ? 10 : size << 1);
                                unsafe2.putObject(obj3, j, zzjlVarZza);
                            }
                            iZza = zzhl.zza(zzkoVar2.zza(i32), i35, bArr, i29, i2, zzjlVarZza, zzhnVar);
                            i25 = i35;
                            i27 = i30;
                            i24 = i32;
                            i26 = i26;
                            i28 = i28;
                            i22 = i2;
                            i23 = i3;
                        } else {
                            i10 = i26;
                            i19 = i28;
                            i20 = i29;
                            i7 = i30;
                            i21 = i35;
                            unsafe = unsafe2;
                            i11 = i32;
                        }
                        i4 = i3;
                        i8 = i20;
                        i28 = i19;
                        i9 = i21;
                    }
                }
                if (i9 != i4 || i4 == 0) {
                    if (this.zzh) {
                        zzhnVar2 = zzhnVar;
                        if (zzhnVar2.zzd != zzio.zzb()) {
                            i12 = i7;
                            zzhnVar2.zzd.zza(this.zzg, i12);
                            iZza = zzhl.zza(i9, bArr, i8, i2, zze(obj), zzhnVar);
                            obj3 = obj;
                            bArr2 = bArr;
                            i22 = i2;
                            i25 = i9;
                            zzkoVar2 = this;
                            zzhnVar3 = zzhnVar2;
                            i27 = i12;
                            i24 = i11;
                            i26 = i10;
                            unsafe2 = unsafe;
                            i23 = i4;
                        } else {
                            i12 = i7;
                        }
                    } else {
                        i12 = i7;
                        zzhnVar2 = zzhnVar;
                    }
                    iZza = zzhl.zza(i9, bArr, i8, i2, zze(obj), zzhnVar);
                    obj3 = obj;
                    bArr2 = bArr;
                    i22 = i2;
                    i25 = i9;
                    zzkoVar2 = this;
                    zzhnVar3 = zzhnVar2;
                    i27 = i12;
                    i24 = i11;
                    i26 = i10;
                    unsafe2 = unsafe;
                    i23 = i4;
                } else {
                    i5 = 1048575;
                    zzkoVar = this;
                    iZza = i8;
                    i25 = i9;
                    i26 = i10;
                }
            } else {
                unsafe = unsafe2;
                i4 = i23;
                zzkoVar = zzkoVar2;
                i5 = 1048575;
            }
        }
        if (i28 != i5) {
            obj2 = obj;
            unsafe.putInt(obj2, i28, i26);
        } else {
            obj2 = obj;
        }
        zzlx zzlxVar = null;
        for (int i44 = zzkoVar.zzm; i44 < zzkoVar.zzn; i44++) {
            zzlxVar = (zzlx) zzkoVar.zza(obj2, zzkoVar.zzl[i44], zzlxVar, zzkoVar.zzq);
        }
        if (zzlxVar != null) {
            zzkoVar.zzq.zzb(obj2, zzlxVar);
        }
        if (i4 == 0) {
            if (iZza != i2) {
                throw zzjk.zzg();
            }
        } else if (iZza > i2 || i25 != i4) {
            throw zzjk.zzg();
        }
        return iZza;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x02ce, code lost:
    
        if (r0 == r5) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02d0, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x02d7, code lost:
    
        r15 = r30;
        r14 = r31;
        r12 = r32;
        r13 = r34;
        r11 = r35;
        r2 = r18;
        r10 = r19;
        r1 = r25;
        r6 = r27;
        r7 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0321, code lost:
    
        if (r0 == r15) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0340, code lost:
    
        if (r0 == r15) goto L102;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x0094. Please report as an issue. */
    @Override // com.google.android.gms.internal.vision.zzlc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(java.lang.Object r31, byte[] r32, int r33, int r34, com.google.android.gms.internal.vision.zzhn r35) throws com.google.android.gms.internal.vision.zzjk {
        /*
            Method dump skipped, instruction units count: 952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzko.zza(java.lang.Object, byte[], int, int, com.google.android.gms.internal.vision.zzhn):void");
    }

    @Override // com.google.android.gms.internal.vision.zzlc
    public final void zzc(Object obj) {
        int i;
        int i2 = this.zzm;
        while (true) {
            i = this.zzn;
            if (i2 >= i) {
                break;
            }
            long jZzd = zzd(this.zzl[i2]) & 1048575;
            Object objZzf = zzma.zzf(obj, jZzd);
            if (objZzf != null) {
                zzma.zza(obj, jZzd, this.zzs.zze(objZzf));
            }
            i2++;
        }
        int length = this.zzl.length;
        while (i < length) {
            this.zzp.zzb(obj, this.zzl[i]);
            i++;
        }
        this.zzq.zzd(obj);
        if (this.zzh) {
            this.zzr.zzc(obj);
        }
    }

    private final Object zza(Object obj, int i, Object obj2, zzlu zzluVar) {
        zzjg zzjgVarZzc;
        int i2 = this.zzc[i];
        Object objZzf = zzma.zzf(obj, zzd(i) & 1048575);
        return (objZzf == null || (zzjgVarZzc = zzc(i)) == null) ? obj2 : zza(i, i2, this.zzs.zza(objZzf), zzjgVarZzc, obj2, zzluVar);
    }

    private final Object zza(int i, int i2, Map map, zzjg zzjgVar, Object obj, zzlu zzluVar) {
        this.zzs.zzb(zzb(i));
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!zzjgVar.zza(((Integer) entry.getValue()).intValue())) {
                if (obj == null) {
                    obj = zzluVar.zza();
                }
                zzib zzibVarZzc = zzht.zzc(zzkc.zza(null, entry.getKey(), entry.getValue()));
                try {
                    zzkc.zza(zzibVarZzc.zzb(), null, entry.getKey(), entry.getValue());
                    zzluVar.zza(obj, i2, zzibVarZzc.zza());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a2  */
    @Override // com.google.android.gms.internal.vision.zzlc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzd(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzko.zzd(java.lang.Object):boolean");
    }

    private static boolean zza(Object obj, int i, zzlc zzlcVar) {
        return zzlcVar.zzd(zzma.zzf(obj, i & 1048575));
    }

    private static void zza(int i, Object obj, zzmr zzmrVar) {
        if (obj instanceof String) {
            zzmrVar.zza(i, (String) obj);
        } else {
            zzmrVar.zza(i, (zzht) obj);
        }
    }

    private final int zzd(int i) {
        return this.zzc[i + 1];
    }

    private final int zze(int i) {
        return this.zzc[i + 2];
    }

    private static double zzb(Object obj, long j) {
        return ((Double) zzma.zzf(obj, j)).doubleValue();
    }

    private static float zzc(Object obj, long j) {
        return ((Float) zzma.zzf(obj, j)).floatValue();
    }

    private static int zzd(Object obj, long j) {
        return ((Integer) zzma.zzf(obj, j)).intValue();
    }

    private static long zze(Object obj, long j) {
        return ((Long) zzma.zzf(obj, j)).longValue();
    }

    private static boolean zzf(Object obj, long j) {
        return ((Boolean) zzma.zzf(obj, j)).booleanValue();
    }

    private final boolean zzc(Object obj, Object obj2, int i) {
        return zza(obj, i) == zza(obj2, i);
    }

    private final boolean zza(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zza(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private final boolean zza(Object obj, int i) {
        int iZze = zze(i);
        long j = iZze & 1048575;
        if (j != 1048575) {
            return (zzma.zza(obj, j) & (1 << (iZze >>> 20))) != 0;
        }
        int iZzd = zzd(i);
        long j2 = iZzd & 1048575;
        switch ((iZzd & 267386880) >>> 20) {
            case 0:
                return zzma.zze(obj, j2) != 0.0d;
            case 1:
                return zzma.zzd(obj, j2) != 0.0f;
            case 2:
                return zzma.zzb(obj, j2) != 0;
            case 3:
                return zzma.zzb(obj, j2) != 0;
            case 4:
                return zzma.zza(obj, j2) != 0;
            case 5:
                return zzma.zzb(obj, j2) != 0;
            case 6:
                return zzma.zza(obj, j2) != 0;
            case 7:
                return zzma.zzc(obj, j2);
            case 8:
                Object objZzf = zzma.zzf(obj, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzht) {
                    return !zzht.zza.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzma.zzf(obj, j2) != null;
            case 10:
                return !zzht.zza.equals(zzma.zzf(obj, j2));
            case 11:
                return zzma.zza(obj, j2) != 0;
            case 12:
                return zzma.zza(obj, j2) != 0;
            case 13:
                return zzma.zza(obj, j2) != 0;
            case 14:
                return zzma.zzb(obj, j2) != 0;
            case 15:
                return zzma.zza(obj, j2) != 0;
            case 16:
                return zzma.zzb(obj, j2) != 0;
            case 17:
                return zzma.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final void zzb(Object obj, int i) {
        int iZze = zze(i);
        long j = 1048575 & iZze;
        if (j == 1048575) {
            return;
        }
        zzma.zza(obj, j, (1 << (iZze >>> 20)) | zzma.zza(obj, j));
    }

    private final boolean zza(Object obj, int i, int i2) {
        return zzma.zza(obj, (long) (zze(i2) & 1048575)) == i;
    }

    private final void zzb(Object obj, int i, int i2) {
        zzma.zza(obj, zze(i2) & 1048575, i);
    }

    private final int zzg(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzb(i, 0);
    }

    private final int zza(int i, int i2) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzb(i, i2);
    }

    private final int zzb(int i, int i2) {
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
}

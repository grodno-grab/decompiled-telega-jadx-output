package com.google.android.gms.internal.play_billing;

import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import kotlin.KotlinVersion;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.android.billingclient:billing@@7.1.1 */
/* JADX INFO: loaded from: classes.dex */
final class zzip implements zzix {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzjq.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzim zzg;
    private final boolean zzh = false;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzjj zzl;
    private final zzgx zzm;

    private zzip(int[] iArr, Object[] objArr, int i, int i2, zzim zzimVar, boolean z, int[] iArr2, int i3, int i4, zzir zzirVar, zzhz zzhzVar, zzjj zzjjVar, zzgx zzgxVar, zzih zzihVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = iArr2;
        this.zzj = i3;
        this.zzk = i4;
        this.zzl = zzjjVar;
        this.zzm = zzgxVar;
        this.zzg = zzimVar;
    }

    private static void zzA(Object obj) {
        if (!zzL(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzB(Object obj, Object obj2, int i) {
        if (zzI(obj2, i)) {
            int iZzs = zzs(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzs;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzix zzixVarZzv = zzv(i);
            if (!zzI(obj, i)) {
                if (zzL(object)) {
                    Object objZze = zzixVarZzv.zze();
                    zzixVarZzv.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzD(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzL(object2)) {
                Object objZze2 = zzixVarZzv.zze();
                zzixVarZzv.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzixVarZzv.zzg(object2, object);
        }
    }

    private final void zzC(Object obj, Object obj2, int i) {
        int i2 = this.zzc[i];
        if (zzM(obj2, i2, i)) {
            int iZzs = zzs(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzs;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzix zzixVarZzv = zzv(i);
            if (!zzM(obj, i2, i)) {
                if (zzL(object)) {
                    Object objZze = zzixVarZzv.zze();
                    zzixVarZzv.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzE(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzL(object2)) {
                Object objZze2 = zzixVarZzv.zze();
                zzixVarZzv.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzixVarZzv.zzg(object2, object);
        }
    }

    private final void zzD(Object obj, int i) {
        int iZzp = zzp(i);
        long j = 1048575 & iZzp;
        if (j == 1048575) {
            return;
        }
        zzjq.zzq(obj, j, (1 << (iZzp >>> 20)) | zzjq.zzc(obj, j));
    }

    private final void zzE(Object obj, int i, int i2) {
        zzjq.zzq(obj, zzp(i2) & 1048575, i);
    }

    private final void zzF(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzs(i) & 1048575, obj2);
        zzD(obj, i);
    }

    private final void zzG(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzs(i2) & 1048575, obj2);
        zzE(obj, i, i2);
    }

    private final boolean zzH(Object obj, Object obj2, int i) {
        return zzI(obj, i) == zzI(obj2, i);
    }

    private final boolean zzI(Object obj, int i) {
        int iZzp = zzp(i);
        long j = iZzp & 1048575;
        if (j != 1048575) {
            return (zzjq.zzc(obj, j) & (1 << (iZzp >>> 20))) != 0;
        }
        int iZzs = zzs(i);
        long j2 = iZzs & 1048575;
        switch (zzr(iZzs)) {
            case 0:
                return Double.doubleToRawLongBits(zzjq.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzjq.zzb(obj, j2)) != 0;
            case 2:
                return zzjq.zzd(obj, j2) != 0;
            case 3:
                return zzjq.zzd(obj, j2) != 0;
            case 4:
                return zzjq.zzc(obj, j2) != 0;
            case 5:
                return zzjq.zzd(obj, j2) != 0;
            case 6:
                return zzjq.zzc(obj, j2) != 0;
            case 7:
                return zzjq.zzw(obj, j2);
            case 8:
                Object objZzf = zzjq.zzf(obj, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzgk) {
                    return !zzgk.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzjq.zzf(obj, j2) != null;
            case 10:
                return !zzgk.zzb.equals(zzjq.zzf(obj, j2));
            case 11:
                return zzjq.zzc(obj, j2) != 0;
            case 12:
                return zzjq.zzc(obj, j2) != 0;
            case 13:
                return zzjq.zzc(obj, j2) != 0;
            case 14:
                return zzjq.zzd(obj, j2) != 0;
            case 15:
                return zzjq.zzc(obj, j2) != 0;
            case 16:
                return zzjq.zzd(obj, j2) != 0;
            case 17:
                return zzjq.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzJ(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? zzI(obj, i) : (i3 & i4) != 0;
    }

    private static boolean zzK(Object obj, int i, zzix zzixVar) {
        return zzixVar.zzk(zzjq.zzf(obj, i & 1048575));
    }

    private static boolean zzL(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzhk) {
            return ((zzhk) obj).zzA();
        }
        return true;
    }

    private final boolean zzM(Object obj, int i, int i2) {
        return zzjq.zzc(obj, (long) (zzp(i2) & 1048575)) == i;
    }

    private static boolean zzN(Object obj, long j) {
        return ((Boolean) zzjq.zzf(obj, j)).booleanValue();
    }

    private static final void zzO(int i, Object obj, zzjw zzjwVar) {
        if (obj instanceof String) {
            zzjwVar.zzG(i, (String) obj);
        } else {
            zzjwVar.zzd(i, (zzgk) obj);
        }
    }

    static zzjk zzd(Object obj) {
        zzhk zzhkVar = (zzhk) obj;
        zzjk zzjkVar = zzhkVar.zzc;
        if (zzjkVar != zzjk.zzc()) {
            return zzjkVar;
        }
        zzjk zzjkVarZzf = zzjk.zzf();
        zzhkVar.zzc = zzjkVarZzf;
        return zzjkVarZzf;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0396  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static com.google.android.gms.internal.play_billing.zzip zzl(java.lang.Class r34, com.google.android.gms.internal.play_billing.zzij r35, com.google.android.gms.internal.play_billing.zzir r36, com.google.android.gms.internal.play_billing.zzhz r37, com.google.android.gms.internal.play_billing.zzjj r38, com.google.android.gms.internal.play_billing.zzgx r39, com.google.android.gms.internal.play_billing.zzih r40) {
        /*
            Method dump skipped, instruction units count: 1042
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzip.zzl(java.lang.Class, com.google.android.gms.internal.play_billing.zzij, com.google.android.gms.internal.play_billing.zzir, com.google.android.gms.internal.play_billing.zzhz, com.google.android.gms.internal.play_billing.zzjj, com.google.android.gms.internal.play_billing.zzgx, com.google.android.gms.internal.play_billing.zzih):com.google.android.gms.internal.play_billing.zzip");
    }

    private static double zzm(Object obj, long j) {
        return ((Double) zzjq.zzf(obj, j)).doubleValue();
    }

    private static float zzn(Object obj, long j) {
        return ((Float) zzjq.zzf(obj, j)).floatValue();
    }

    private static int zzo(Object obj, long j) {
        return ((Integer) zzjq.zzf(obj, j)).intValue();
    }

    private final int zzp(int i) {
        return this.zzc[i + 2];
    }

    private final int zzq(int i, int i2) {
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

    private static int zzr(int i) {
        return (i >>> 20) & KotlinVersion.MAX_COMPONENT_VALUE;
    }

    private final int zzs(int i) {
        return this.zzc[i + 1];
    }

    private static long zzt(Object obj, long j) {
        return ((Long) zzjq.zzf(obj, j)).longValue();
    }

    private final zzhm zzu(int i) {
        int i2 = i / 3;
        return (zzhm) this.zzd[i2 + i2 + 1];
    }

    private final zzix zzv(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzix zzixVar = (zzix) objArr[i3];
        if (zzixVar != null) {
            return zzixVar;
        }
        zzix zzixVarZzb = zziu.zza().zzb((Class) objArr[i3 + 1]);
        this.zzd[i3] = zzixVarZzb;
        return zzixVarZzb;
    }

    private final Object zzw(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final Object zzx(Object obj, int i) {
        zzix zzixVarZzv = zzv(i);
        int iZzs = zzs(i) & 1048575;
        if (!zzI(obj, i)) {
            return zzixVarZzv.zze();
        }
        Object object = zzb.getObject(obj, iZzs);
        if (zzL(object)) {
            return object;
        }
        Object objZze = zzixVarZzv.zze();
        if (object != null) {
            zzixVarZzv.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzy(Object obj, int i, int i2) {
        zzix zzixVarZzv = zzv(i2);
        if (!zzM(obj, i, i2)) {
            return zzixVarZzv.zze();
        }
        Object object = zzb.getObject(obj, zzs(i2) & 1048575);
        if (zzL(object)) {
            return object;
        }
        Object objZze = zzixVarZzv.zze();
        if (object != null) {
            zzixVarZzv.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzz(Class cls, String str) {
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0219  */
    @Override // com.google.android.gms.internal.play_billing.zzix
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zza(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 2196
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzip.zza(java.lang.Object):int");
    }

    @Override // com.google.android.gms.internal.play_billing.zzix
    public final int zzb(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < this.zzc.length; i4 += 3) {
            int iZzs = zzs(i4);
            int[] iArr = this.zzc;
            int i5 = 1048575 & iZzs;
            int iZzr = zzr(iZzs);
            int i6 = iArr[i4];
            long j = i5;
            int iHashCode = 37;
            switch (iZzr) {
                case 0:
                    i = i3 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzjq.zza(obj, j));
                    byte[] bArr = zzhp.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 1:
                    i = i3 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzjq.zzb(obj, j));
                    i3 = i + iFloatToIntBits;
                    break;
                case 2:
                    i = i3 * 53;
                    jDoubleToLongBits = zzjq.zzd(obj, j);
                    byte[] bArr2 = zzhp.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 3:
                    i = i3 * 53;
                    jDoubleToLongBits = zzjq.zzd(obj, j);
                    byte[] bArr3 = zzhp.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 4:
                    i = i3 * 53;
                    iFloatToIntBits = zzjq.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 5:
                    i = i3 * 53;
                    jDoubleToLongBits = zzjq.zzd(obj, j);
                    byte[] bArr4 = zzhp.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 6:
                    i = i3 * 53;
                    iFloatToIntBits = zzjq.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 7:
                    i = i3 * 53;
                    iFloatToIntBits = zzhp.zza(zzjq.zzw(obj, j));
                    i3 = i + iFloatToIntBits;
                    break;
                case 8:
                    i = i3 * 53;
                    iFloatToIntBits = ((String) zzjq.zzf(obj, j)).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 9:
                    i2 = i3 * 53;
                    Object objZzf = zzjq.zzf(obj, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i3 = i2 + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iFloatToIntBits = zzjq.zzf(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 11:
                    i = i3 * 53;
                    iFloatToIntBits = zzjq.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 12:
                    i = i3 * 53;
                    iFloatToIntBits = zzjq.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 13:
                    i = i3 * 53;
                    iFloatToIntBits = zzjq.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 14:
                    i = i3 * 53;
                    jDoubleToLongBits = zzjq.zzd(obj, j);
                    byte[] bArr5 = zzhp.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 15:
                    i = i3 * 53;
                    iFloatToIntBits = zzjq.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 16:
                    i = i3 * 53;
                    jDoubleToLongBits = zzjq.zzd(obj, j);
                    byte[] bArr6 = zzhp.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 17:
                    i2 = i3 * 53;
                    Object objZzf2 = zzjq.zzf(obj, j);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i3 = i2 + iHashCode;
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
                    i = i3 * 53;
                    iFloatToIntBits = zzjq.zzf(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 50:
                    i = i3 * 53;
                    iFloatToIntBits = zzjq.zzf(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 51:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzm(obj, j));
                        byte[] bArr7 = zzhp.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 52:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzn(obj, j));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr8 = zzhp.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 54:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr9 = zzhp.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 55:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzo(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr10 = zzhp.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 57:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzo(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzhp.zza(zzN(obj, j));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = ((String) zzjq.zzf(obj, j)).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzjq.zzf(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzjq.zzf(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzo(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzo(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzo(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 65:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr11 = zzhp.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 66:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzo(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr12 = zzhp.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 68:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzjq.zzf(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
            }
        }
        int iHashCode2 = (i3 * 53) + ((zzhk) obj).zzc.hashCode();
        if (!this.zzh) {
            return iHashCode2;
        }
        WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x0d7a  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x0d9d  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0d45 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:614:0x0a5e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:617:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:653:0x0d5d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:660:0x0a7c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x024e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final int zzc(java.lang.Object r46, byte[] r47, int r48, int r49, int r50, com.google.android.gms.internal.play_billing.zzfz r51) {
        /*
            Method dump skipped, instruction units count: 3768
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzip.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.play_billing.zzfz):int");
    }

    @Override // com.google.android.gms.internal.play_billing.zzix
    public final Object zze() {
        return ((zzhk) this.zzg).zzp();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    @Override // com.google.android.gms.internal.play_billing.zzix
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzf(java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzip.zzf(java.lang.Object):void");
    }

    @Override // com.google.android.gms.internal.play_billing.zzix
    public final void zzg(Object obj, Object obj2) {
        zzA(obj);
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzs = zzs(i);
            int i2 = 1048575 & iZzs;
            int[] iArr = this.zzc;
            int iZzr = zzr(iZzs);
            int i3 = iArr[i];
            long j = i2;
            switch (iZzr) {
                case 0:
                    if (zzI(obj2, i)) {
                        zzjq.zzo(obj, j, zzjq.zza(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 1:
                    if (zzI(obj2, i)) {
                        zzjq.zzp(obj, j, zzjq.zzb(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 2:
                    if (zzI(obj2, i)) {
                        zzjq.zzr(obj, j, zzjq.zzd(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 3:
                    if (zzI(obj2, i)) {
                        zzjq.zzr(obj, j, zzjq.zzd(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 4:
                    if (zzI(obj2, i)) {
                        zzjq.zzq(obj, j, zzjq.zzc(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 5:
                    if (zzI(obj2, i)) {
                        zzjq.zzr(obj, j, zzjq.zzd(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 6:
                    if (zzI(obj2, i)) {
                        zzjq.zzq(obj, j, zzjq.zzc(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 7:
                    if (zzI(obj2, i)) {
                        zzjq.zzm(obj, j, zzjq.zzw(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 8:
                    if (zzI(obj2, i)) {
                        zzjq.zzs(obj, j, zzjq.zzf(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 9:
                    zzB(obj, obj2, i);
                    break;
                case 10:
                    if (zzI(obj2, i)) {
                        zzjq.zzs(obj, j, zzjq.zzf(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 11:
                    if (zzI(obj2, i)) {
                        zzjq.zzq(obj, j, zzjq.zzc(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 12:
                    if (zzI(obj2, i)) {
                        zzjq.zzq(obj, j, zzjq.zzc(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 13:
                    if (zzI(obj2, i)) {
                        zzjq.zzq(obj, j, zzjq.zzc(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 14:
                    if (zzI(obj2, i)) {
                        zzjq.zzr(obj, j, zzjq.zzd(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 15:
                    if (zzI(obj2, i)) {
                        zzjq.zzq(obj, j, zzjq.zzc(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 16:
                    if (zzI(obj2, i)) {
                        zzjq.zzr(obj, j, zzjq.zzd(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 17:
                    zzB(obj, obj2, i);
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
                    zzho zzhoVarZzd = (zzho) zzjq.zzf(obj, j);
                    zzho zzhoVar = (zzho) zzjq.zzf(obj2, j);
                    int size = zzhoVarZzd.size();
                    int size2 = zzhoVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzhoVarZzd.zzc()) {
                            zzhoVarZzd = zzhoVarZzd.zzd(size2 + size);
                        }
                        zzhoVarZzd.addAll(zzhoVar);
                    }
                    if (size > 0) {
                        zzhoVar = zzhoVarZzd;
                    }
                    zzjq.zzs(obj, j, zzhoVar);
                    break;
                case 50:
                    int i4 = zziz.$r8$clinit;
                    zzjq.zzs(obj, j, zzih.zza(zzjq.zzf(obj, j), zzjq.zzf(obj2, j)));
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
                    if (zzM(obj2, i3, i)) {
                        zzjq.zzs(obj, j, zzjq.zzf(obj2, j));
                        zzE(obj, i3, i);
                    }
                    break;
                case 60:
                    zzC(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzM(obj2, i3, i)) {
                        zzjq.zzs(obj, j, zzjq.zzf(obj2, j));
                        zzE(obj, i3, i);
                    }
                    break;
                case 68:
                    zzC(obj, obj2, i);
                    break;
            }
        }
        zziz.zzp(this.zzl, obj, obj2);
        if (this.zzh) {
            zziz.zzo(this.zzm, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzix
    public final void zzh(Object obj, byte[] bArr, int i, int i2, zzfz zzfzVar) {
        zzc(obj, bArr, i, i2, 0, zzfzVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v20 */
    @Override // com.google.android.gms.internal.play_billing.zzix
    public final void zzi(Object obj, zzjw zzjwVar) throws Throwable {
        int i;
        int i2;
        int i3;
        boolean z;
        ?? r9 = 1;
        Throwable th = null;
        if (this.zzh) {
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(obj);
            throw null;
        }
        int[] iArr = this.zzc;
        Unsafe unsafe = zzb;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i7 < iArr.length) {
            int iZzs = zzs(i7);
            int[] iArr2 = this.zzc;
            int iZzr = zzr(iZzs);
            int i8 = iArr2[i7];
            if (iZzr <= 17) {
                int i9 = iArr2[i7 + 2];
                int i10 = i9 & i4;
                if (i10 != i5) {
                    i6 = i10 == i4 ? 0 : unsafe.getInt(obj, i10);
                    i5 = i10;
                }
                i = i5;
                i2 = i6;
                i3 = r9 << (i9 >>> 20);
            } else {
                i = i5;
                i2 = i6;
                i3 = 0;
            }
            long j = iZzs & i4;
            switch (iZzr) {
                case 0:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzjwVar.zzf(i8, zzjq.zza(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 1:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzjwVar.zzo(i8, zzjq.zzb(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 2:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzjwVar.zzt(i8, unsafe.getLong(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 3:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzjwVar.zzK(i8, unsafe.getLong(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 4:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzjwVar.zzr(i8, unsafe.getInt(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 5:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzjwVar.zzm(i8, unsafe.getLong(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 6:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzjwVar.zzk(i8, unsafe.getInt(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 7:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzjwVar.zzb(i8, zzjq.zzw(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 8:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzO(i8, unsafe.getObject(obj, j), zzjwVar);
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 9:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzjwVar.zzv(i8, unsafe.getObject(obj, j), zzv(i7));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 10:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzjwVar.zzd(i8, (zzgk) unsafe.getObject(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 11:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzjwVar.zzI(i8, unsafe.getInt(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 12:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzjwVar.zzi(i8, unsafe.getInt(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 13:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzjwVar.zzx(i8, unsafe.getInt(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 14:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzjwVar.zzz(i8, unsafe.getLong(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 15:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzjwVar.zzB(i8, unsafe.getInt(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 16:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzjwVar.zzD(i8, unsafe.getLong(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 17:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzjwVar.zzq(i8, unsafe.getObject(obj, j), zzv(i7));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 18:
                    z = false;
                    zziz.zzr(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, false);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 19:
                    z = false;
                    zziz.zzv(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, false);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 20:
                    z = false;
                    zziz.zzx(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, false);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 21:
                    z = false;
                    zziz.zzD(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, false);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 22:
                    z = false;
                    zziz.zzw(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, false);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 23:
                    z = false;
                    zziz.zzu(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, false);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 24:
                    z = false;
                    zziz.zzt(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, false);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 25:
                    z = false;
                    zziz.zzq(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, false);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 26:
                    int i11 = this.zzc[i7];
                    List list = (List) unsafe.getObject(obj, j);
                    int i12 = zziz.$r8$clinit;
                    if (list != null && !list.isEmpty()) {
                        zzjwVar.zzH(i11, list);
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 27:
                    int i13 = this.zzc[i7];
                    List list2 = (List) unsafe.getObject(obj, j);
                    zzix zzixVarZzv = zzv(i7);
                    int i14 = zziz.$r8$clinit;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i15 = 0; i15 < list2.size(); i15 += r9) {
                            ((zzgs) zzjwVar).zzv(i13, list2.get(i15), zzixVarZzv);
                        }
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 28:
                    int i16 = this.zzc[i7];
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i17 = zziz.$r8$clinit;
                    if (list3 != null && !list3.isEmpty()) {
                        zzjwVar.zze(i16, list3);
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 29:
                    z = false;
                    zziz.zzC(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, false);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 30:
                    z = false;
                    zziz.zzs(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, false);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 31:
                    z = false;
                    zziz.zzy(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, false);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 32:
                    z = false;
                    zziz.zzz(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, false);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 33:
                    z = false;
                    zziz.zzA(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, false);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 34:
                    z = false;
                    zziz.zzB(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, false);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 35:
                    zziz.zzr(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, r9);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 36:
                    zziz.zzv(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, r9);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 37:
                    zziz.zzx(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, r9);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 38:
                    zziz.zzD(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, r9);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 39:
                    zziz.zzw(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, r9);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 40:
                    zziz.zzu(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, r9);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 41:
                    zziz.zzt(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, r9);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 42:
                    zziz.zzq(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, r9);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 43:
                    zziz.zzC(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, r9);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 44:
                    zziz.zzs(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, r9);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 45:
                    zziz.zzy(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, r9);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 46:
                    zziz.zzz(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, r9);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 47:
                    zziz.zzA(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, r9);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 48:
                    zziz.zzB(this.zzc[i7], (List) unsafe.getObject(obj, j), zzjwVar, r9);
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 49:
                    int i18 = this.zzc[i7];
                    List list4 = (List) unsafe.getObject(obj, j);
                    zzix zzixVarZzv2 = zzv(i7);
                    int i19 = zziz.$r8$clinit;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i20 = 0; i20 < list4.size(); i20 += r9) {
                            ((zzgs) zzjwVar).zzq(i18, list4.get(i20), zzixVarZzv2);
                        }
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(zzw(i7));
                        throw th;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 51:
                    if (zzM(obj, i8, i7)) {
                        zzjwVar.zzf(i8, zzm(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 52:
                    if (zzM(obj, i8, i7)) {
                        zzjwVar.zzo(i8, zzn(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 53:
                    if (zzM(obj, i8, i7)) {
                        zzjwVar.zzt(i8, zzt(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 54:
                    if (zzM(obj, i8, i7)) {
                        zzjwVar.zzK(i8, zzt(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 55:
                    if (zzM(obj, i8, i7)) {
                        zzjwVar.zzr(i8, zzo(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 56:
                    if (zzM(obj, i8, i7)) {
                        zzjwVar.zzm(i8, zzt(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 57:
                    if (zzM(obj, i8, i7)) {
                        zzjwVar.zzk(i8, zzo(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 58:
                    if (zzM(obj, i8, i7)) {
                        zzjwVar.zzb(i8, zzN(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 59:
                    if (zzM(obj, i8, i7)) {
                        zzO(i8, unsafe.getObject(obj, j), zzjwVar);
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 60:
                    if (zzM(obj, i8, i7)) {
                        zzjwVar.zzv(i8, unsafe.getObject(obj, j), zzv(i7));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 61:
                    if (zzM(obj, i8, i7)) {
                        zzjwVar.zzd(i8, (zzgk) unsafe.getObject(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 62:
                    if (zzM(obj, i8, i7)) {
                        zzjwVar.zzI(i8, zzo(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 63:
                    if (zzM(obj, i8, i7)) {
                        zzjwVar.zzi(i8, zzo(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 64:
                    if (zzM(obj, i8, i7)) {
                        zzjwVar.zzx(i8, zzo(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 65:
                    if (zzM(obj, i8, i7)) {
                        zzjwVar.zzz(i8, zzt(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 66:
                    if (zzM(obj, i8, i7)) {
                        zzjwVar.zzB(i8, zzo(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 67:
                    if (zzM(obj, i8, i7)) {
                        zzjwVar.zzD(i8, zzt(obj, j));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                case 68:
                    if (zzM(obj, i8, i7)) {
                        zzjwVar.zzq(i8, unsafe.getObject(obj, j), zzv(i7));
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
                default:
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    r9 = 1;
                    th = null;
                    i4 = 1048575;
                    break;
            }
        }
        ((zzhk) obj).zzc.zzl(zzjwVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzix
    public final boolean zzj(Object obj, Object obj2) {
        boolean zZzE;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzs = zzs(i);
            long j = iZzs & 1048575;
            switch (zzr(iZzs)) {
                case 0:
                    if (!zzH(obj, obj2, i) || Double.doubleToLongBits(zzjq.zza(obj, j)) != Double.doubleToLongBits(zzjq.zza(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzH(obj, obj2, i) || Float.floatToIntBits(zzjq.zzb(obj, j)) != Float.floatToIntBits(zzjq.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzH(obj, obj2, i) || zzjq.zzd(obj, j) != zzjq.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzH(obj, obj2, i) || zzjq.zzd(obj, j) != zzjq.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzH(obj, obj2, i) || zzjq.zzc(obj, j) != zzjq.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzH(obj, obj2, i) || zzjq.zzd(obj, j) != zzjq.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzH(obj, obj2, i) || zzjq.zzc(obj, j) != zzjq.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzH(obj, obj2, i) || zzjq.zzw(obj, j) != zzjq.zzw(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzH(obj, obj2, i) || !zziz.zzE(zzjq.zzf(obj, j), zzjq.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzH(obj, obj2, i) || !zziz.zzE(zzjq.zzf(obj, j), zzjq.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzH(obj, obj2, i) || !zziz.zzE(zzjq.zzf(obj, j), zzjq.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzH(obj, obj2, i) || zzjq.zzc(obj, j) != zzjq.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzH(obj, obj2, i) || zzjq.zzc(obj, j) != zzjq.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzH(obj, obj2, i) || zzjq.zzc(obj, j) != zzjq.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzH(obj, obj2, i) || zzjq.zzd(obj, j) != zzjq.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzH(obj, obj2, i) || zzjq.zzc(obj, j) != zzjq.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzH(obj, obj2, i) || zzjq.zzd(obj, j) != zzjq.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzH(obj, obj2, i) || !zziz.zzE(zzjq.zzf(obj, j), zzjq.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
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
                    zZzE = zziz.zzE(zzjq.zzf(obj, j), zzjq.zzf(obj2, j));
                    break;
                case 50:
                    zZzE = zziz.zzE(zzjq.zzf(obj, j), zzjq.zzf(obj2, j));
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
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jZzp = zzp(i) & 1048575;
                    if (zzjq.zzc(obj, jZzp) != zzjq.zzc(obj2, jZzp) || !zziz.zzE(zzjq.zzf(obj, j), zzjq.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    break;
            }
            if (!zZzE) {
                return false;
            }
        }
        if (!((zzhk) obj).zzc.equals(((zzhk) obj2).zzc)) {
            return false;
        }
        if (!this.zzh) {
            return true;
        }
        WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x009f  */
    @Override // com.google.android.gms.internal.play_billing.zzix
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzk(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzip.zzk(java.lang.Object):boolean");
    }
}

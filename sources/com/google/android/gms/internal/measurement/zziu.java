package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
abstract class zziu {
    private static volatile int zza = 100;

    static double zza(byte[] bArr, int i) {
        return Double.longBitsToDouble(zzd(bArr, i));
    }

    static float zzb(byte[] bArr, int i) {
        return Float.intBitsToFloat(zzc(bArr, i));
    }

    static int zza(byte[] bArr, int i, zzit zzitVar) {
        int iZzc = zzc(bArr, i, zzitVar);
        int i2 = zzitVar.zza;
        if (i2 < 0) {
            throw zzkp.zzf();
        }
        if (i2 > bArr.length - iZzc) {
            throw zzkp.zzi();
        }
        if (i2 == 0) {
            zzitVar.zzc = zziy.zza;
            return iZzc;
        }
        zzitVar.zzc = zziy.zza(bArr, iZzc, i2);
        return iZzc + i2;
    }

    static int zza(int i, byte[] bArr, int i2, int i3, Object obj, zzlm zzlmVar, zzmu zzmuVar, zzit zzitVar) {
        zzitVar.zzd.zza(zzlmVar, i >>> 3);
        return zza(i, bArr, i2, i3, zzlq.zzc(obj), zzitVar);
    }

    static int zzc(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    private static int zza(zzme zzmeVar, byte[] bArr, int i, int i2, int i3, zzit zzitVar) {
        Object objZza = zzmeVar.zza();
        int iZza = zza(objZza, zzmeVar, bArr, i, i2, i3, zzitVar);
        zzmeVar.zzd(objZza);
        zzitVar.zzc = objZza;
        return iZza;
    }

    static int zza(zzme zzmeVar, int i, byte[] bArr, int i2, int i3, zzkm zzkmVar, zzit zzitVar) {
        int i4 = (i & (-8)) | 4;
        int iZza = zza(zzmeVar, bArr, i2, i3, i4, zzitVar);
        zzkmVar.add(zzitVar.zzc);
        while (iZza < i3) {
            int iZzc = zzc(bArr, iZza, zzitVar);
            if (i != zzitVar.zza) {
                break;
            }
            iZza = zza(zzmeVar, bArr, iZzc, i3, i4, zzitVar);
            zzkmVar.add(zzitVar.zzc);
        }
        return iZza;
    }

    static int zza(zzme zzmeVar, byte[] bArr, int i, int i2, zzit zzitVar) {
        Object objZza = zzmeVar.zza();
        int iZza = zza(objZza, zzmeVar, bArr, i, i2, zzitVar);
        zzmeVar.zzd(objZza);
        zzitVar.zzc = objZza;
        return iZza;
    }

    static int zzb(zzme zzmeVar, int i, byte[] bArr, int i2, int i3, zzkm zzkmVar, zzit zzitVar) {
        int iZza = zza(zzmeVar, bArr, i2, i3, zzitVar);
        zzkmVar.add(zzitVar.zzc);
        while (iZza < i3) {
            int iZzc = zzc(bArr, iZza, zzitVar);
            if (i != zzitVar.zza) {
                break;
            }
            iZza = zza(zzmeVar, bArr, iZzc, i3, zzitVar);
            zzkmVar.add(zzitVar.zzc);
        }
        return iZza;
    }

    static int zza(byte[] bArr, int i, zzkm zzkmVar, zzit zzitVar) {
        zzkh zzkhVar = (zzkh) zzkmVar;
        int iZzc = zzc(bArr, i, zzitVar);
        int i2 = zzitVar.zza + iZzc;
        while (iZzc < i2) {
            iZzc = zzc(bArr, iZzc, zzitVar);
            zzkhVar.zzd(zzitVar.zza);
        }
        if (iZzc == i2) {
            return iZzc;
        }
        throw zzkp.zzi();
    }

    static int zzb(byte[] bArr, int i, zzit zzitVar) {
        int iZzc = zzc(bArr, i, zzitVar);
        int i2 = zzitVar.zza;
        if (i2 < 0) {
            throw zzkp.zzf();
        }
        if (i2 == 0) {
            zzitVar.zzc = "";
            return iZzc;
        }
        zzitVar.zzc = zzna.zzb(bArr, iZzc, i2);
        return iZzc + i2;
    }

    static int zza(int i, byte[] bArr, int i2, int i3, zzmx zzmxVar, zzit zzitVar) {
        if ((i >>> 3) == 0) {
            throw zzkp.zzc();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iZzd = zzd(bArr, i2, zzitVar);
            zzmxVar.zza(i, Long.valueOf(zzitVar.zzb));
            return iZzd;
        }
        if (i4 == 1) {
            zzmxVar.zza(i, Long.valueOf(zzd(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iZzc = zzc(bArr, i2, zzitVar);
            int i5 = zzitVar.zza;
            if (i5 < 0) {
                throw zzkp.zzf();
            }
            if (i5 > bArr.length - iZzc) {
                throw zzkp.zzi();
            }
            if (i5 == 0) {
                zzmxVar.zza(i, zziy.zza);
            } else {
                zzmxVar.zza(i, zziy.zza(bArr, iZzc, i5));
            }
            return iZzc + i5;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                zzmxVar.zza(i, Integer.valueOf(zzc(bArr, i2)));
                return i2 + 4;
            }
            throw zzkp.zzc();
        }
        zzmx zzmxVarZzd = zzmx.zzd();
        int i6 = (i & (-8)) | 4;
        int i7 = zzitVar.zze + 1;
        zzitVar.zze = i7;
        zza(i7);
        int i8 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int iZzc2 = zzc(bArr, i2, zzitVar);
            int i9 = zzitVar.zza;
            i8 = i9;
            if (i9 == i6) {
                i2 = iZzc2;
                break;
            }
            int iZza = zza(i8, bArr, iZzc2, i3, zzmxVarZzd, zzitVar);
            i8 = i9;
            i2 = iZza;
        }
        zzitVar.zze--;
        if (i2 > i3 || i8 != i6) {
            throw zzkp.zzg();
        }
        zzmxVar.zza(i, zzmxVarZzd);
        return i2;
    }

    static int zzc(byte[] bArr, int i, zzit zzitVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            zzitVar.zza = b;
            return i2;
        }
        return zza(b, bArr, i2, zzitVar);
    }

    static int zza(int i, byte[] bArr, int i2, zzit zzitVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            zzitVar.zza = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            zzitVar.zza = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzitVar.zza = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzitVar.zza = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzitVar.zza = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    static int zza(int i, byte[] bArr, int i2, int i3, zzkm zzkmVar, zzit zzitVar) {
        zzkh zzkhVar = (zzkh) zzkmVar;
        int iZzc = zzc(bArr, i2, zzitVar);
        zzkhVar.zzd(zzitVar.zza);
        while (iZzc < i3) {
            int iZzc2 = zzc(bArr, iZzc, zzitVar);
            if (i != zzitVar.zza) {
                break;
            }
            iZzc = zzc(bArr, iZzc2, zzitVar);
            zzkhVar.zzd(zzitVar.zza);
        }
        return iZzc;
    }

    static int zzd(byte[] bArr, int i, zzit zzitVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            zzitVar.zzb = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        zzitVar.zzb = j2;
        return i3;
    }

    static int zza(Object obj, zzme zzmeVar, byte[] bArr, int i, int i2, int i3, zzit zzitVar) {
        zzlq zzlqVar = (zzlq) zzmeVar;
        int i4 = zzitVar.zze + 1;
        zzitVar.zze = i4;
        zza(i4);
        int iZza = zzlqVar.zza(obj, bArr, i, i2, i3, zzitVar);
        zzitVar.zze--;
        zzitVar.zzc = obj;
        return iZza;
    }

    static int zza(Object obj, zzme zzmeVar, byte[] bArr, int i, int i2, zzit zzitVar) {
        int iZza = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iZza = zza(i3, bArr, iZza, zzitVar);
            i3 = zzitVar.zza;
        }
        int i4 = iZza;
        if (i3 < 0 || i3 > i2 - i4) {
            throw zzkp.zzi();
        }
        int i5 = zzitVar.zze + 1;
        zzitVar.zze = i5;
        zza(i5);
        int i6 = i3 + i4;
        zzmeVar.zza(obj, bArr, i4, i6, zzitVar);
        zzitVar.zze--;
        zzitVar.zzc = obj;
        return i6;
    }

    static long zzd(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    private static void zza(int i) throws zzkp {
        if (i >= zza) {
            throw zzkp.zzh();
        }
    }
}

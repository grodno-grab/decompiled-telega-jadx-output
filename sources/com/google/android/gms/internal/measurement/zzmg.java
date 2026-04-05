package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzmg {
    private static final zzmu zza = new zzmw();

    static int zza(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzjn.zza(i, true);
    }

    static int zza(List list) {
        return list.size();
    }

    static int zza(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzf = size * zzjn.zzf(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iZzf += zzjn.zza((zziy) list.get(i2));
        }
        return iZzf;
    }

    static int zzb(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzb(list) + (size * zzjn.zzf(i));
    }

    static int zzb(List list) {
        int iZza;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkh) {
            zzkh zzkhVar = (zzkh) list;
            iZza = 0;
            while (i < size) {
                iZza += zzjn.zza(zzkhVar.zzb(i));
                i++;
            }
        } else {
            iZza = 0;
            while (i < size) {
                iZza += zzjn.zza(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iZza;
    }

    static int zzc(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzjn.zzb(i, 0);
    }

    static int zzc(List list) {
        return list.size() << 2;
    }

    static int zzd(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzjn.zza(i, 0L);
    }

    static int zzd(List list) {
        return list.size() << 3;
    }

    static int zza(int i, List list, zzme zzmeVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZza = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZza += zzjn.zza(i, (zzlm) list.get(i2), zzmeVar);
        }
        return iZza;
    }

    static int zze(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzjn.zzf(i));
    }

    static int zze(List list) {
        int iZzc;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkh) {
            zzkh zzkhVar = (zzkh) list;
            iZzc = 0;
            while (i < size) {
                iZzc += zzjn.zzc(zzkhVar.zzb(i));
                i++;
            }
        } else {
            iZzc = 0;
            while (i < size) {
                iZzc += zzjn.zzc(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iZzc;
    }

    static int zzf(int i, List list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return zzf(list) + (list.size() * zzjn.zzf(i));
    }

    static int zzf(List list) {
        int iZzb;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzlb) {
            zzlb zzlbVar = (zzlb) list;
            iZzb = 0;
            while (i < size) {
                iZzb += zzjn.zzb(zzlbVar.zzb(i));
                i++;
            }
        } else {
            iZzb = 0;
            while (i < size) {
                iZzb += zzjn.zzb(((Long) list.get(i)).longValue());
                i++;
            }
        }
        return iZzb;
    }

    static int zza(int i, Object obj, zzme zzmeVar) {
        return zzjn.zzb(i, (zzlm) obj, zzmeVar);
    }

    static int zzb(int i, List list, zzme zzmeVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzf = zzjn.zzf(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            iZzf += zzjn.zza((zzlm) list.get(i2), zzmeVar);
        }
        return iZzf;
    }

    static int zzg(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzg(list) + (size * zzjn.zzf(i));
    }

    static int zzg(List list) {
        int iZze;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkh) {
            zzkh zzkhVar = (zzkh) list;
            iZze = 0;
            while (i < size) {
                iZze += zzjn.zze(zzkhVar.zzb(i));
                i++;
            }
        } else {
            iZze = 0;
            while (i < size) {
                iZze += zzjn.zze(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iZze;
    }

    static int zzh(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzh(list) + (size * zzjn.zzf(i));
    }

    static int zzh(List list) {
        int iZzd;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzlb) {
            zzlb zzlbVar = (zzlb) list;
            iZzd = 0;
            while (i < size) {
                iZzd += zzjn.zzd(zzlbVar.zzb(i));
                i++;
            }
        } else {
            iZzd = 0;
            while (i < size) {
                iZzd += zzjn.zzd(((Long) list.get(i)).longValue());
                i++;
            }
        }
        return iZzd;
    }

    static int zzb(int i, List list) {
        int iZza;
        int iZza2;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iZzf = zzjn.zzf(i) * size;
        if (list instanceof zzkx) {
            zzkx zzkxVar = (zzkx) list;
            while (i2 < size) {
                Object objZza = zzkxVar.zza(i2);
                if (objZza instanceof zziy) {
                    iZza2 = zzjn.zza((zziy) objZza);
                } else {
                    iZza2 = zzjn.zza((String) objZza);
                }
                iZzf += iZza2;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof zziy) {
                    iZza = zzjn.zza((zziy) obj);
                } else {
                    iZza = zzjn.zza((String) obj);
                }
                iZzf += iZza;
                i2++;
            }
        }
        return iZzf;
    }

    static int zzi(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzi(list) + (size * zzjn.zzf(i));
    }

    static int zzi(List list) {
        int iZzg;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkh) {
            zzkh zzkhVar = (zzkh) list;
            iZzg = 0;
            while (i < size) {
                iZzg += zzjn.zzg(zzkhVar.zzb(i));
                i++;
            }
        } else {
            iZzg = 0;
            while (i < size) {
                iZzg += zzjn.zzg(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iZzg;
    }

    static int zzj(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzj(list) + (size * zzjn.zzf(i));
    }

    static int zzj(List list) {
        int iZze;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzlb) {
            zzlb zzlbVar = (zzlb) list;
            iZze = 0;
            while (i < size) {
                iZze += zzjn.zze(zzlbVar.zzb(i));
                i++;
            }
        } else {
            iZze = 0;
            while (i < size) {
                iZze += zzjn.zze(((Long) list.get(i)).longValue());
                i++;
            }
        }
        return iZze;
    }

    public static zzmu zza() {
        return zza;
    }

    static Object zza(Object obj, int i, List list, zzkl zzklVar, Object obj2, zzmu zzmuVar) {
        if (zzklVar == null) {
            return obj2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Integer num = (Integer) list.get(i3);
                int iIntValue = num.intValue();
                if (zzklVar.zza(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, num);
                    }
                    i2++;
                } else {
                    obj2 = zza(obj, i, iIntValue, obj2, zzmuVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Integer) it.next()).intValue();
                if (!zzklVar.zza(iIntValue2)) {
                    obj2 = zza(obj, i, iIntValue2, obj2, zzmuVar);
                    it.remove();
                }
            }
        }
        return obj2;
    }

    static Object zza(Object obj, int i, int i2, Object obj2, zzmu zzmuVar) {
        if (obj2 == null) {
            obj2 = zzmuVar.zzc(obj);
        }
        zzmuVar.zzb(obj2, i, i2);
        return obj2;
    }

    static void zza(zzjv zzjvVar, Object obj, Object obj2) {
        zzjw zzjwVarZza = zzjvVar.zza(obj2);
        if (zzjwVarZza.zza.isEmpty()) {
            return;
        }
        zzjvVar.zzb(obj).zza(zzjwVarZza);
    }

    static void zza(zzlj zzljVar, Object obj, Object obj2, long j) {
        zzmz.zza(obj, j, zzljVar.zza(zzmz.zze(obj, j), zzmz.zze(obj2, j)));
    }

    static void zza(zzmu zzmuVar, Object obj, Object obj2) {
        zzmuVar.zzc(obj, zzmuVar.zza(zzmuVar.zzd(obj), zzmuVar.zzd(obj2)));
    }

    public static void zza(Class cls) {
        zzkg.class.isAssignableFrom(cls);
    }

    public static void zza(int i, List list, zznl zznlVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zza(i, list, z);
    }

    public static void zza(int i, List list, zznl zznlVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zza(i, list);
    }

    public static void zzb(int i, List list, zznl zznlVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzb(i, list, z);
    }

    public static void zzc(int i, List list, zznl zznlVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzc(i, list, z);
    }

    public static void zzd(int i, List list, zznl zznlVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzd(i, list, z);
    }

    public static void zze(int i, List list, zznl zznlVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zze(i, list, z);
    }

    public static void zzf(int i, List list, zznl zznlVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzf(i, list, z);
    }

    public static void zza(int i, List list, zznl zznlVar, zzme zzmeVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zza(i, list, zzmeVar);
    }

    public static void zzg(int i, List list, zznl zznlVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzg(i, list, z);
    }

    public static void zzh(int i, List list, zznl zznlVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzh(i, list, z);
    }

    public static void zzb(int i, List list, zznl zznlVar, zzme zzmeVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzb(i, list, zzmeVar);
    }

    public static void zzi(int i, List list, zznl zznlVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzi(i, list, z);
    }

    public static void zzj(int i, List list, zznl zznlVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzj(i, list, z);
    }

    public static void zzk(int i, List list, zznl zznlVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzk(i, list, z);
    }

    public static void zzl(int i, List list, zznl zznlVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzl(i, list, z);
    }

    public static void zzb(int i, List list, zznl zznlVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzb(i, list);
    }

    public static void zzm(int i, List list, zznl zznlVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzm(i, list, z);
    }

    public static void zzn(int i, List list, zznl zznlVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzn(i, list, z);
    }

    static boolean zza(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}

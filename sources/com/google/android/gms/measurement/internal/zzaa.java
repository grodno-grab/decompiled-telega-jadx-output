package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzfw$zzd;
import com.google.android.gms.internal.measurement.zzfw$zzf;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzaa {
    String zza;
    int zzb;
    Boolean zzc;
    Boolean zzd;
    Long zze;
    Long zzf;

    private static Boolean zza(BigDecimal bigDecimal, zzfw$zzd zzfw_zzd, double d) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        Preconditions.checkNotNull(zzfw_zzd);
        if (zzfw_zzd.zzh() && zzfw_zzd.zza() != zzfw$zzd.zza.UNKNOWN_COMPARISON_TYPE) {
            zzfw$zzd.zza zzaVarZza = zzfw_zzd.zza();
            zzfw$zzd.zza zzaVar = zzfw$zzd.zza.BETWEEN;
            if (zzaVarZza == zzaVar) {
                if (!zzfw_zzd.zzl() || !zzfw_zzd.zzk()) {
                    return null;
                }
            } else if (!zzfw_zzd.zzi()) {
                return null;
            }
            zzfw$zzd.zza zzaVarZza2 = zzfw_zzd.zza();
            if (zzfw_zzd.zza() == zzaVar) {
                if (zzpj.zzb(zzfw_zzd.zzf()) && zzpj.zzb(zzfw_zzd.zze())) {
                    try {
                        BigDecimal bigDecimal5 = new BigDecimal(zzfw_zzd.zzf());
                        bigDecimal4 = new BigDecimal(zzfw_zzd.zze());
                        bigDecimal3 = bigDecimal5;
                        bigDecimal2 = null;
                    } catch (NumberFormatException unused) {
                    }
                }
                return null;
            }
            if (!zzpj.zzb(zzfw_zzd.zzd())) {
                return null;
            }
            try {
                bigDecimal2 = new BigDecimal(zzfw_zzd.zzd());
                bigDecimal3 = null;
                bigDecimal4 = null;
            } catch (NumberFormatException unused2) {
            }
            if (zzaVarZza2 == zzaVar) {
                if (bigDecimal3 == null) {
                    return null;
                }
            } else if (bigDecimal2 != null) {
            }
            int i = zzw.zzb[zzaVarZza2.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4 || bigDecimal3 == null) {
                            return null;
                        }
                        if (bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    }
                    if (bigDecimal2 != null) {
                        if (d == 0.0d) {
                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                        }
                        if (bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d).multiply(new BigDecimal(2)))) < 0) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    }
                } else if (bigDecimal2 != null) {
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                }
            } else if (bigDecimal2 != null) {
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
            }
        }
        return null;
    }

    abstract int zza();

    abstract boolean zzb();

    abstract boolean zzc();

    static Boolean zza(String str, zzfw$zzf zzfw_zzf, zzgo zzgoVar) {
        String strZze;
        List list;
        Preconditions.checkNotNull(zzfw_zzf);
        if (str == null || !zzfw_zzf.zzj() || zzfw_zzf.zzb() == zzfw$zzf.zza.UNKNOWN_MATCH_TYPE) {
            return null;
        }
        zzfw$zzf.zza zzaVarZzb = zzfw_zzf.zzb();
        zzfw$zzf.zza zzaVar = zzfw$zzf.zza.IN_LIST;
        if (zzaVarZzb == zzaVar) {
            if (zzfw_zzf.zza() == 0) {
                return null;
            }
        } else if (!zzfw_zzf.zzi()) {
            return null;
        }
        zzfw$zzf.zza zzaVarZzb2 = zzfw_zzf.zzb();
        boolean zZzg = zzfw_zzf.zzg();
        if (zZzg || zzaVarZzb2 == zzfw$zzf.zza.REGEXP || zzaVarZzb2 == zzaVar) {
            strZze = zzfw_zzf.zze();
        } else {
            strZze = zzfw_zzf.zze().toUpperCase(Locale.ENGLISH);
        }
        String str2 = strZze;
        if (zzfw_zzf.zza() == 0) {
            list = null;
        } else {
            List listZzf = zzfw_zzf.zzf();
            if (!zZzg) {
                ArrayList arrayList = new ArrayList(listZzf.size());
                Iterator it = listZzf.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                }
                listZzf = Collections.unmodifiableList(arrayList);
            }
            list = listZzf;
        }
        return zza(str, zzaVarZzb2, zZzg, str2, list, zzaVarZzb2 == zzfw$zzf.zza.REGEXP ? str2 : null, zzgoVar);
    }

    private static Boolean zza(String str, zzfw$zzf.zza zzaVar, boolean z, String str2, List list, String str3, zzgo zzgoVar) {
        if (str == null) {
            return null;
        }
        if (zzaVar == zzfw$zzf.zza.IN_LIST) {
            if (list == null || list.isEmpty()) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z && zzaVar != zzfw$zzf.zza.REGEXP) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (zzw.zza[zzaVar.ordinal()]) {
            case 1:
                if (str3 != null) {
                    try {
                    } catch (PatternSyntaxException unused) {
                        if (zzgoVar != null) {
                            zzgoVar.zzr().zza("Invalid regular expression in REGEXP audience filter. expression", str3);
                        }
                        return null;
                    }
                    break;
                }
                break;
            case 6:
                if (list != null) {
                    break;
                }
                break;
        }
        return null;
    }

    static Boolean zza(double d, zzfw$zzd zzfw_zzd) {
        try {
            return zza(new BigDecimal(d), zzfw_zzd, Math.ulp(d));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean zza(long j, zzfw$zzd zzfw_zzd) {
        try {
            return zza(new BigDecimal(j), zzfw_zzd, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean zza(String str, zzfw$zzd zzfw_zzd) {
        if (!zzpj.zzb(str)) {
            return null;
        }
        try {
            return zza(new BigDecimal(str), zzfw_zzd, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean zza(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    zzaa(String str, int i) {
        this.zza = str;
        this.zzb = i;
    }
}

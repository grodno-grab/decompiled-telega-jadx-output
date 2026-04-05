package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.measurement.zzfw$zzb;
import com.google.android.gms.internal.measurement.zzfw$zzc;
import com.google.android.gms.internal.measurement.zzfw$zzd;
import com.google.android.gms.internal.measurement.zzfw$zze;
import com.google.android.gms.internal.measurement.zzfw$zzf;
import com.google.android.gms.internal.measurement.zzgf$zza;
import com.google.android.gms.internal.measurement.zzgf$zzc;
import com.google.android.gms.internal.measurement.zzgf$zzd;
import com.google.android.gms.internal.measurement.zzgf$zze;
import com.google.android.gms.internal.measurement.zzgf$zzf;
import com.google.android.gms.internal.measurement.zzgf$zzh;
import com.google.android.gms.internal.measurement.zzgf$zzj;
import com.google.android.gms.internal.measurement.zzgf$zzk;
import com.google.android.gms.internal.measurement.zzgf$zzm;
import com.google.android.gms.internal.measurement.zzgf$zzn;
import com.google.android.gms.internal.measurement.zzgf$zzo;
import com.google.android.gms.internal.measurement.zzgf$zzp;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzpj extends zzot {
    @Override // com.google.android.gms.measurement.internal.zzot
    protected final boolean zzc() {
        return false;
    }

    static int zza(zzgf$zzk.zza zzaVar, String str) {
        if (zzaVar == null) {
            return -1;
        }
        for (int i = 0; i < zzaVar.zzd(); i++) {
            if (str.equals(zzaVar.zzk(i).zzg())) {
                return i;
            }
        }
        return -1;
    }

    final long zza(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return zza(str.getBytes(Charset.forName("UTF-8")));
    }

    final long zza(byte[] bArr) {
        Preconditions.checkNotNull(bArr);
        zzs().zzv();
        MessageDigest messageDigestZzr = zzpn.zzr();
        if (messageDigestZzr == null) {
            zzj().zzg().zza("Failed to get MD5");
            return 0L;
        }
        return zzpn.zza(messageDigestZzr.digest(bArr));
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    static Bundle zza(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzgf$zzh zzgf_zzh = (zzgf$zzh) it.next();
            String strZzg = zzgf_zzh.zzg();
            if (zzgf_zzh.zzj()) {
                bundle.putDouble(strZzg, zzgf_zzh.zza());
            } else if (zzgf_zzh.zzk()) {
                bundle.putFloat(strZzg, zzgf_zzh.zzb());
            } else if (zzgf_zzh.zzn()) {
                bundle.putString(strZzg, zzgf_zzh.zzh());
            } else if (zzgf_zzh.zzl()) {
                bundle.putLong(strZzg, zzgf_zzh.zzd());
            }
        }
        return bundle;
    }

    private final Bundle zza(Map map, boolean z) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    arrayList2.add(zza((Map) obj2, false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    final Parcelable zza(byte[] bArr, Parcelable.Creator creator) {
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return (Parcelable) creator.createFromParcel(parcelObtain);
        } catch (SafeParcelReader.ParseException unused) {
            zzj().zzg().zza("Failed to load parcelable from buffer");
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    public final /* bridge */ /* synthetic */ zzx zzg() {
        return super.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ zzaf zzd() {
        return super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzai zze() {
        return super.zze();
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    public final /* bridge */ /* synthetic */ zzar zzh() {
        return super.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzbf zzf() {
        return super.zzf();
    }

    final zzbl zza(com.google.android.gms.internal.measurement.zzad zzadVar) {
        String string;
        Object obj;
        Bundle bundleZza = zza(zzadVar.zzc(), true);
        if (bundleZza.containsKey("_o") && (obj = bundleZza.get("_o")) != null) {
            string = obj.toString();
        } else {
            string = "app";
        }
        String str = string;
        String strZzb = zzjp.zzb(zzadVar.zzb());
        if (strZzb == null) {
            strZzb = zzadVar.zzb();
        }
        return new zzbl(strZzb, new zzbg(bundleZza), str, zzadVar.zza());
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzgl zzi() {
        return super.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ zzgo zzj() {
        return super.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzha zzk() {
        return super.zzk();
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    public final /* bridge */ /* synthetic */ zzhm zzm() {
        return super.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ zzhv zzl() {
        return super.zzl();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzlp zzn() {
        return super.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    public final /* bridge */ /* synthetic */ zznp zzo() {
        return super.zzo();
    }

    final zzog zza(String str, zzgf$zzk.zza zzaVar, zzgf$zzf.zza zzaVar2, String str2) {
        int iIndexOf;
        if (!com.google.android.gms.internal.measurement.zzoy.zza() || !zze().zze(str, zzbn.zzcp)) {
            return null;
        }
        long jCurrentTimeMillis = zzb().currentTimeMillis();
        String[] strArrSplit = zze().zzd(str, zzbn.zzbo).split(StringUtils.COMMA);
        HashSet hashSet = new HashSet(strArrSplit.length);
        for (String str3 : strArrSplit) {
            Objects.requireNonNull(str3);
            if (!hashSet.add(str3)) {
                throw new IllegalArgumentException("duplicate element: " + ((Object) str3));
            }
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        zzos zzosVarZzp = zzp();
        String strZzf = zzosVarZzp.zzm().zzf(str);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(zzosVarZzp.zze().zzd(str, zzbn.zzbh));
        if (!TextUtils.isEmpty(strZzf)) {
            builder.authority(strZzf + "." + zzosVarZzp.zze().zzd(str, zzbn.zzbi));
        } else {
            builder.authority(zzosVarZzp.zze().zzd(str, zzbn.zzbi));
        }
        builder.path(zzosVarZzp.zze().zzd(str, zzbn.zzbj));
        zza(builder, "gmp_app_id", zzaVar.zzy(), setUnmodifiableSet);
        zza(builder, "gmp_version", "114010", setUnmodifiableSet);
        String strZzv = zzaVar.zzv();
        zzai zzaiVarZze = zze();
        zzfx zzfxVar = zzbn.zzcs;
        if (zzaiVarZze.zze(str, zzfxVar) && zzm().zzo(str)) {
            strZzv = "";
        }
        zza(builder, "app_instance_id", strZzv, setUnmodifiableSet);
        zza(builder, "rdid", zzaVar.zzaa(), setUnmodifiableSet);
        zza(builder, "bundle_id", zzaVar.zzu(), setUnmodifiableSet);
        String strZze = zzaVar2.zze();
        String strZza = zzjp.zza(strZze);
        if (!TextUtils.isEmpty(strZza)) {
            strZze = strZza;
        }
        zza(builder, "app_event_name", strZze, setUnmodifiableSet);
        zza(builder, "app_version", String.valueOf(zzaVar.zzb()), setUnmodifiableSet);
        String strZzz = zzaVar.zzz();
        if (zze().zze(str, zzfxVar) && zzm().zzs(str) && !TextUtils.isEmpty(strZzz) && (iIndexOf = strZzz.indexOf(".")) != -1) {
            strZzz = strZzz.substring(0, iIndexOf);
        }
        zza(builder, CommonUrlParts.OS_VERSION, strZzz, setUnmodifiableSet);
        zza(builder, "timestamp", String.valueOf(zzaVar2.zzc()), setUnmodifiableSet);
        if (zzaVar.zzae()) {
            zza(builder, "lat", "1", setUnmodifiableSet);
        }
        zza(builder, "privacy_sandbox_version", String.valueOf(zzaVar.zza()), setUnmodifiableSet);
        zza(builder, "trigger_uri_source", "1", setUnmodifiableSet);
        zza(builder, "trigger_uri_timestamp", String.valueOf(jCurrentTimeMillis), setUnmodifiableSet);
        zza(builder, "request_uuid", str2, setUnmodifiableSet);
        List<zzgf$zzh> listZzf = zzaVar2.zzf();
        Bundle bundle = new Bundle();
        for (zzgf$zzh zzgf_zzh : listZzf) {
            String strZzg = zzgf_zzh.zzg();
            if (zzgf_zzh.zzj()) {
                bundle.putString(strZzg, String.valueOf(zzgf_zzh.zza()));
            } else if (zzgf_zzh.zzk()) {
                bundle.putString(strZzg, String.valueOf(zzgf_zzh.zzb()));
            } else if (zzgf_zzh.zzn()) {
                bundle.putString(strZzg, zzgf_zzh.zzh());
            } else if (zzgf_zzh.zzl()) {
                bundle.putString(strZzg, String.valueOf(zzgf_zzh.zzd()));
            }
        }
        zza(builder, zze().zzd(str, zzbn.zzbn).split("\\|"), bundle, setUnmodifiableSet);
        List<zzgf$zzp> listZzac = zzaVar.zzac();
        Bundle bundle2 = new Bundle();
        for (zzgf$zzp zzgf_zzp : listZzac) {
            String strZzg2 = zzgf_zzp.zzg();
            if (zzgf_zzp.zzi()) {
                bundle2.putString(strZzg2, String.valueOf(zzgf_zzp.zza()));
            } else if (zzgf_zzp.zzj()) {
                bundle2.putString(strZzg2, String.valueOf(zzgf_zzp.zzb()));
            } else if (zzgf_zzp.zzm()) {
                bundle2.putString(strZzg2, zzgf_zzp.zzh());
            } else if (zzgf_zzp.zzk()) {
                bundle2.putString(strZzg2, String.valueOf(zzgf_zzp.zzc()));
            }
        }
        zza(builder, zze().zzd(str, zzbn.zzbm).split("\\|"), bundle2, setUnmodifiableSet);
        zza(builder, "dma", zzaVar.zzad() ? "1" : CommonUrlParts.Values.FALSE_INTEGER, setUnmodifiableSet);
        if (!zzaVar.zzx().isEmpty()) {
            zza(builder, "dma_cps", zzaVar.zzx(), setUnmodifiableSet);
        }
        if (zze().zza(zzbn.zzcu) && zzaVar.zzaf()) {
            zzgf$zza zzgf_zzaZzg = zzaVar.zzg();
            if (!zzgf_zzaZzg.zzh().isEmpty()) {
                zza(builder, "dl_gclid", zzgf_zzaZzg.zzh(), setUnmodifiableSet);
            }
            if (!zzgf_zzaZzg.zzg().isEmpty()) {
                zza(builder, "dl_gbraid", zzgf_zzaZzg.zzg(), setUnmodifiableSet);
            }
            if (!zzgf_zzaZzg.zzf().isEmpty()) {
                zza(builder, "dl_gs", zzgf_zzaZzg.zzf(), setUnmodifiableSet);
            }
            if (zzgf_zzaZzg.zza() > 0) {
                zza(builder, "dl_ss_ts", String.valueOf(zzgf_zzaZzg.zza()), setUnmodifiableSet);
            }
            if (!zzgf_zzaZzg.zzk().isEmpty()) {
                zza(builder, "mr_gclid", zzgf_zzaZzg.zzk(), setUnmodifiableSet);
            }
            if (!zzgf_zzaZzg.zzj().isEmpty()) {
                zza(builder, "mr_gbraid", zzgf_zzaZzg.zzj(), setUnmodifiableSet);
            }
            if (!zzgf_zzaZzg.zzi().isEmpty()) {
                zza(builder, "mr_gs", zzgf_zzaZzg.zzi(), setUnmodifiableSet);
            }
            if (zzgf_zzaZzg.zzb() > 0) {
                zza(builder, "mr_click_ts", String.valueOf(zzgf_zzaZzg.zzb()), setUnmodifiableSet);
            }
        }
        return new zzog(builder.build().toString(), jCurrentTimeMillis, 1);
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    public final /* bridge */ /* synthetic */ zzos zzp() {
        return super.zzp();
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    public final /* bridge */ /* synthetic */ zzpj h_() {
        return super.h_();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzpn zzs() {
        return super.zzs();
    }

    final zzgf$zzf zza(zzbe zzbeVar) {
        zzgf$zzf.zza zzaVarZza = zzgf$zzf.zze().zza(zzbeVar.zze);
        for (String str : zzbeVar.zzf) {
            zzgf$zzh.zza zzaVarZza2 = zzgf$zzh.zze().zza(str);
            Object objZzc = zzbeVar.zzf.zzc(str);
            Preconditions.checkNotNull(objZzc);
            zza(zzaVarZza2, objZzc);
            zzaVarZza.zza(zzaVarZza2);
        }
        if (!TextUtils.isEmpty(zzbeVar.zzc) && zzbeVar.zzf.zzc("_o") == null) {
            zzaVarZza.zza((zzgf$zzh) ((com.google.android.gms.internal.measurement.zzkg) zzgf$zzh.zze().zza("_o").zzb(zzbeVar.zzc).zzaj()));
        }
        return (zzgf$zzf) ((com.google.android.gms.internal.measurement.zzkg) zzaVarZza.zzaj());
    }

    static zzgf$zzh zza(zzgf$zzf zzgf_zzf, String str) {
        for (zzgf$zzh zzgf_zzh : zzgf_zzf.zzh()) {
            if (zzgf_zzh.zzg().equals(str)) {
                return zzgf_zzh;
            }
        }
        return null;
    }

    static com.google.android.gms.internal.measurement.zzlp zza(com.google.android.gms.internal.measurement.zzlp zzlpVar, byte[] bArr) {
        com.google.android.gms.internal.measurement.zzjt zzjtVarZza = com.google.android.gms.internal.measurement.zzjt.zza();
        if (zzjtVarZza != null) {
            return zzlpVar.zza(bArr, zzjtVarZza);
        }
        return zzlpVar.zza(bArr);
    }

    static Object zzb(zzgf$zzf zzgf_zzf, String str) {
        zzgf$zzh zzgf_zzhZza = zza(zzgf_zzf, str);
        if (zzgf_zzhZza == null) {
            return null;
        }
        if (zzgf_zzhZza.zzn()) {
            return zzgf_zzhZza.zzh();
        }
        if (zzgf_zzhZza.zzl()) {
            return Long.valueOf(zzgf_zzhZza.zzd());
        }
        if (zzgf_zzhZza.zzj()) {
            return Double.valueOf(zzgf_zzhZza.zza());
        }
        if (zzgf_zzhZza.zzc() > 0) {
            return zzb(zzgf_zzhZza.zzi());
        }
        return null;
    }

    static Object zza(zzgf$zzf zzgf_zzf, String str, Object obj) {
        Object objZzb = zzb(zzgf_zzf, str);
        return objZzb == null ? obj : objZzb;
    }

    final String zza(zzgf$zzj zzgf_zzj) {
        zzgf$zzc zzgf_zzcZzw;
        if (zzgf_zzj == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        if (zzgf_zzj.zzh()) {
            zza(sb, 0, "upload_subdomain", zzgf_zzj.zze());
        }
        if (zzgf_zzj.zzg()) {
            zza(sb, 0, "sgtm_join_id", zzgf_zzj.zzd());
        }
        for (zzgf$zzk zzgf_zzk : zzgf_zzj.zzf()) {
            if (zzgf_zzk != null) {
                zza(sb, 1);
                sb.append("bundle {\n");
                if (zzgf_zzk.zzbs()) {
                    zza(sb, 1, CommonUrlParts.PROTOCOL_VERSION, Integer.valueOf(zzgf_zzk.zzf()));
                }
                if (com.google.android.gms.internal.measurement.zzpf.zza() && zze().zze(zzgf_zzk.zzab(), zzbn.zzcg) && zzgf_zzk.zzbv()) {
                    zza(sb, 1, "session_stitching_token", zzgf_zzk.zzaq());
                }
                zza(sb, 1, "platform", zzgf_zzk.zzao());
                if (zzgf_zzk.zzbn()) {
                    zza(sb, 1, "gmp_version", Long.valueOf(zzgf_zzk.zzo()));
                }
                if (zzgf_zzk.zzcb()) {
                    zza(sb, 1, "uploading_gmp_version", Long.valueOf(zzgf_zzk.zzu()));
                }
                if (zzgf_zzk.zzbl()) {
                    zza(sb, 1, "dynamite_version", Long.valueOf(zzgf_zzk.zzm()));
                }
                if (zzgf_zzk.zzbe()) {
                    zza(sb, 1, "config_version", Long.valueOf(zzgf_zzk.zzk()));
                }
                zza(sb, 1, "gmp_app_id", zzgf_zzk.i_());
                zza(sb, 1, "admob_app_id", zzgf_zzk.zzaa());
                zza(sb, 1, CommonUrlParts.APP_ID, zzgf_zzk.zzab());
                zza(sb, 1, "app_version", zzgf_zzk.zzae());
                if (zzgf_zzk.zzba()) {
                    zza(sb, 1, "app_version_major", Integer.valueOf(zzgf_zzk.zzb()));
                }
                zza(sb, 1, "firebase_instance_id", zzgf_zzk.zzak());
                if (zzgf_zzk.zzbj()) {
                    zza(sb, 1, "dev_cert_hash", Long.valueOf(zzgf_zzk.zzl()));
                }
                zza(sb, 1, "app_store", zzgf_zzk.zzad());
                if (zzgf_zzk.zzca()) {
                    zza(sb, 1, "upload_timestamp_millis", Long.valueOf(zzgf_zzk.zzt()));
                }
                if (zzgf_zzk.zzbx()) {
                    zza(sb, 1, "start_timestamp_millis", Long.valueOf(zzgf_zzk.zzr()));
                }
                if (zzgf_zzk.zzbm()) {
                    zza(sb, 1, "end_timestamp_millis", Long.valueOf(zzgf_zzk.zzn()));
                }
                if (zzgf_zzk.zzbr()) {
                    zza(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(zzgf_zzk.zzq()));
                }
                if (zzgf_zzk.zzbq()) {
                    zza(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(zzgf_zzk.zzp()));
                }
                zza(sb, 1, "app_instance_id", zzgf_zzk.zzac());
                zza(sb, 1, "resettable_device_id", zzgf_zzk.zzap());
                zza(sb, 1, "ds_id", zzgf_zzk.zzaj());
                if (zzgf_zzk.zzbp()) {
                    zza(sb, 1, "limited_ad_tracking", Boolean.valueOf(zzgf_zzk.zzax()));
                }
                zza(sb, 1, CommonUrlParts.OS_VERSION, zzgf_zzk.zzan());
                zza(sb, 1, "device_model", zzgf_zzk.zzai());
                zza(sb, 1, "user_default_language", zzgf_zzk.zzar());
                if (zzgf_zzk.zzbz()) {
                    zza(sb, 1, "time_zone_offset_minutes", Integer.valueOf(zzgf_zzk.zzh()));
                }
                if (zzgf_zzk.zzbd()) {
                    zza(sb, 1, "bundle_sequential_index", Integer.valueOf(zzgf_zzk.zzc()));
                }
                if (zzgf_zzk.zzbi()) {
                    zza(sb, 1, "delivery_index", Integer.valueOf(zzgf_zzk.zzd()));
                }
                if (zzgf_zzk.zzbu()) {
                    zza(sb, 1, "service_upload", Boolean.valueOf(zzgf_zzk.zzay()));
                }
                zza(sb, 1, "health_monitor", zzgf_zzk.zzam());
                if (zzgf_zzk.zzbt()) {
                    zza(sb, 1, "retry_counter", Integer.valueOf(zzgf_zzk.zzg()));
                }
                if (zzgf_zzk.zzbg()) {
                    zza(sb, 1, "consent_signals", zzgf_zzk.zzag());
                }
                if (zzgf_zzk.zzbo()) {
                    zza(sb, 1, "is_dma_region", Boolean.valueOf(zzgf_zzk.zzaw()));
                }
                if (zzgf_zzk.zzbh()) {
                    zza(sb, 1, "core_platform_services", zzgf_zzk.zzah());
                }
                if (zzgf_zzk.zzbf()) {
                    zza(sb, 1, "consent_diagnostics", zzgf_zzk.zzaf());
                }
                if (zzgf_zzk.zzby()) {
                    zza(sb, 1, "target_os_version", Long.valueOf(zzgf_zzk.zzs()));
                }
                if (com.google.android.gms.internal.measurement.zzoy.zza() && zze().zze(zzgf_zzk.zzab(), zzbn.zzcp)) {
                    zza(sb, 1, "ad_services_version", Integer.valueOf(zzgf_zzk.zza()));
                    if (zzgf_zzk.zzbb() && (zzgf_zzcZzw = zzgf_zzk.zzw()) != null) {
                        zza(sb, 2);
                        sb.append("attribution_eligibility_status {\n");
                        zza(sb, 2, "eligible", Boolean.valueOf(zzgf_zzcZzw.zzf()));
                        zza(sb, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(zzgf_zzcZzw.zzh()));
                        zza(sb, 2, "pre_r", Boolean.valueOf(zzgf_zzcZzw.zzi()));
                        zza(sb, 2, "r_extensions_too_old", Boolean.valueOf(zzgf_zzcZzw.zzj()));
                        zza(sb, 2, "adservices_extension_too_old", Boolean.valueOf(zzgf_zzcZzw.zze()));
                        zza(sb, 2, "ad_storage_not_allowed", Boolean.valueOf(zzgf_zzcZzw.zzd()));
                        zza(sb, 2, "measurement_manager_disabled", Boolean.valueOf(zzgf_zzcZzw.zzg()));
                        zza(sb, 2);
                        sb.append("}\n");
                    }
                }
                if (zzgf_zzk.zzaz()) {
                    zzgf$zza zzgf_zzaZzv = zzgf_zzk.zzv();
                    zza(sb, 2);
                    sb.append("ad_campaign_info {\n");
                    if (zzgf_zzaZzv.zzn()) {
                        zza(sb, 2, "deep_link_gclid", zzgf_zzaZzv.zzh());
                    }
                    if (zzgf_zzaZzv.zzm()) {
                        zza(sb, 2, "deep_link_gbraid", zzgf_zzaZzv.zzg());
                    }
                    if (zzgf_zzaZzv.zzl()) {
                        zza(sb, 2, "deep_link_gad_source", zzgf_zzaZzv.zzf());
                    }
                    if (zzgf_zzaZzv.zzo()) {
                        zza(sb, 2, "deep_link_session_millis", Long.valueOf(zzgf_zzaZzv.zza()));
                    }
                    if (zzgf_zzaZzv.zzs()) {
                        zza(sb, 2, "market_referrer_gclid", zzgf_zzaZzv.zzk());
                    }
                    if (zzgf_zzaZzv.zzr()) {
                        zza(sb, 2, "market_referrer_gbraid", zzgf_zzaZzv.zzj());
                    }
                    if (zzgf_zzaZzv.zzq()) {
                        zza(sb, 2, "market_referrer_gad_source", zzgf_zzaZzv.zzi());
                    }
                    if (zzgf_zzaZzv.zzp()) {
                        zza(sb, 2, "market_referrer_click_millis", Long.valueOf(zzgf_zzaZzv.zzb()));
                    }
                    zza(sb, 2);
                    sb.append("}\n");
                }
                if (zzgf_zzk.zzbc()) {
                    zza(sb, 1, "batching_timestamp_millis", Long.valueOf(zzgf_zzk.zzj()));
                }
                if (zzgf_zzk.zzbw()) {
                    zzgf$zzo zzgf_zzoZzz = zzgf_zzk.zzz();
                    zza(sb, 2);
                    sb.append("sgtm_diagnostics {\n");
                    zza(sb, 2, "upload_type", zzgf_zzoZzz.zzd().name());
                    zza(sb, 2, "client_upload_eligibility", zzgf_zzoZzz.zzb().name());
                    zza(sb, 2, "service_upload_eligibility", zzgf_zzoZzz.zzc().name());
                    zza(sb, 2);
                    sb.append("}\n");
                }
                List<zzgf$zzp> listZzau = zzgf_zzk.zzau();
                if (listZzau != null) {
                    for (zzgf$zzp zzgf_zzp : listZzau) {
                        if (zzgf_zzp != null) {
                            zza(sb, 2);
                            sb.append("user_property {\n");
                            zza(sb, 2, "set_timestamp_millis", zzgf_zzp.zzl() ? Long.valueOf(zzgf_zzp.zzd()) : null);
                            zza(sb, 2, "name", zzi().zzc(zzgf_zzp.zzg()));
                            zza(sb, 2, "string_value", zzgf_zzp.zzh());
                            zza(sb, 2, "int_value", zzgf_zzp.zzk() ? Long.valueOf(zzgf_zzp.zzc()) : null);
                            zza(sb, 2, "double_value", zzgf_zzp.zzi() ? Double.valueOf(zzgf_zzp.zza()) : null);
                            zza(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<zzgf$zzd> listZzas = zzgf_zzk.zzas();
                zzgf_zzk.zzab();
                if (listZzas != null) {
                    for (zzgf$zzd zzgf_zzd : listZzas) {
                        if (zzgf_zzd != null) {
                            zza(sb, 2);
                            sb.append("audience_membership {\n");
                            if (zzgf_zzd.zzg()) {
                                zza(sb, 2, "audience_id", Integer.valueOf(zzgf_zzd.zza()));
                            }
                            if (zzgf_zzd.zzh()) {
                                zza(sb, 2, "new_audience", Boolean.valueOf(zzgf_zzd.zzf()));
                            }
                            zza(sb, 2, "current_data", zzgf_zzd.zzd());
                            if (zzgf_zzd.zzi()) {
                                zza(sb, 2, "previous_data", zzgf_zzd.zze());
                            }
                            zza(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<zzgf$zzf> listZzat = zzgf_zzk.zzat();
                if (listZzat != null) {
                    for (zzgf$zzf zzgf_zzf : listZzat) {
                        if (zzgf_zzf != null) {
                            zza(sb, 2);
                            sb.append("event {\n");
                            zza(sb, 2, "name", zzi().zza(zzgf_zzf.zzg()));
                            if (zzgf_zzf.zzk()) {
                                zza(sb, 2, "timestamp_millis", Long.valueOf(zzgf_zzf.zzd()));
                            }
                            if (zzgf_zzf.zzj()) {
                                zza(sb, 2, "previous_timestamp_millis", Long.valueOf(zzgf_zzf.zzc()));
                            }
                            if (zzgf_zzf.zzi()) {
                                zza(sb, 2, "count", Integer.valueOf(zzgf_zzf.zza()));
                            }
                            if (zzgf_zzf.zzb() != 0) {
                                zza(sb, 2, zzgf_zzf.zzh());
                            }
                            zza(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                zza(sb, 1);
                sb.append("}\n");
            }
        }
        sb.append("} // End-of-batch\n");
        return sb.toString();
    }

    final String zza(zzfw$zzb zzfw_zzb) {
        if (zzfw_zzb == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nevent_filter {\n");
        if (zzfw_zzb.zzl()) {
            zza(sb, 0, "filter_id", Integer.valueOf(zzfw_zzb.zzb()));
        }
        zza(sb, 0, "event_name", zzi().zza(zzfw_zzb.zzf()));
        String strZza = zza(zzfw_zzb.zzh(), zzfw_zzb.zzi(), zzfw_zzb.zzj());
        if (!strZza.isEmpty()) {
            zza(sb, 0, "filter_type", strZza);
        }
        if (zzfw_zzb.zzk()) {
            zza(sb, 1, "event_count_filter", zzfw_zzb.zze());
        }
        if (zzfw_zzb.zza() > 0) {
            sb.append("  filters {\n");
            Iterator it = zzfw_zzb.zzg().iterator();
            while (it.hasNext()) {
                zza(sb, 2, (zzfw$zzc) it.next());
            }
        }
        zza(sb, 1);
        sb.append("}\n}\n");
        return sb.toString();
    }

    private static String zza(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    final String zza(zzfw$zze zzfw_zze) {
        if (zzfw_zze == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (zzfw_zze.zzi()) {
            zza(sb, 0, "filter_id", Integer.valueOf(zzfw_zze.zza()));
        }
        zza(sb, 0, "property_name", zzi().zzc(zzfw_zze.zze()));
        String strZza = zza(zzfw_zze.zzf(), zzfw_zze.zzg(), zzfw_zze.zzh());
        if (!strZza.isEmpty()) {
            zza(sb, 0, "filter_type", strZza);
        }
        zza(sb, 1, zzfw_zze.zzb());
        sb.append("}\n");
        return sb.toString();
    }

    final List zza(List list, List list2) {
        int i;
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                zzj().zzr().zza("Ignoring negative bit index to be cleared", num);
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    zzj().zzr().zza("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i2 = size2;
            i = size;
            size = i2;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i);
    }

    final List zzr() {
        Map mapZza = zzbn.zza(this.zzg.zza());
        if (mapZza == null || mapZza.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iIntValue = ((Integer) zzbn.zzaz.zza(null)).intValue();
        for (Map.Entry entry : mapZza.entrySet()) {
            if (((String) entry.getKey()).startsWith("measurement.id.")) {
                try {
                    int i = Integer.parseInt((String) entry.getValue());
                    if (i != 0) {
                        arrayList.add(Integer.valueOf(i));
                        if (arrayList.size() >= iIntValue) {
                            zzj().zzr().zza("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList.size()));
                            break;
                        }
                        continue;
                    } else {
                        continue;
                    }
                } catch (NumberFormatException e) {
                    zzj().zzr().zza("Experiment ID NumberFormatException", e);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    static List zza(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2++) {
                int i3 = (i << 6) + i2;
                if (i3 < bitSet.length()) {
                    if (bitSet.get(i3)) {
                        j |= 1 << i2;
                    }
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    final Map zza(Bundle bundle, boolean z) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z2 = obj instanceof Parcelable[];
            if (z2 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z) {
                    ArrayList arrayList = new ArrayList();
                    if (z2) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(zza((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList2.get(i);
                            i++;
                            if (obj2 instanceof Bundle) {
                                arrayList.add(zza((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(zza((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    zzpj(zzou zzouVar) {
        super(zzouVar);
    }

    static void zza(zzgf$zzf.zza zzaVar, String str, Object obj) {
        List listZzf = zzaVar.zzf();
        int i = 0;
        while (true) {
            if (i >= listZzf.size()) {
                i = -1;
                break;
            } else if (str.equals(((zzgf$zzh) listZzf.get(i)).zzg())) {
                break;
            } else {
                i++;
            }
        }
        zzgf$zzh.zza zzaVarZza = zzgf$zzh.zze().zza(str);
        if (obj instanceof Long) {
            zzaVarZza.zza(((Long) obj).longValue());
        } else if (obj instanceof String) {
            zzaVarZza.zzb((String) obj);
        } else if (obj instanceof Double) {
            zzaVarZza.zza(((Double) obj).doubleValue());
        }
        if (i >= 0) {
            zzaVar.zza(i, zzaVarZza);
        } else {
            zzaVar.zza(zzaVarZza);
        }
    }

    private static void zza(Uri.Builder builder, String[] strArr, Bundle bundle, Set set) {
        for (String str : strArr) {
            String[] strArrSplit = str.split(StringUtils.COMMA);
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[strArrSplit.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                zza(builder, str3, string, set);
            }
        }
    }

    private static void zza(StringBuilder sb, int i, String str, zzgf$zzm zzgf_zzm) {
        if (zzgf_zzm == null) {
            return;
        }
        zza(sb, 3);
        sb.append(str);
        sb.append(" {\n");
        if (zzgf_zzm.zzb() != 0) {
            zza(sb, 4);
            sb.append("results: ");
            int i2 = 0;
            for (Long l : zzgf_zzm.zzi()) {
                int i3 = i2 + 1;
                if (i2 != 0) {
                    sb.append(", ");
                }
                sb.append(l);
                i2 = i3;
            }
            sb.append('\n');
        }
        if (zzgf_zzm.zzd() != 0) {
            zza(sb, 4);
            sb.append("status: ");
            int i4 = 0;
            for (Long l2 : zzgf_zzm.zzk()) {
                int i5 = i4 + 1;
                if (i4 != 0) {
                    sb.append(", ");
                }
                sb.append(l2);
                i4 = i5;
            }
            sb.append('\n');
        }
        if (zzgf_zzm.zza() != 0) {
            zza(sb, 4);
            sb.append("dynamic_filter_timestamps: {");
            int i6 = 0;
            for (zzgf$zze zzgf_zze : zzgf_zzm.zzh()) {
                int i7 = i6 + 1;
                if (i6 != 0) {
                    sb.append(", ");
                }
                sb.append(zzgf_zze.zzf() ? Integer.valueOf(zzgf_zze.zza()) : null);
                sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
                sb.append(zzgf_zze.zze() ? Long.valueOf(zzgf_zze.zzb()) : null);
                i6 = i7;
            }
            sb.append("}\n");
        }
        if (zzgf_zzm.zzc() != 0) {
            zza(sb, 4);
            sb.append("sequence_filter_timestamps: {");
            int i8 = 0;
            for (zzgf$zzn zzgf_zzn : zzgf_zzm.zzj()) {
                int i9 = i8 + 1;
                if (i8 != 0) {
                    sb.append(", ");
                }
                sb.append(zzgf_zzn.zzf() ? Integer.valueOf(zzgf_zzn.zzb()) : null);
                sb.append(": [");
                Iterator it = zzgf_zzn.zze().iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i11 = i10 + 1;
                    if (i10 != 0) {
                        sb.append(", ");
                    }
                    sb.append(jLongValue);
                    i10 = i11;
                }
                sb.append("]");
                i8 = i9;
            }
            sb.append("}\n");
        }
        zza(sb, 3);
        sb.append("}\n");
    }

    private final void zza(StringBuilder sb, int i, List list) {
        if (list == null) {
            return;
        }
        int i2 = i + 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzgf$zzh zzgf_zzh = (zzgf$zzh) it.next();
            if (zzgf_zzh != null) {
                zza(sb, i2);
                sb.append("param {\n");
                zza(sb, i2, "name", zzgf_zzh.zzm() ? zzi().zzb(zzgf_zzh.zzg()) : null);
                zza(sb, i2, "string_value", zzgf_zzh.zzn() ? zzgf_zzh.zzh() : null);
                zza(sb, i2, "int_value", zzgf_zzh.zzl() ? Long.valueOf(zzgf_zzh.zzd()) : null);
                zza(sb, i2, "double_value", zzgf_zzh.zzj() ? Double.valueOf(zzgf_zzh.zza()) : null);
                if (zzgf_zzh.zzc() > 0) {
                    zza(sb, i2, zzgf_zzh.zzi());
                }
                zza(sb, i2);
                sb.append("}\n");
            }
        }
    }

    private final void zza(StringBuilder sb, int i, zzfw$zzc zzfw_zzc) {
        if (zzfw_zzc == null) {
            return;
        }
        zza(sb, i);
        sb.append("filter {\n");
        if (zzfw_zzc.zzg()) {
            zza(sb, i, "complement", Boolean.valueOf(zzfw_zzc.zzf()));
        }
        if (zzfw_zzc.zzi()) {
            zza(sb, i, "param_name", zzi().zzb(zzfw_zzc.zze()));
        }
        if (zzfw_zzc.zzj()) {
            int i2 = i + 1;
            zzfw$zzf zzfw_zzfZzd = zzfw_zzc.zzd();
            if (zzfw_zzfZzd != null) {
                zza(sb, i2);
                sb.append("string_filter");
                sb.append(" {\n");
                if (zzfw_zzfZzd.zzj()) {
                    zza(sb, i2, "match_type", zzfw_zzfZzd.zzb().name());
                }
                if (zzfw_zzfZzd.zzi()) {
                    zza(sb, i2, "expression", zzfw_zzfZzd.zze());
                }
                if (zzfw_zzfZzd.zzh()) {
                    zza(sb, i2, "case_sensitive", Boolean.valueOf(zzfw_zzfZzd.zzg()));
                }
                if (zzfw_zzfZzd.zza() > 0) {
                    zza(sb, i + 2);
                    sb.append("expression_list {\n");
                    for (String str : zzfw_zzfZzd.zzf()) {
                        zza(sb, i + 3);
                        sb.append(str);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                zza(sb, i2);
                sb.append("}\n");
            }
        }
        if (zzfw_zzc.zzh()) {
            zza(sb, i + 1, "number_filter", zzfw_zzc.zzc());
        }
        zza(sb, i);
        sb.append("}\n");
    }

    private static void zza(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    private static void zza(StringBuilder sb, int i, String str, zzfw$zzd zzfw_zzd) {
        if (zzfw_zzd == null) {
            return;
        }
        zza(sb, i);
        sb.append(str);
        sb.append(" {\n");
        if (zzfw_zzd.zzh()) {
            zza(sb, i, "comparison_type", zzfw_zzd.zza().name());
        }
        if (zzfw_zzd.zzj()) {
            zza(sb, i, "match_as_float", Boolean.valueOf(zzfw_zzd.zzg()));
        }
        if (zzfw_zzd.zzi()) {
            zza(sb, i, "comparison_value", zzfw_zzd.zzd());
        }
        if (zzfw_zzd.zzl()) {
            zza(sb, i, "min_comparison_value", zzfw_zzd.zzf());
        }
        if (zzfw_zzd.zzk()) {
            zza(sb, i, "max_comparison_value", zzfw_zzd.zze());
        }
        zza(sb, i);
        sb.append("}\n");
    }

    private static void zza(Uri.Builder builder, String str, String str2, Set set) {
        if (set.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    private static void zza(StringBuilder sb, int i, String str, Object obj) {
        if (obj == null) {
            return;
        }
        zza(sb, i + 1);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzt() {
        super.zzt();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzu() {
        super.zzu();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzv() {
        super.zzv();
    }

    final void zza(zzgf$zzh.zza zzaVar, Object obj) {
        Preconditions.checkNotNull(obj);
        zzaVar.zze().zzc().zzb().zzd();
        if (obj instanceof String) {
            zzaVar.zzb((String) obj);
            return;
        }
        if (obj instanceof Long) {
            zzaVar.zza(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            zzaVar.zza(((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            ArrayList arrayList = new ArrayList();
            for (Bundle bundle : (Bundle[]) obj) {
                if (bundle != null) {
                    zzgf$zzh.zza zzaVarZze = zzgf$zzh.zze();
                    for (String str : bundle.keySet()) {
                        zzgf$zzh.zza zzaVarZza = zzgf$zzh.zze().zza(str);
                        Object obj2 = bundle.get(str);
                        if (obj2 instanceof Long) {
                            zzaVarZza.zza(((Long) obj2).longValue());
                        } else if (obj2 instanceof String) {
                            zzaVarZza.zzb((String) obj2);
                        } else if (obj2 instanceof Double) {
                            zzaVarZza.zza(((Double) obj2).doubleValue());
                        }
                        zzaVarZze.zza(zzaVarZza);
                    }
                    if (zzaVarZze.zza() > 0) {
                        arrayList.add((zzgf$zzh) ((com.google.android.gms.internal.measurement.zzkg) zzaVarZze.zzaj()));
                    }
                }
            }
            zzaVar.zza(arrayList);
            return;
        }
        zzj().zzg().zza("Ignoring invalid (type) event param value", obj);
    }

    final void zza(zzgf$zzp.zza zzaVar, Object obj) {
        Preconditions.checkNotNull(obj);
        zzaVar.zzc().zzb().zza();
        if (obj instanceof String) {
            zzaVar.zzb((String) obj);
            return;
        }
        if (obj instanceof Long) {
            zzaVar.zza(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            zzaVar.zza(((Double) obj).doubleValue());
        } else {
            zzj().zzg().zza("Ignoring invalid (type) user attribute value", obj);
        }
    }

    static boolean zza(zzbl zzblVar, zzp zzpVar) {
        Preconditions.checkNotNull(zzblVar);
        Preconditions.checkNotNull(zzpVar);
        return (TextUtils.isEmpty(zzpVar.zzb) && TextUtils.isEmpty(zzpVar.zzp)) ? false : true;
    }

    static boolean zza(List list, int i) {
        if (i < (list.size() << 6)) {
            return ((1 << (i % 64)) & ((Long) list.get(i / 64)).longValue()) != 0;
        }
        return false;
    }

    final boolean zza(long j, long j2) {
        return j == 0 || j2 <= 0 || Math.abs(zzb().currentTimeMillis() - j) > j2;
    }

    static boolean zzb(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    final byte[] zzb(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            zzj().zzg().zza("Failed to gzip content", e);
            throw e;
        }
    }

    final byte[] zzc(byte[] bArr) throws IOException {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[1024];
            while (true) {
                int i = gZIPInputStream.read(bArr2);
                if (i > 0) {
                    byteArrayOutputStream.write(bArr2, 0, i);
                } else {
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException e) {
            zzj().zzg().zza("Failed to ungzip content", e);
            throw e;
        }
    }

    static Bundle[] zzb(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzgf$zzh zzgf_zzh = (zzgf$zzh) it.next();
            if (zzgf_zzh != null) {
                Bundle bundle = new Bundle();
                for (zzgf$zzh zzgf_zzh2 : zzgf_zzh.zzi()) {
                    if (zzgf_zzh2.zzn()) {
                        bundle.putString(zzgf_zzh2.zzg(), zzgf_zzh2.zzh());
                    } else if (zzgf_zzh2.zzl()) {
                        bundle.putLong(zzgf_zzh2.zzg(), zzgf_zzh2.zzd());
                    } else if (zzgf_zzh2.zzj()) {
                        bundle.putDouble(zzgf_zzh2.zzg(), zzgf_zzh2.zza());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }
}

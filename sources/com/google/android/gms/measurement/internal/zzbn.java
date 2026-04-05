package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.fasterxml.jackson.core.StreamReadConstraints;
import com.google.android.gms.internal.measurement.zzpq;
import com.google.android.gms.internal.measurement.zzpr;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzbn {
    public static final zzfx zza;
    public static final zzfx zzaa;
    public static final zzfx zzab;
    public static final zzfx zzac;
    public static final zzfx zzad;
    public static final zzfx zzae;
    public static final zzfx zzaf;
    public static final zzfx zzag;
    public static final zzfx zzah;
    public static final zzfx zzai;
    public static final zzfx zzaj;
    public static final zzfx zzak;
    public static final zzfx zzal;
    public static final zzfx zzam;
    public static final zzfx zzan;
    public static final zzfx zzao;
    public static final zzfx zzap;
    public static final zzfx zzaq;
    public static final zzfx zzar;
    public static final zzfx zzas;
    public static final zzfx zzat;
    public static final zzfx zzau;
    public static final zzfx zzav;
    public static final zzfx zzaw;
    public static final zzfx zzax;
    public static final zzfx zzay;
    public static final zzfx zzaz;
    public static final zzfx zzb;
    public static final zzfx zzba;
    public static final zzfx zzbb;
    public static final zzfx zzbc;
    public static final zzfx zzbd;
    public static final zzfx zzbe;
    public static final zzfx zzbf;
    public static final zzfx zzbg;
    public static final zzfx zzbh;
    public static final zzfx zzbi;
    public static final zzfx zzbj;
    public static final zzfx zzbk;
    public static final zzfx zzbl;
    public static final zzfx zzbm;
    public static final zzfx zzbn;
    public static final zzfx zzbo;
    public static final zzfx zzbp;
    public static final zzfx zzbq;
    public static final zzfx zzbr;
    public static final zzfx zzbs;
    public static final zzfx zzbt;
    public static final zzfx zzbu;
    public static final zzfx zzbv;
    public static final zzfx zzbw;
    public static final zzfx zzbx;
    public static final zzfx zzby;
    public static final zzfx zzbz;
    public static final zzfx zzc;
    public static final zzfx zzca;
    public static final zzfx zzcb;
    public static final zzfx zzcc;
    public static final zzfx zzcd;
    public static final zzfx zzce;
    public static final zzfx zzcf;
    public static final zzfx zzcg;
    public static final zzfx zzch;
    public static final zzfx zzci;
    public static final zzfx zzcj;
    public static final zzfx zzck;
    public static final zzfx zzcl;
    public static final zzfx zzcm;
    public static final zzfx zzcn;
    public static final zzfx zzco;
    public static final zzfx zzcp;
    public static final zzfx zzcq;
    public static final zzfx zzcr;
    public static final zzfx zzcs;
    public static final zzfx zzct;
    public static final zzfx zzcu;
    public static final zzfx zzcv;
    public static final zzfx zzcw;
    public static final zzfx zzcx;
    public static final zzfx zzcy;
    public static final zzfx zzcz;
    public static final zzfx zzd;
    public static final zzfx zzda;
    public static final zzfx zzdb;
    public static final zzfx zzdc;
    public static final zzfx zzdd;
    public static final zzfx zzde;
    private static final List zzdf = Collections.synchronizedList(new ArrayList());
    public static final zzfx zze;
    public static final zzfx zzf;
    public static final zzfx zzg;
    public static final zzfx zzh;
    public static final zzfx zzi;
    public static final zzfx zzj;
    public static final zzfx zzk;
    public static final zzfx zzl;
    public static final zzfx zzm;
    public static final zzfx zzn;
    public static final zzfx zzo;
    public static final zzfx zzp;
    public static final zzfx zzq;
    public static final zzfx zzr;
    public static final zzfx zzs;
    public static final zzfx zzt;
    public static final zzfx zzu;
    public static final zzfx zzv;
    public static final zzfx zzw;
    public static final zzfx zzx;
    public static final zzfx zzy;
    public static final zzfx zzz;

    private static zzfx zza(String str, Object obj, zzfv zzfvVar) {
        return zza(str, obj, obj, zzfvVar, true);
    }

    private static zzfx zza(String str, Object obj, Object obj2, zzfv zzfvVar, boolean z) {
        zzfx zzfxVar = new zzfx(str, obj, obj2, zzfvVar);
        if (z) {
            zzdf.add(zzfxVar);
        }
        return zzfxVar;
    }

    private static zzfx zza(String str, Object obj) {
        return zza(str, obj, obj, null, false);
    }

    private static zzfx zzb(String str, Object obj, zzfv zzfvVar) {
        return zza(str, obj, obj, zzfvVar, false);
    }

    public static Map zza(Context context) {
        com.google.android.gms.internal.measurement.zzhi zzhiVarZza = com.google.android.gms.internal.measurement.zzhi.zza(context.getContentResolver(), com.google.android.gms.internal.measurement.zzhu.zza("com.google.android.gms.measurement"), new Runnable() { // from class: com.google.android.gms.measurement.internal.zzbm
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.gms.internal.measurement.zzhx.zzc();
            }
        });
        return zzhiVarZza == null ? Collections.emptyMap() : zzhiVarZza.zza();
    }

    static {
        Collections.synchronizedSet(new HashSet());
        zza = zzb("measurement.ad_id_cache_time", 10000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzbp
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zza());
            }
        });
        zzb = zzb("measurement.app_uninstalled_additional_ad_id_cache_time", 3600000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzcm
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzb());
            }
        });
        zzc = zzb("measurement.monitoring.sample_period_millis", 86400000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzcy
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzt());
            }
        });
        zzd = zza("measurement.config.cache_time", 86400000L, 3600000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdk
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzd());
            }
        }, false);
        zze = zzb("measurement.config.url_scheme", "https", new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdw
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zznu.zzbc();
            }
        });
        zzf = zzb("measurement.config.url_authority", "app-measurement.com", new zzfv() { // from class: com.google.android.gms.measurement.internal.zzei
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zznu.zzbb();
            }
        });
        zzg = zzb("measurement.upload.max_bundles", 100, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzeu
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzap());
            }
        });
        zzh = zzb("measurement.upload.max_batch_size", 65536, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzfg
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzax());
            }
        });
        zzi = zzb("measurement.upload.max_bundle_size", 65536, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzfs
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzao());
            }
        });
        zzj = zzb("measurement.upload.max_events_per_bundle", 1000, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzca
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzas());
            }
        });
        zzk = zzb("measurement.upload.max_events_per_day", 100000, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzcd
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzat());
            }
        });
        zzl = zzb("measurement.upload.max_error_events_per_day", 1000, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzcc
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzar());
            }
        });
        zzm = zzb("measurement.upload.max_public_events_per_day", Integer.valueOf(StreamReadConstraints.DEFAULT_MAX_NAME_LEN), new zzfv() { // from class: com.google.android.gms.measurement.internal.zzcf
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzau());
            }
        });
        zzn = zzb("measurement.upload.max_conversions_per_day", Integer.valueOf(AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_COUNT_UPPER_BOUND), new zzfv() { // from class: com.google.android.gms.measurement.internal.zzce
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzaq());
            }
        });
        zzo = zzb("measurement.upload.max_realtime_events_per_day", 10, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzch
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzaw());
            }
        });
        zzp = zzb("measurement.store.max_stored_events_per_app", 100000, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzcg
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzk());
            }
        });
        zzq = zzb("measurement.upload.url", "https://app-measurement.com/a", new zzfv() { // from class: com.google.android.gms.measurement.internal.zzcj
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zznu.zzbl();
            }
        });
        zzr = zzb("measurement.sgtm.google_signal.url", "https://app-measurement.com/s/d", new zzfv() { // from class: com.google.android.gms.measurement.internal.zzci
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zznu.zzbe();
            }
        });
        zzs = zzb("measurement.sgtm.service_upload_apps_list", "de.zalando.mobile", new zzfv() { // from class: com.google.android.gms.measurement.internal.zzck
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zznu.zzbg();
            }
        });
        zzt = zzb("measurement.sgtm.upload.retry_interval", 1800000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzcn
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzad());
            }
        });
        zzu = zzb("measurement.sgtm.upload.retry_max_wait", 21600000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzcp
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzae());
            }
        });
        zzv = zzb("measurement.sgtm.upload.max_queued_batches", 5000, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzco
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzz());
            }
        });
        zzw = zzb("measurement.sgtm.upload.batches_retrieval_limit", 10, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzcr
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzy());
            }
        });
        zzx = zzb("measurement.sgtm.upload.min_delay_after_startup", 5000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzcq
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzac());
            }
        });
        zzy = zzb("measurement.sgtm.upload.min_delay_after_broadcast", 1000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzct
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzab());
            }
        });
        zzz = zzb("measurement.sgtm.upload.min_delay_after_background", 600000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzcs
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzaa());
            }
        });
        zzaa = zzb("measurement.upload.backoff_period", 43200000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzcv
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzal());
            }
        });
        zzab = zzb("measurement.upload.window_interval", 3600000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzcx
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzba());
            }
        });
        zzac = zzb("measurement.upload.interval", 3600000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzcw
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzan());
            }
        });
        zzad = zzb("measurement.upload.realtime_upload_interval", 10000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzcz
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzv());
            }
        });
        zzae = zzb("measurement.upload.debug_upload_interval", 1000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdb
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zze());
            }
        });
        zzaf = zzb("measurement.upload.minimum_delay", 500L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzda
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzs());
            }
        });
        zzag = zzb("measurement.alarm_manager.minimum_interval", 60000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdd
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzr());
            }
        });
        zzah = zzb("measurement.upload.stale_data_deletion_interval", 86400000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdc
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzaf());
            }
        });
        zzai = zzb("measurement.upload.refresh_blacklisted_config_interval", 604800000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdf
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzw());
            }
        });
        zzaj = zzb("measurement.upload.initial_upload_delay_time", 15000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzde
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzam());
            }
        });
        zzak = zzb("measurement.upload.retry_time", 1800000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdg
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzaz());
            }
        });
        zzal = zzb("measurement.upload.retry_count", 6, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdj
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzay());
            }
        });
        zzam = zzb("measurement.upload.max_queue_time", 518400000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdi
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzav());
            }
        });
        zzan = zzb("measurement.upload.google_signal_max_queue_time", 300000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdl
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzg());
            }
        });
        zzao = zzb("measurement.lifetimevalue.max_currency_tracked", 4, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdn
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzh());
            }
        });
        zzap = zzb("measurement.audience.filter_result_max_count", 200, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdm
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzm());
            }
        });
        zzaq = zza("measurement.upload.max_public_user_properties", 100);
        zzar = zza("measurement.upload.max_event_name_cardinality", 2000);
        zzas = zza("measurement.upload.max_public_event_params", 100);
        zzat = zzb("measurement.service_client.idle_disconnect_millis", 5000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdp
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzx());
            }
        });
        Boolean bool = Boolean.FALSE;
        zzau = zzb("measurement.test.boolean_flag", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdo
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzot.zzf());
            }
        });
        zzav = zzb("measurement.test.string_flag", "---", new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdr
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zzot.zze();
            }
        });
        zzaw = zzb("measurement.test.long_flag", -1L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdt
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zzot.zzd());
            }
        });
        zza("measurement.test.cached_long_flag", -1L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzds
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zzot.zzb());
            }
        });
        zzax = zzb("measurement.test.int_flag", -2, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdv
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zzot.zzc());
            }
        });
        zzay = zzb("measurement.test.double_flag", Double.valueOf(-3.0d), new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdu
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Double.valueOf(com.google.android.gms.internal.measurement.zzot.zza());
            }
        });
        zzaz = zzb("measurement.experiment.max_ids", 50, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdx
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzl());
            }
        });
        zzba = zzb("measurement.upload.max_item_scoped_custom_parameters", 27, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdz
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzn());
            }
        });
        zzbb = zza("measurement.upload.max_event_parameter_value_length", 500, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdy
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzj());
            }
        });
        zzbc = zzb("measurement.max_bundles_per_iteration", 100, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzeb
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzc());
            }
        });
        zzbd = zzb("measurement.sdk.attribution.cache.ttl", 604800000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzea
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzaj());
            }
        });
        zzbe = zzb("measurement.redaction.app_instance_id.ttl", 7200000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzec
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzak());
            }
        });
        zzbf = zzb("measurement.rb.attribution.client.min_ad_services_version", 7, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzef
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzq());
            }
        });
        zzbg = zzb("measurement.dma_consent.max_daily_dcu_realtime_events", 1, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzee
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzi());
            }
        });
        zzbh = zzb("measurement.rb.attribution.uri_scheme", "https", new zzfv() { // from class: com.google.android.gms.measurement.internal.zzeh
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zznu.zzbk();
            }
        });
        zzbi = zzb("measurement.rb.attribution.uri_authority", "google-analytics.com", new zzfv() { // from class: com.google.android.gms.measurement.internal.zzeg
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zznu.zzbh();
            }
        });
        zzbj = zzb("measurement.rb.attribution.uri_path", "privacy-sandbox/register-app-conversion", new zzfv() { // from class: com.google.android.gms.measurement.internal.zzej
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zznu.zzbi();
            }
        });
        zzbk = zzb("measurement.session.engagement_interval", 3600000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzel
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzf());
            }
        });
        zzbl = zzb("measurement.rb.attribution.app_allowlist", "com.labpixies.flood,com.sofascore.results,games.spearmint.triplecrush,com.block.juggle,io.supercent.linkedcubic,com.cdtg.gunsound,com.corestudios.storemanagementidle,com.cdgames.fidget3d,io.supercent.burgeridle,io.supercent.pizzaidle,jp.ne.ibis.ibispaintx.app,com.dencreak.dlcalculator,com.ebay.kleinanzeigen,de.wetteronline.wetterapp,com.game.shape.shift,com.champion.cubes,bubbleshooter.orig,com.wolt.android,com.master.hotelmaster,com.games.bus.arrival,com.playstrom.dop2,com.huuuge.casino.slots,com.ig.spider.fighting,com.jura.coloring.page,com.rikkogame.ragdoll2,com.ludo.king,com.sigma.prank.sound.haircut,com.crazy.block.robo.monster.cliffs.craft,com.fugo.wow,com.maps.locator.gps.gpstracker.phone,com.gamovation.tileclub,com.pronetis.ironball2,com.meesho.supply,pdf.pdfreader.viewer.editor.free,com.dino.race.master,com.ig.moto.racing,ai.photo.enhancer.photoclear,com.duolingo,com.candle.magic_piano,com.free.vpn.super.hotspot.open,sg.bigo.live,com.cdg.tictactoe,com.zhiliaoapp.musically.go,com.wildspike.wormszone,com.mast.status.video.edit,com.vyroai.photoeditorone,com.pujiagames.deeeersimulator,com.superbinogo.jungleboyadventure,com.trustedapp.pdfreaderpdfviewer,com.artimind.aiart.artgenerator.artavatar,de.cellular.ottohybrid,com.zeptolab.cats.google,in.crossy.daily_crossword", new zzfv() { // from class: com.google.android.gms.measurement.internal.zzek
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zznu.zzbf();
            }
        });
        zzbm = zzb("measurement.rb.attribution.user_properties", "_npa,npa|_fot,fot", new zzfv() { // from class: com.google.android.gms.measurement.internal.zzen
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zznu.zzbm();
            }
        });
        zzbn = zzb("measurement.rb.attribution.event_params", "value|currency", new zzfv() { // from class: com.google.android.gms.measurement.internal.zzep
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zznu.zzbd();
            }
        });
        zzbo = zzb("measurement.rb.attribution.query_parameters_to_remove", "", new zzfv() { // from class: com.google.android.gms.measurement.internal.zzeo
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zznu.zzbj();
            }
        });
        zzbp = zzb("measurement.rb.attribution.max_queue_time", 864000000L, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzer
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zznu.zzai());
            }
        });
        zzbq = zzb("measurement.rb.attribution.max_retry_delay_seconds", 16, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzeq
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzag());
            }
        });
        zzbr = zzb("measurement.rb.attribution.client.min_time_after_boot_seconds", 0, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzet
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzah());
            }
        });
        zzb("measurement.rb.attribution.max_trigger_uris_queried_at_once", 0, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzes
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzp());
            }
        });
        zzbs = zzb("measurement.rb.max_trigger_registrations_per_day", 1000, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzev
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzo());
            }
        });
        Boolean bool2 = Boolean.TRUE;
        zzbt = zzb("measurement.config.bundle_for_all_apps_on_backgrounded", bool2, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzex
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zznu.zzbn());
            }
        });
        zzbu = zzb("measurement.config.notify_trigger_uris_on_backgrounded", bool2, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzew
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zznu.zzbo());
            }
        });
        zzbv = zzb("measurement.rb.attribution.notify_app_delay_millis", 0, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzey
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznu.zzu());
            }
        });
        zzbw = zza("measurement.quality.checksum", bool);
        zzbx = zzb("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzfb
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzoh.zzc());
            }
        });
        zzby = zzb("measurement.audience.refresh_event_count_filters_timestamp", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzfa
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzoh.zzb());
            }
        });
        zzbz = zza("measurement.audience.use_bundle_timestamp_for_event_count_filters", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzfd
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzoh.zzd());
            }
        });
        zzca = zzb("measurement.sdk.collection.last_deep_link_referrer_campaign2", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzfc
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzos.zza());
            }
        });
        zzcb = zzb("measurement.integration.disable_firebase_instance_id", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzff
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(zzpq.zzb());
            }
        });
        zzcc = zzb("measurement.collection.service.update_with_analytics_fix", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzfe
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(zzpr.zza());
            }
        });
        zzcd = zzb("measurement.service.storage_consent_support_version", 203600, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzfh
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zza());
            }
        });
        zzce = zzb("measurement.service.store_null_safelist", bool2, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzfj
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzog.zzb());
            }
        });
        zzcf = zzb("measurement.service.store_safelist", bool2, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzfl
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzog.zzc());
            }
        });
        zzcg = zzb("measurement.session_stitching_token_enabled", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzfk
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzpf.zzb());
            }
        });
        zzch = zzb("measurement.sgtm.upload_queue", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzfn
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzpl.zzg());
            }
        });
        zzci = zzb("measurement.sgtm.google_signal.enable", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzfm
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzpl.zzc());
            }
        });
        zzcj = zzb("measurement.sgtm.no_proxy.service", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzfp
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzpl.zze());
            }
        });
        zzck = zzb("measurement.sgtm.service.batching_on_backgrounded", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzfo
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzpl.zzf());
            }
        });
        zzcl = zza("measurement.sgtm.no_proxy.client.dev", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzfr
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzpl.zzd());
            }
        });
        zzcm = zza("measurement.sgtm.client.upload_on_backgrounded.dev", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzfq
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzpl.zzb());
            }
        });
        zzcn = zza("measurement.sgtm.client.scion_upload_action.dev", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzft
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzpl.zza());
            }
        });
        zzco = zzb("measurement.gmscore_client_telemetry", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzbr
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzon.zza());
            }
        });
        zzcp = zza("measurement.rb.attribution.service", bool2, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzbq
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzoy.zzi());
            }
        });
        zzcq = zza("measurement.rb.attribution.client2", bool2, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzbt
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzoy.zzc());
            }
        });
        zzcr = zzb("measurement.rb.attribution.uuid_generation", bool2, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzbs
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzoy.zzk());
            }
        });
        zzcs = zzb("measurement.rb.attribution.enable_trigger_redaction", bool2, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzbv
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzoy.zzj());
            }
        });
        zzb("measurement.rb.attribution.followup1.service", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzbu
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzoy.zzd());
            }
        });
        zzct = zzb("measurement.rb.attribution.retry_disposition", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzbx
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzoy.zzh());
            }
        });
        zzcu = zzb("measurement.rb.attribution.ad_campaign_info", bool2, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzbw
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzoy.zzb());
            }
        });
        zzcv = zzb("measurement.client.sessions.enable_fix_background_engagement", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzbz
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzpk.zza());
            }
        });
        zzcw = zzb("measurement.fix_engagement_on_reset_analytics_data", bool2, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzby
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzom.zza());
            }
        });
        zzcx = zzb("measurement.set_default_event_parameters_propagate_clear.service.dev", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzcl
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzob.zzb());
            }
        });
        zzcy = zzb("measurement.set_default_event_parameters_propagate_clear.client.dev", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzcu
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzob.zza());
            }
        });
        zzcz = zzb("measurement.set_default_event_parameters.fix_deferred_analytics_collection", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdh
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzoa.zza());
            }
        });
        zzda = zzb("measurement.chimera.parameter.service", bool2, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzdq
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zznp.zzb());
            }
        });
        zzdb = zzb("measurement.service.ad_impression.convert_value_to_double", bool2, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzed
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzno.zza());
            }
        });
        zzb("measurement.rb.attribution.service.enable_max_trigger_uris_queried_at_once", bool2, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzem
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzoy.zzg());
            }
        });
        zzb("measurement.remove_conflicting_first_party_apis.dev", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzez
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzoz.zza());
            }
        });
        zzdc = zzb("measurement.rb.attribution.service.trigger_uris_high_priority", bool2, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzfi
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzoy.zzf());
            }
        });
        zzdd = zzb("measurement.rb.attribution.client.get_trigger_uris_async", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzbo
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzoy.zze());
            }
        });
        zzde = zzb("measurement.backfill_session_ids.service", bool, new zzfv() { // from class: com.google.android.gms.measurement.internal.zzcb
            @Override // com.google.android.gms.measurement.internal.zzfv
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzpe.zzb());
            }
        });
    }
}

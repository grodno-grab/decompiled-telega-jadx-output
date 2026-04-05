package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzgf$zzf;
import com.google.android.gms.internal.measurement.zzgf$zzl;
import com.google.android.gms.internal.measurement.zzgf$zzp;
import com.google.android.gms.internal.measurement.zzkg;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgf$zzk extends zzkg implements zzlo {
    private static final zzgf$zzk zzc;
    private static volatile zzlz zzd;
    private long zzab;
    private int zzac;
    private boolean zzaf;
    private int zzai;
    private int zzaj;
    private int zzak;
    private long zzam;
    private long zzan;
    private int zzaq;
    private zzgf$zzl zzas;
    private long zzau;
    private long zzav;
    private int zzay;
    private boolean zzaz;
    private boolean zzbb;
    private zzgf$zzi zzbc;
    private long zzbg;
    private boolean zzbh;
    private boolean zzbj;
    private int zzbl;
    private zzgf$zzc zzbn;
    private int zzbo;
    private zzgf$zza zzbp;
    private zzgf$zzo zzbr;
    private long zzbs;
    private int zze;
    private int zzf;
    private int zzg;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private int zzs;
    private long zzw;
    private long zzx;
    private boolean zzz;
    private zzkm zzh = zzkg.zzcl();
    private zzkm zzi = zzkg.zzcl();
    private String zzo = "";
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";
    private String zzt = "";
    private String zzu = "";
    private String zzv = "";
    private String zzy = "";
    private String zzaa = "";
    private String zzad = "";
    private String zzae = "";
    private zzkm zzag = zzkg.zzcl();
    private String zzah = "";
    private String zzal = "";
    private String zzao = "";
    private String zzap = "";
    private String zzar = "";
    private zzkk zzat = zzkg.zzcj();
    private String zzaw = "";
    private String zzax = "";
    private String zzba = "";
    private String zzbd = "";
    private zzkm zzbe = zzkg.zzcl();
    private String zzbf = "";
    private String zzbi = "";
    private String zzbk = "";
    private String zzbm = "";
    private String zzbq = "";

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
    public static final class zza extends zzkg.zza implements zzlo {
        public final int zza() {
            return ((zzgf$zzk) this.zza).zza();
        }

        public final int zzb() {
            return ((zzgf$zzk) this.zza).zzb();
        }

        public final int zzc() {
            return ((zzgf$zzk) this.zza).zze();
        }

        public final int zzd() {
            return ((zzgf$zzk) this.zza).zzi();
        }

        public final long zze() {
            return ((zzgf$zzk) this.zza).zzn();
        }

        public final long zzf() {
            return ((zzgf$zzk) this.zza).zzr();
        }

        public final zzgf$zza zzg() {
            return ((zzgf$zzk) this.zza).zzv();
        }

        public final zzgf$zzf zza(int i) {
            return ((zzgf$zzk) this.zza).zza(i);
        }

        public final zza zza(Iterable iterable) {
            zzam();
            zzgf$zzk.zza((zzgf$zzk) this.zza, iterable);
            return this;
        }

        public final zza zzb(Iterable iterable) {
            zzam();
            zzgf$zzk.zzb((zzgf$zzk) this.zza, iterable);
            return this;
        }

        public final zza zzc(Iterable iterable) {
            zzam();
            zzgf$zzk.zzc((zzgf$zzk) this.zza, iterable);
            return this;
        }

        public final zza zzd(Iterable iterable) {
            zzam();
            zzgf$zzk.zzd((zzgf$zzk) this.zza, iterable);
            return this;
        }

        public final zza zze(Iterable iterable) {
            zzam();
            zzgf$zzk.zze((zzgf$zzk) this.zza, iterable);
            return this;
        }

        public final zza zza(zzgf$zzf.zza zzaVar) {
            zzam();
            zzgf$zzk.zza((zzgf$zzk) this.zza, (zzgf$zzf) ((zzkg) zzaVar.zzaj()));
            return this;
        }

        public final zza zza(zzgf$zzp.zza zzaVar) {
            zzam();
            zzgf$zzk.zza((zzgf$zzk) this.zza, (zzgf$zzp) ((zzkg) zzaVar.zzaj()));
            return this;
        }

        public final zza zza(zzgf$zzp zzgf_zzp) {
            zzam();
            zzgf$zzk.zza((zzgf$zzk) this.zza, zzgf_zzp);
            return this;
        }

        public final zza zzh() {
            zzam();
            zzgf$zzk.zzb((zzgf$zzk) this.zza);
            return this;
        }

        public final zza zzi() {
            zzam();
            zzgf$zzk.zzc((zzgf$zzk) this.zza);
            return this;
        }

        public final zza zzj() {
            zzam();
            zzgf$zzk.zzd((zzgf$zzk) this.zza);
            return this;
        }

        public final zza zzk() {
            zzam();
            zzgf$zzk.zze((zzgf$zzk) this.zza);
            return this;
        }

        public final zza zzl() {
            zzam();
            zzgf$zzk.zzf((zzgf$zzk) this.zza);
            return this;
        }

        public final zza zzm() {
            zzam();
            zzgf$zzk.zzg((zzgf$zzk) this.zza);
            return this;
        }

        public final zza zzn() {
            zzam();
            zzgf$zzk.zzh((zzgf$zzk) this.zza);
            return this;
        }

        public final zza zzo() {
            zzam();
            zzgf$zzk.zzi((zzgf$zzk) this.zza);
            return this;
        }

        public final zza zzp() {
            zzam();
            zzgf$zzk.zzj((zzgf$zzk) this.zza);
            return this;
        }

        public final zza zzq() {
            zzam();
            zzgf$zzk.zzk((zzgf$zzk) this.zza);
            return this;
        }

        public final zza zzr() {
            zzam();
            zzgf$zzk.zzl((zzgf$zzk) this.zza);
            return this;
        }

        public final zza zzs() {
            zzam();
            zzgf$zzk.zzm((zzgf$zzk) this.zza);
            return this;
        }

        public final zza zzt() {
            zzam();
            zzgf$zzk.zzn((zzgf$zzk) this.zza);
            return this;
        }

        public final zza zzb(int i) {
            zzam();
            zzgf$zzk.zza((zzgf$zzk) this.zza, i);
            return this;
        }

        public final zza zzc(int i) {
            zzam();
            zzgf$zzk.zzb((zzgf$zzk) this.zza, i);
            return this;
        }

        public final zza zza(zzgf$zza zzgf_zza) {
            zzam();
            zzgf$zzk.zza((zzgf$zzk) this.zza, zzgf_zza);
            return this;
        }

        public final zza zzd(int i) {
            zzam();
            zzgf$zzk.zzc((zzgf$zzk) this.zza, i);
            return this;
        }

        public final zza zza(String str) {
            zzam();
            zzgf$zzk.zza((zzgf$zzk) this.zza, str);
            return this;
        }

        public final zza zzb(String str) {
            zzam();
            zzgf$zzk.zzb((zzgf$zzk) this.zza, str);
            return this;
        }

        public final zza zzc(String str) {
            zzam();
            zzgf$zzk.zzc((zzgf$zzk) this.zza, str);
            return this;
        }

        public final zza zzd(String str) {
            zzam();
            zzgf$zzk.zzd((zzgf$zzk) this.zza, str);
            return this;
        }

        public final zza zze(String str) {
            zzam();
            zzgf$zzk.zze((zzgf$zzk) this.zza, str);
            return this;
        }

        public final zza zze(int i) {
            zzam();
            zzgf$zzk.zzd((zzgf$zzk) this.zza, i);
            return this;
        }

        public final zza zza(zzgf$zzc zzgf_zzc) {
            zzam();
            zzgf$zzk.zza((zzgf$zzk) this.zza, zzgf_zzc);
            return this;
        }

        public final zza zza(long j) {
            zzam();
            zzgf$zzk.zza((zzgf$zzk) this.zza, j);
            return this;
        }

        public final zza zzf(int i) {
            zzam();
            zzgf$zzk.zze((zzgf$zzk) this.zza, i);
            return this;
        }

        public final zza zzb(long j) {
            zzam();
            zzgf$zzk.zzb((zzgf$zzk) this.zza, j);
            return this;
        }

        public final zza zzc(long j) {
            zzam();
            zzgf$zzk.zzc((zzgf$zzk) this.zza, j);
            return this;
        }

        public final zza zzf(String str) {
            zzam();
            zzgf$zzk.zzf((zzgf$zzk) this.zza, str);
            return this;
        }

        public final zza zzg(String str) {
            zzam();
            zzgf$zzk.zzg((zzgf$zzk) this.zza, str);
            return this;
        }

        public final zza zzh(String str) {
            zzam();
            zzgf$zzk.zzh((zzgf$zzk) this.zza, str);
            return this;
        }

        public final zza zzg(int i) {
            zzam();
            zzgf$zzk.zzf((zzgf$zzk) this.zza, i);
            return this;
        }

        public final zza zzd(long j) {
            zzam();
            zzgf$zzk.zzd((zzgf$zzk) this.zza, j);
            return this;
        }

        public final zza zzi(String str) {
            zzam();
            zzgf$zzk.zzi((zzgf$zzk) this.zza, str);
            return this;
        }

        public final zza zzj(String str) {
            zzam();
            zzgf$zzk.zzj((zzgf$zzk) this.zza, str);
            return this;
        }

        public final zza zze(long j) {
            zzam();
            zzgf$zzk.zze((zzgf$zzk) this.zza, j);
            return this;
        }

        public final zza zza(boolean z) {
            zzam();
            zzgf$zzk.zza((zzgf$zzk) this.zza, z);
            return this;
        }

        public final zza zzf(long j) {
            zzam();
            zzgf$zzk.zzf((zzgf$zzk) this.zza, j);
            return this;
        }

        public final zza zzk(String str) {
            zzam();
            zzgf$zzk.zzk((zzgf$zzk) this.zza, str);
            return this;
        }

        public final zza zza(int i, zzgf$zzf.zza zzaVar) {
            zzam();
            zzgf$zzk.zza((zzgf$zzk) this.zza, i, (zzgf$zzf) ((zzkg) zzaVar.zzaj()));
            return this;
        }

        public final zza zza(int i, zzgf$zzf zzgf_zzf) {
            zzam();
            zzgf$zzk.zza((zzgf$zzk) this.zza, i, zzgf_zzf);
            return this;
        }

        public final zza zzl(String str) {
            zzam();
            zzgf$zzk.zzl((zzgf$zzk) this.zza, str);
            return this;
        }

        public final zza zzm(String str) {
            zzam();
            zzgf$zzk.zzm((zzgf$zzk) this.zza, str);
            return this;
        }

        public final zza zzg(long j) {
            zzam();
            zzgf$zzk.zzg((zzgf$zzk) this.zza, j);
            return this;
        }

        public final zza zzn(String str) {
            zzam();
            zzgf$zzk.zzn((zzgf$zzk) this.zza, str);
            return this;
        }

        public final zza zzb(boolean z) {
            zzam();
            zzgf$zzk.zzb((zzgf$zzk) this.zza, z);
            return this;
        }

        public final zza zzc(boolean z) {
            zzam();
            zzgf$zzk.zzc((zzgf$zzk) this.zza, z);
            return this;
        }

        public final zza zzo(String str) {
            zzam();
            zzgf$zzk.zzo((zzgf$zzk) this.zza, str);
            return this;
        }

        public final zza zzp(String str) {
            zzam();
            zzgf$zzk.zzp((zzgf$zzk) this.zza, str);
            return this;
        }

        public final zza zza(zzgf$zzl.zzb zzbVar) {
            zzam();
            zzgf$zzk.zza((zzgf$zzk) this.zza, (zzgf$zzl) ((zzkg) zzbVar.zzaj()));
            return this;
        }

        public final zza zzh(long j) {
            zzam();
            zzgf$zzk.zzh((zzgf$zzk) this.zza, j);
            return this;
        }

        public final zza zzi(long j) {
            zzam();
            zzgf$zzk.zzi((zzgf$zzk) this.zza, j);
            return this;
        }

        public final zza zzh(int i) {
            zzam();
            zzgf$zzk.zzg((zzgf$zzk) this.zza, 1);
            return this;
        }

        public final zza zzq(String str) {
            zzam();
            zzgf$zzk.zzq((zzgf$zzk) this.zza, str);
            return this;
        }

        public final zza zzi(int i) {
            zzam();
            zzgf$zzk.zzh((zzgf$zzk) this.zza, i);
            return this;
        }

        public final zza zzd(boolean z) {
            zzam();
            zzgf$zzk.zzd((zzgf$zzk) this.zza, z);
            return this;
        }

        public final zza zzr(String str) {
            zzam();
            zzgf$zzk.zzr((zzgf$zzk) this.zza, str);
            return this;
        }

        public final zza zza(zzgf$zzo zzgf_zzo) {
            zzam();
            zzgf$zzk.zza((zzgf$zzk) this.zza, zzgf_zzo);
            return this;
        }

        public final zza zzj(long j) {
            zzam();
            zzgf$zzk.zzj((zzgf$zzk) this.zza, j);
            return this;
        }

        public final zza zzk(long j) {
            zzam();
            zzgf$zzk.zzk((zzgf$zzk) this.zza, j);
            return this;
        }

        public final zza zzj(int i) {
            zzam();
            zzgf$zzk.zzi((zzgf$zzk) this.zza, i);
            return this;
        }

        public final zza zzl(long j) {
            zzam();
            zzgf$zzk.zzl((zzgf$zzk) this.zza, j);
            return this;
        }

        public final zza zzm(long j) {
            zzam();
            zzgf$zzk.zzm((zzgf$zzk) this.zza, j);
            return this;
        }

        public final zza zza(int i, zzgf$zzp zzgf_zzp) {
            zzam();
            zzgf$zzk.zza((zzgf$zzk) this.zza, i, zzgf_zzp);
            return this;
        }

        public final zza zzs(String str) {
            zzam();
            zzgf$zzk.zzs((zzgf$zzk) this.zza, str);
            return this;
        }

        public final zzgf$zzp zzk(int i) {
            return ((zzgf$zzk) this.zza).zzb(i);
        }

        public final String zzu() {
            return ((zzgf$zzk) this.zza).zzab();
        }

        public final String zzv() {
            return ((zzgf$zzk) this.zza).zzac();
        }

        public final String zzw() {
            return ((zzgf$zzk) this.zza).zzaf();
        }

        public final String zzx() {
            return ((zzgf$zzk) this.zza).zzah();
        }

        public final String zzy() {
            return ((zzgf$zzk) this.zza).i_();
        }

        public final String zzz() {
            return ((zzgf$zzk) this.zza).zzan();
        }

        public final String zzaa() {
            return ((zzgf$zzk) this.zza).zzap();
        }

        public final List zzab() {
            return Collections.unmodifiableList(((zzgf$zzk) this.zza).zzat());
        }

        public final List zzac() {
            return Collections.unmodifiableList(((zzgf$zzk) this.zza).zzau());
        }

        private zza() {
            super(zzgf$zzk.zzc);
        }

        public final boolean zzad() {
            return ((zzgf$zzk) this.zza).zzaw();
        }

        public final boolean zzae() {
            return ((zzgf$zzk) this.zza).zzax();
        }

        public final boolean zzaf() {
            return ((zzgf$zzk) this.zza).zzaz();
        }
    }

    public final int zza() {
        return this.zzbl;
    }

    public final int zzb() {
        return this.zzai;
    }

    public final int zzc() {
        return this.zzac;
    }

    public final int zzd() {
        return this.zzbo;
    }

    public final int zze() {
        return this.zzh.size();
    }

    public final int zzf() {
        return this.zzg;
    }

    public final int zzg() {
        return this.zzaq;
    }

    public final int zzh() {
        return this.zzs;
    }

    public final int zzi() {
        return this.zzi.size();
    }

    public final long zzj() {
        return this.zzbs;
    }

    public final long zzk() {
        return this.zzam;
    }

    public final long zzl() {
        return this.zzab;
    }

    public final long zzm() {
        return this.zzau;
    }

    public final long zzn() {
        return this.zzl;
    }

    public final long zzo() {
        return this.zzw;
    }

    public final long zzp() {
        return this.zzn;
    }

    public final long zzq() {
        return this.zzm;
    }

    public final long zzr() {
        return this.zzk;
    }

    public final long zzs() {
        return this.zzbg;
    }

    public final long zzt() {
        return this.zzj;
    }

    public final long zzu() {
        return this.zzx;
    }

    public final zzgf$zza zzv() {
        zzgf$zza zzgf_zza = this.zzbp;
        return zzgf_zza == null ? zzgf$zza.zze() : zzgf_zza;
    }

    public final zzgf$zzc zzw() {
        zzgf$zzc zzgf_zzc = this.zzbn;
        return zzgf_zzc == null ? zzgf$zzc.zzc() : zzgf_zzc;
    }

    public final zzgf$zzf zza(int i) {
        return (zzgf$zzf) this.zzh.get(i);
    }

    public static zza zzx() {
        return (zza) zzc.zzcg();
    }

    public static zza zza(zzgf$zzk zzgf_zzk) {
        return (zza) zzc.zza((zzkg) zzgf_zzk);
    }

    public final zzgf$zzo zzz() {
        zzgf$zzo zzgf_zzo = this.zzbr;
        return zzgf_zzo == null ? zzgf$zzo.zzf() : zzgf_zzo;
    }

    public final zzgf$zzp zzb(int i) {
        return (zzgf$zzp) this.zzi.get(i);
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzgi.zza[i - 1]) {
            case 1:
                return new zzgf$zzk();
            case 2:
                return new zza();
            case 3:
                return zzkg.zza(zzc, "\u0004A\u0000\u0002\u0001RA\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5᠌(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.Cဂ/Dဇ0Gဈ1Hဇ2Iဈ3Jင4Kဈ5Lဉ6Mင7Oဉ8Pဈ9Qဉ:Rဂ;", new Object[]{"zze", "zzf", "zzg", "zzh", zzgf$zzf.class, "zzi", zzgf$zzp.class, "zzj", "zzk", "zzl", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzm", "zzaf", "zzag", zzgf$zzd.class, "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas", "zzat", "zzau", "zzav", "zzaw", "zzax", "zzay", zzgh.zzb(), "zzaz", "zzba", "zzbb", "zzbc", "zzbd", "zzbe", "zzbf", "zzbg", "zzbh", "zzbi", "zzbj", "zzbk", "zzbl", "zzbm", "zzbn", "zzbo", "zzbp", "zzbq", "zzbr", "zzbs"});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzgf$zzk.class) {
                        try {
                            zzcVar = zzd;
                            if (zzcVar == null) {
                                zzcVar = new zzkg.zzc(zzc);
                                zzd = zzcVar;
                            }
                        } finally {
                        }
                        break;
                    }
                }
                return zzcVar;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }

    public final String zzaa() {
        return this.zzar;
    }

    public final String zzab() {
        return this.zzu;
    }

    public final String zzac() {
        return this.zzaa;
    }

    public final String zzad() {
        return this.zzt;
    }

    public final String zzae() {
        return this.zzv;
    }

    public final String zzaf() {
        return this.zzbi;
    }

    public final String zzag() {
        return this.zzax;
    }

    public final String zzah() {
        return this.zzbk;
    }

    public final String zzai() {
        return this.zzq;
    }

    public final String zzaj() {
        return this.zzao;
    }

    public final String zzak() {
        return this.zzah;
    }

    public final String i_() {
        return this.zzae;
    }

    public final String zzam() {
        return this.zzad;
    }

    public final String zzan() {
        return this.zzp;
    }

    public final String zzao() {
        return this.zzo;
    }

    public final String zzap() {
        return this.zzy;
    }

    public final String zzaq() {
        return this.zzbd;
    }

    public final String zzar() {
        return this.zzr;
    }

    public final List zzas() {
        return this.zzag;
    }

    public final List zzat() {
        return this.zzh;
    }

    public final List zzau() {
        return this.zzi;
    }

    static /* synthetic */ void zza(zzgf$zzk zzgf_zzk, Iterable iterable) {
        zzkm zzkmVar = zzgf_zzk.zzag;
        if (!zzkmVar.zzc()) {
            zzgf_zzk.zzag = zzkg.zza(zzkmVar);
        }
        zzio.zza(iterable, zzgf_zzk.zzag);
    }

    static /* synthetic */ void zzb(zzgf$zzk zzgf_zzk, Iterable iterable) {
        zzgf_zzk.zzcr();
        zzio.zza(iterable, zzgf_zzk.zzh);
    }

    static /* synthetic */ void zzc(zzgf$zzk zzgf_zzk, Iterable iterable) {
        zzkk zzkkVar = zzgf_zzk.zzat;
        if (!zzkkVar.zzc()) {
            zzgf_zzk.zzat = zzkkVar.zza(zzkkVar.size() << 1);
        }
        zzio.zza(iterable, zzgf_zzk.zzat);
    }

    static /* synthetic */ void zzd(zzgf$zzk zzgf_zzk, Iterable iterable) {
        zzkm zzkmVar = zzgf_zzk.zzbe;
        if (!zzkmVar.zzc()) {
            zzgf_zzk.zzbe = zzkg.zza(zzkmVar);
        }
        zzio.zza(iterable, zzgf_zzk.zzbe);
    }

    static /* synthetic */ void zze(zzgf$zzk zzgf_zzk, Iterable iterable) {
        zzgf_zzk.zzcs();
        zzio.zza(iterable, zzgf_zzk.zzi);
    }

    static /* synthetic */ void zza(zzgf$zzk zzgf_zzk, zzgf$zzf zzgf_zzf) {
        zzgf_zzf.getClass();
        zzgf_zzk.zzcr();
        zzgf_zzk.zzh.add(zzgf_zzf);
    }

    static /* synthetic */ void zza(zzgf$zzk zzgf_zzk, zzgf$zzp zzgf_zzp) {
        zzgf_zzp.getClass();
        zzgf_zzk.zzcs();
        zzgf_zzk.zzi.add(zzgf_zzp);
    }

    static /* synthetic */ void zzb(zzgf$zzk zzgf_zzk) {
        zzgf_zzk.zze &= -262145;
        zzgf_zzk.zzaa = zzc.zzaa;
    }

    static /* synthetic */ void zzc(zzgf$zzk zzgf_zzk) {
        zzgf_zzk.zzag = zzkg.zzcl();
    }

    static /* synthetic */ void zzd(zzgf$zzk zzgf_zzk) {
        zzgf_zzk.zze &= -257;
        zzgf_zzk.zzq = zzc.zzq;
    }

    static /* synthetic */ void zze(zzgf$zzk zzgf_zzk) {
        zzgf_zzk.zze &= ConnectionsManager.DEFAULT_DATACENTER_ID;
        zzgf_zzk.zzao = zzc.zzao;
    }

    static /* synthetic */ void zzf(zzgf$zzk zzgf_zzk) {
        zzgf_zzk.zzh = zzkg.zzcl();
    }

    static /* synthetic */ void zzg(zzgf$zzk zzgf_zzk) {
        zzgf_zzk.zze &= -2097153;
        zzgf_zzk.zzad = zzc.zzad;
    }

    static /* synthetic */ void zzh(zzgf$zzk zzgf_zzk) {
        zzgf_zzk.zze &= -131073;
        zzgf_zzk.zzz = false;
    }

    static /* synthetic */ void zzi(zzgf$zzk zzgf_zzk) {
        zzgf_zzk.zze &= -33;
        zzgf_zzk.zzn = 0L;
    }

    static /* synthetic */ void zzj(zzgf$zzk zzgf_zzk) {
        zzgf_zzk.zze &= -17;
        zzgf_zzk.zzm = 0L;
    }

    static /* synthetic */ void zzk(zzgf$zzk zzgf_zzk) {
        zzgf_zzk.zze &= -65537;
        zzgf_zzk.zzy = zzc.zzy;
    }

    static /* synthetic */ void zzl(zzgf$zzk zzgf_zzk) {
        zzgf_zzk.zzf &= -8193;
        zzgf_zzk.zzbd = zzc.zzbd;
    }

    static /* synthetic */ void zzm(zzgf$zzk zzgf_zzk) {
        zzgf_zzk.zze &= -268435457;
        zzgf_zzk.zzal = zzc.zzal;
    }

    static /* synthetic */ void zzn(zzgf$zzk zzgf_zzk) {
        zzgf_zzk.zze &= -3;
        zzgf_zzk.zzj = 0L;
    }

    static /* synthetic */ void zza(zzgf$zzk zzgf_zzk, int i) {
        zzgf_zzk.zzcr();
        zzgf_zzk.zzh.remove(i);
    }

    static /* synthetic */ void zzb(zzgf$zzk zzgf_zzk, int i) {
        zzgf_zzk.zzcs();
        zzgf_zzk.zzi.remove(i);
    }

    static /* synthetic */ void zza(zzgf$zzk zzgf_zzk, zzgf$zza zzgf_zza) {
        zzgf_zza.getClass();
        zzgf_zzk.zzbp = zzgf_zza;
        zzgf_zzk.zzf |= 16777216;
    }

    static /* synthetic */ void zzc(zzgf$zzk zzgf_zzk, int i) {
        zzgf_zzk.zzf |= 1048576;
        zzgf_zzk.zzbl = i;
    }

    static /* synthetic */ void zza(zzgf$zzk zzgf_zzk, String str) {
        str.getClass();
        zzgf_zzk.zzf |= 4;
        zzgf_zzk.zzar = str;
    }

    static /* synthetic */ void zzb(zzgf$zzk zzgf_zzk, String str) {
        str.getClass();
        zzgf_zzk.zze |= 4096;
        zzgf_zzk.zzu = str;
    }

    static /* synthetic */ void zzc(zzgf$zzk zzgf_zzk, String str) {
        str.getClass();
        zzgf_zzk.zze |= 262144;
        zzgf_zzk.zzaa = str;
    }

    static /* synthetic */ void zzd(zzgf$zzk zzgf_zzk, String str) {
        str.getClass();
        zzgf_zzk.zze |= 2048;
        zzgf_zzk.zzt = str;
    }

    static /* synthetic */ void zze(zzgf$zzk zzgf_zzk, String str) {
        str.getClass();
        zzgf_zzk.zze |= 8192;
        zzgf_zzk.zzv = str;
    }

    static /* synthetic */ void zzd(zzgf$zzk zzgf_zzk, int i) {
        zzgf_zzk.zze |= 33554432;
        zzgf_zzk.zzai = i;
    }

    static /* synthetic */ void zza(zzgf$zzk zzgf_zzk, zzgf$zzc zzgf_zzc) {
        zzgf_zzc.getClass();
        zzgf_zzk.zzbn = zzgf_zzc;
        zzgf_zzk.zzf |= TLObject.FLAG_22;
    }

    static /* synthetic */ void zza(zzgf$zzk zzgf_zzk, long j) {
        zzgf_zzk.zzf |= TLObject.FLAG_27;
        zzgf_zzk.zzbs = j;
    }

    static /* synthetic */ void zze(zzgf$zzk zzgf_zzk, int i) {
        zzgf_zzk.zze |= 1048576;
        zzgf_zzk.zzac = i;
    }

    static /* synthetic */ void zzb(zzgf$zzk zzgf_zzk, long j) {
        zzgf_zzk.zzf |= 32;
        zzgf_zzk.zzav = j;
    }

    static /* synthetic */ void zzc(zzgf$zzk zzgf_zzk, long j) {
        zzgf_zzk.zze |= TLObject.FLAG_29;
        zzgf_zzk.zzam = j;
    }

    static /* synthetic */ void zzf(zzgf$zzk zzgf_zzk, String str) {
        str.getClass();
        zzgf_zzk.zzf |= 131072;
        zzgf_zzk.zzbi = str;
    }

    static /* synthetic */ void zzg(zzgf$zzk zzgf_zzk, String str) {
        str.getClass();
        zzgf_zzk.zzf |= 128;
        zzgf_zzk.zzax = str;
    }

    static /* synthetic */ void zzh(zzgf$zzk zzgf_zzk, String str) {
        str.getClass();
        zzgf_zzk.zzf |= TLObject.FLAG_19;
        zzgf_zzk.zzbk = str;
    }

    static /* synthetic */ void zzf(zzgf$zzk zzgf_zzk, int i) {
        zzgf_zzk.zzf |= TLObject.FLAG_23;
        zzgf_zzk.zzbo = i;
    }

    static /* synthetic */ void zzd(zzgf$zzk zzgf_zzk, long j) {
        zzgf_zzk.zze |= TLObject.FLAG_19;
        zzgf_zzk.zzab = j;
    }

    static /* synthetic */ void zzi(zzgf$zzk zzgf_zzk, String str) {
        str.getClass();
        zzgf_zzk.zze |= 256;
        zzgf_zzk.zzq = str;
    }

    static /* synthetic */ void zzj(zzgf$zzk zzgf_zzk, String str) {
        str.getClass();
        zzgf_zzk.zze |= Integer.MIN_VALUE;
        zzgf_zzk.zzao = str;
    }

    static /* synthetic */ void zze(zzgf$zzk zzgf_zzk, long j) {
        zzgf_zzk.zzf |= 16;
        zzgf_zzk.zzau = j;
    }

    static /* synthetic */ void zza(zzgf$zzk zzgf_zzk, boolean z) {
        zzgf_zzk.zzf |= 65536;
        zzgf_zzk.zzbh = z;
    }

    static /* synthetic */ void zzf(zzgf$zzk zzgf_zzk, long j) {
        zzgf_zzk.zze |= 8;
        zzgf_zzk.zzl = j;
    }

    static /* synthetic */ void zzk(zzgf$zzk zzgf_zzk, String str) {
        str.getClass();
        zzgf_zzk.zzf |= 16384;
        zzgf_zzk.zzbf = str;
    }

    static /* synthetic */ void zza(zzgf$zzk zzgf_zzk, int i, zzgf$zzf zzgf_zzf) {
        zzgf_zzf.getClass();
        zzgf_zzk.zzcr();
        zzgf_zzk.zzh.set(i, zzgf_zzf);
    }

    static /* synthetic */ void zzl(zzgf$zzk zzgf_zzk, String str) {
        str.getClass();
        zzgf_zzk.zze |= 16777216;
        zzgf_zzk.zzah = str;
    }

    static /* synthetic */ void zzm(zzgf$zzk zzgf_zzk, String str) {
        str.getClass();
        zzgf_zzk.zze |= TLObject.FLAG_22;
        zzgf_zzk.zzae = str;
    }

    static /* synthetic */ void zzg(zzgf$zzk zzgf_zzk, long j) {
        zzgf_zzk.zze |= 16384;
        zzgf_zzk.zzw = j;
    }

    static /* synthetic */ void zzn(zzgf$zzk zzgf_zzk, String str) {
        str.getClass();
        zzgf_zzk.zze |= TLObject.FLAG_21;
        zzgf_zzk.zzad = str;
    }

    static /* synthetic */ void zzb(zzgf$zzk zzgf_zzk, boolean z) {
        zzgf_zzk.zzf |= 262144;
        zzgf_zzk.zzbj = z;
    }

    static /* synthetic */ void zzc(zzgf$zzk zzgf_zzk, boolean z) {
        zzgf_zzk.zze |= 131072;
        zzgf_zzk.zzz = z;
    }

    static /* synthetic */ void zzo(zzgf$zzk zzgf_zzk, String str) {
        str.getClass();
        zzgf_zzk.zze |= 128;
        zzgf_zzk.zzp = str;
    }

    static /* synthetic */ void zzp(zzgf$zzk zzgf_zzk, String str) {
        str.getClass();
        zzgf_zzk.zze |= 64;
        zzgf_zzk.zzo = str;
    }

    static /* synthetic */ void zza(zzgf$zzk zzgf_zzk, zzgf$zzl zzgf_zzl) {
        zzgf_zzl.getClass();
        zzgf_zzk.zzas = zzgf_zzl;
        zzgf_zzk.zzf |= 8;
    }

    static /* synthetic */ void zzh(zzgf$zzk zzgf_zzk, long j) {
        zzgf_zzk.zze |= 32;
        zzgf_zzk.zzn = j;
    }

    static /* synthetic */ void zzi(zzgf$zzk zzgf_zzk, long j) {
        zzgf_zzk.zze |= 16;
        zzgf_zzk.zzm = j;
    }

    static /* synthetic */ void zzg(zzgf$zzk zzgf_zzk, int i) {
        zzgf_zzk.zze |= 1;
        zzgf_zzk.zzg = 1;
    }

    static /* synthetic */ void zzq(zzgf$zzk zzgf_zzk, String str) {
        str.getClass();
        zzgf_zzk.zze |= 65536;
        zzgf_zzk.zzy = str;
    }

    static /* synthetic */ void zzh(zzgf$zzk zzgf_zzk, int i) {
        zzgf_zzk.zzf |= 2;
        zzgf_zzk.zzaq = i;
    }

    static /* synthetic */ void zzd(zzgf$zzk zzgf_zzk, boolean z) {
        zzgf_zzk.zze |= TLObject.FLAG_23;
        zzgf_zzk.zzaf = z;
    }

    static /* synthetic */ void zzr(zzgf$zzk zzgf_zzk, String str) {
        str.getClass();
        zzgf_zzk.zzf |= 8192;
        zzgf_zzk.zzbd = str;
    }

    static /* synthetic */ void zza(zzgf$zzk zzgf_zzk, zzgf$zzo zzgf_zzo) {
        zzgf_zzo.getClass();
        zzgf_zzk.zzbr = zzgf_zzo;
        zzgf_zzk.zzf |= 67108864;
    }

    static /* synthetic */ void zzj(zzgf$zzk zzgf_zzk, long j) {
        zzgf_zzk.zze |= 4;
        zzgf_zzk.zzk = j;
    }

    static /* synthetic */ void zzk(zzgf$zzk zzgf_zzk, long j) {
        zzgf_zzk.zzf |= 32768;
        zzgf_zzk.zzbg = j;
    }

    static /* synthetic */ void zzi(zzgf$zzk zzgf_zzk, int i) {
        zzgf_zzk.zze |= 1024;
        zzgf_zzk.zzs = i;
    }

    static /* synthetic */ void zzl(zzgf$zzk zzgf_zzk, long j) {
        zzgf_zzk.zze |= 2;
        zzgf_zzk.zzj = j;
    }

    static /* synthetic */ void zzm(zzgf$zzk zzgf_zzk, long j) {
        zzgf_zzk.zze |= 32768;
        zzgf_zzk.zzx = j;
    }

    static /* synthetic */ void zza(zzgf$zzk zzgf_zzk, int i, zzgf$zzp zzgf_zzp) {
        zzgf_zzp.getClass();
        zzgf_zzk.zzcs();
        zzgf_zzk.zzi.set(i, zzgf_zzp);
    }

    static /* synthetic */ void zzs(zzgf$zzk zzgf_zzk, String str) {
        str.getClass();
        zzgf_zzk.zze |= 512;
        zzgf_zzk.zzr = str;
    }

    static {
        zzgf$zzk zzgf_zzk = new zzgf$zzk();
        zzc = zzgf_zzk;
        zzkg.zza(zzgf$zzk.class, zzgf_zzk);
    }

    private zzgf$zzk() {
    }

    private final void zzcr() {
        zzkm zzkmVar = this.zzh;
        if (zzkmVar.zzc()) {
            return;
        }
        this.zzh = zzkg.zza(zzkmVar);
    }

    private final void zzcs() {
        zzkm zzkmVar = this.zzi;
        if (zzkmVar.zzc()) {
            return;
        }
        this.zzi = zzkg.zza(zzkmVar);
    }

    public final boolean zzav() {
        return this.zzbh;
    }

    public final boolean zzaw() {
        return this.zzbj;
    }

    public final boolean zzax() {
        return this.zzz;
    }

    public final boolean zzay() {
        return this.zzaf;
    }

    public final boolean zzaz() {
        return (this.zzf & 16777216) != 0;
    }

    public final boolean zzba() {
        return (this.zze & 33554432) != 0;
    }

    public final boolean zzbb() {
        return (this.zzf & TLObject.FLAG_22) != 0;
    }

    public final boolean zzbc() {
        return (this.zzf & TLObject.FLAG_27) != 0;
    }

    public final boolean zzbd() {
        return (this.zze & 1048576) != 0;
    }

    public final boolean zzbe() {
        return (this.zze & TLObject.FLAG_29) != 0;
    }

    public final boolean zzbf() {
        return (this.zzf & 131072) != 0;
    }

    public final boolean zzbg() {
        return (this.zzf & 128) != 0;
    }

    public final boolean zzbh() {
        return (this.zzf & TLObject.FLAG_19) != 0;
    }

    public final boolean zzbi() {
        return (this.zzf & TLObject.FLAG_23) != 0;
    }

    public final boolean zzbj() {
        return (this.zze & TLObject.FLAG_19) != 0;
    }

    public final boolean zzbk() {
        return (this.zze & Integer.MIN_VALUE) != 0;
    }

    public final boolean zzbl() {
        return (this.zzf & 16) != 0;
    }

    public final boolean zzbm() {
        return (this.zze & 8) != 0;
    }

    public final boolean zzbn() {
        return (this.zze & 16384) != 0;
    }

    public final boolean zzbo() {
        return (this.zzf & 262144) != 0;
    }

    public final boolean zzbp() {
        return (this.zze & 131072) != 0;
    }

    public final boolean zzbq() {
        return (this.zze & 32) != 0;
    }

    public final boolean zzbr() {
        return (this.zze & 16) != 0;
    }

    public final boolean zzbs() {
        return (this.zze & 1) != 0;
    }

    public final boolean zzbt() {
        return (this.zzf & 2) != 0;
    }

    public final boolean zzbu() {
        return (this.zze & TLObject.FLAG_23) != 0;
    }

    public final boolean zzbv() {
        return (this.zzf & 8192) != 0;
    }

    public final boolean zzbw() {
        return (this.zzf & 67108864) != 0;
    }

    public final boolean zzbx() {
        return (this.zze & 4) != 0;
    }

    public final boolean zzby() {
        return (this.zzf & 32768) != 0;
    }

    public final boolean zzbz() {
        return (this.zze & 1024) != 0;
    }

    public final boolean zzca() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzcb() {
        return (this.zze & 32768) != 0;
    }
}

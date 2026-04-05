package com.google.android.gms.cast.internal;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.internal.cast.zzed;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cast@@21.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzau {
    public static final Object zza = new Object();
    protected final Logger zzb;
    zzas zze;
    Runnable zzf;
    private final long zzg;
    private final String zzh;
    private final Clock zzj = DefaultClock.getInstance();
    long zzc = -1;
    long zzd = 0;
    private final Handler zzi = new zzed(Looper.getMainLooper());

    public zzau(long j, String str) {
        this.zzg = j;
        this.zzh = str;
        this.zzb = new Logger("RequestTracker", str);
    }

    public static /* synthetic */ void zza(zzau zzauVar) {
        synchronized (zza) {
            try {
                if (zzauVar.zzf()) {
                    zzauVar.zzh(15, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0049, code lost:
    
        throw r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002a, code lost:
    
        r12 = move-exception;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzg(int r12, java.lang.Object r13, java.lang.String r14) {
        /*
            r11 = this;
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            com.google.android.gms.cast.internal.Logger r1 = r11.zzb
            r1.d(r14, r0)
            java.lang.Object r14 = com.google.android.gms.cast.internal.zzau.zza
            monitor-enter(r14)
            com.google.android.gms.cast.internal.zzas r0 = r11.zze     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L2c
            com.google.android.gms.common.util.Clock r0 = r11.zzj     // Catch: java.lang.Throwable -> L2a
            long r9 = r0.currentTimeMillis()     // Catch: java.lang.Throwable -> L2a
            com.google.android.gms.cast.internal.zzas r0 = r11.zze     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r0 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r0)     // Catch: java.lang.Throwable -> L2a
            r1 = r0
            com.google.android.gms.cast.internal.zzas r1 = (com.google.android.gms.cast.internal.zzas) r1     // Catch: java.lang.Throwable -> L2a
            java.lang.String r2 = r11.zzh     // Catch: java.lang.Throwable -> L2a
            long r3 = r11.zzc     // Catch: java.lang.Throwable -> L2a
            long r7 = r11.zzd     // Catch: java.lang.Throwable -> L2a
            r5 = r12
            r6 = r13
            r1.zza(r2, r3, r5, r6, r7, r9)     // Catch: java.lang.Throwable -> L2a
            goto L2c
        L2a:
            r12 = move-exception
            goto L48
        L2c:
            r12 = -1
            r11.zzc = r12     // Catch: java.lang.Throwable -> L2a
            r12 = 0
            r11.zze = r12     // Catch: java.lang.Throwable -> L2a
            monitor-enter(r14)     // Catch: java.lang.Throwable -> L2a
            java.lang.Runnable r13 = r11.zzf     // Catch: java.lang.Throwable -> L3a
            if (r13 != 0) goto L3c
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L3a
            goto L44
        L3a:
            r12 = move-exception
            goto L46
        L3c:
            android.os.Handler r0 = r11.zzi     // Catch: java.lang.Throwable -> L3a
            r0.removeCallbacks(r13)     // Catch: java.lang.Throwable -> L3a
            r11.zzf = r12     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L3a
        L44:
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L2a
            return
        L46:
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L3a
            throw r12     // Catch: java.lang.Throwable -> L2a
        L48:
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L2a
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.cast.internal.zzau.zzg(int, java.lang.Object, java.lang.String):void");
    }

    private final boolean zzh(int i, Object obj) {
        synchronized (zza) {
            try {
                if (!zzf()) {
                    return false;
                }
                zzg(i, null, String.format(Locale.ROOT, "clearing request %d", Long.valueOf(this.zzc)));
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzb(long j, zzas zzasVar) {
        zzas zzasVar2;
        long j2;
        long j3;
        long jCurrentTimeMillis = this.zzj.currentTimeMillis();
        Object obj = zza;
        synchronized (obj) {
            zzasVar2 = this.zze;
            j2 = this.zzc;
            j3 = this.zzd;
            this.zzc = j;
            this.zze = zzasVar;
            this.zzd = jCurrentTimeMillis;
        }
        if (zzasVar2 != null) {
            zzasVar2.zzb(this.zzh, j2, j3, jCurrentTimeMillis);
        }
        synchronized (obj) {
            try {
                Runnable runnable = this.zzf;
                if (runnable != null) {
                    this.zzi.removeCallbacks(runnable);
                }
                Runnable runnable2 = new Runnable() { // from class: com.google.android.gms.cast.internal.zzat
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzau.zza(this.zza);
                    }
                };
                this.zzf = runnable2;
                this.zzi.postDelayed(runnable2, this.zzg);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zzc(int i) {
        return zzh(2002, null);
    }

    public final boolean zzd(long j, int i, Object obj) {
        synchronized (zza) {
            try {
                if (!zze(j)) {
                    return false;
                }
                zzg(i, obj, String.format(Locale.ROOT, "request %d completed", Long.valueOf(j)));
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zze(long j) {
        boolean z;
        synchronized (zza) {
            long j2 = this.zzc;
            z = false;
            if (j2 != -1 && j2 == j) {
                z = true;
            }
        }
        return z;
    }

    public final boolean zzf() {
        boolean z;
        synchronized (zza) {
            z = this.zzc != -1;
        }
        return z;
    }
}

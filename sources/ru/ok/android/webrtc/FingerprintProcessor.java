package ru.ok.android.webrtc;

import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes5.dex */
public class FingerprintProcessor {
    public boolean a = false;
    public final FingerprintChangedListener b;
    public long localFp;
    public long remoteFp;

    public interface FingerprintChangedListener {
        void onFingerprintChanged(long j);
    }

    public FingerprintProcessor(FingerprintChangedListener fingerprintChangedListener) {
        if (fingerprintChangedListener != null) {
            this.b = fingerprintChangedListener;
        } else {
            this.b = new FingerprintChangedListener() { // from class: ru.ok.android.webrtc.FingerprintProcessor$$ExternalSyntheticLambda0
                @Override // ru.ok.android.webrtc.FingerprintProcessor.FingerprintChangedListener
                public final void onFingerprintChanged(long j) {
                    FingerprintProcessor.a(j);
                }
            };
        }
    }

    public static /* synthetic */ void a(long j) {
    }

    public static long a(String str) {
        String str2 = null;
        for (String str3 : str.split("\n")) {
            if (str3.startsWith("a=fingerprint")) {
                String[] strArrSplit = str3.split(" ");
                if (strArrSplit.length == 2) {
                    str2 = strArrSplit[1];
                }
            }
        }
        if (str2 == null) {
            return -1L;
        }
        String[] strArrSplit2 = str2.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
        long j = 0;
        for (int iMin = Math.min(7, strArrSplit2.length - 1); iMin >= 0; iMin--) {
            j = (j << 8) | ((long) Integer.parseInt(strArrSplit2[iMin], 16));
        }
        return j;
    }
}

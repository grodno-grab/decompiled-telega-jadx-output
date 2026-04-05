package ru.ok.android.webrtc;

import android.util.DisplayMetrics;
import org.webrtc.Size;

/* JADX INFO: loaded from: classes5.dex */
public final class p implements Runnable {
    public final /* synthetic */ q a;

    public p(q qVar) {
        this.a = qVar;
    }

    public final void a() {
        q qVar = this.a;
        if (qVar.a == null) {
            return;
        }
        try {
            qVar.d.b();
            LocalMediaStreamAdapter localMediaStreamAdapter = qVar.d;
            DisplayMetrics displayMetrics = localMediaStreamAdapter.A;
            int i = displayMetrics.widthPixels;
            Size size = localMediaStreamAdapter.B;
            if (i != size.width || displayMetrics.heightPixels != size.height) {
                localMediaStreamAdapter.n.log("OKRTCLmsAdapter", "Screen size did change" + qVar.d.B.width + "x" + qVar.d.B.height + "->" + qVar.d.A.widthPixels + "x" + qVar.d.A.heightPixels);
                LocalMediaStreamAdapter localMediaStreamAdapter2 = qVar.d;
                Size size2 = localMediaStreamAdapter2.B;
                DisplayMetrics displayMetrics2 = localMediaStreamAdapter2.A;
                int i2 = displayMetrics2.widthPixels;
                size2.width = i2;
                int i3 = displayMetrics2.heightPixels;
                size2.height = i3;
                qVar.a.onScreenSizeChanged(i2, i3);
            }
        } catch (Throwable th) {
            qVar.d.n.reportException("OKRTCLmsAdapter", "Error on screen share size update", th);
        }
        qVar.d.a(qVar.a);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.d.g.execute(new Runnable() { // from class: ru.ok.android.webrtc.p$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a();
                }
            });
        } catch (Throwable th) {
            this.a.d.n.logException("OKRTCLmsAdapter", "Unexpected executor usage error", th);
        }
    }
}

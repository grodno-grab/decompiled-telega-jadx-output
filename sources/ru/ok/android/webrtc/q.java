package ru.ok.android.webrtc;

import android.os.Handler;
import android.os.Looper;
import ru.ok.android.webrtc.LocalMediaStreamSource;

/* JADX INFO: loaded from: classes5.dex */
public final class q {
    public LocalMediaStreamSource.OnScreenSizeChangedListener a;
    public final Handler b = new Handler(Looper.getMainLooper());
    public final p c = new p(this);
    public final /* synthetic */ LocalMediaStreamAdapter d;

    public q(LocalMediaStreamAdapter localMediaStreamAdapter) {
        this.d = localMediaStreamAdapter;
    }
}

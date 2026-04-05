package ru.ok.android.webrtc;

import android.content.Context;
import androidx.core.content.ContextCompat;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class LocalMediaPermissionProvider {
    public final Context a;
    public final RTCLog b;
    public volatile boolean c;
    public volatile boolean d;

    public LocalMediaPermissionProvider(Context context, RTCLog logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = context;
        this.b = logger;
        this.c = a("android.permission.RECORD_AUDIO");
        this.d = a("android.permission.CAMERA");
    }

    public final boolean a(String str) {
        return ContextCompat.checkSelfPermission(this.a, str) == 0;
    }

    public final boolean isCameraPermissionGranted() {
        return this.d;
    }

    public final boolean isMicrophonePermissionGranted() {
        return this.c;
    }

    public final boolean update() {
        boolean z;
        boolean zA = a("android.permission.RECORD_AUDIO");
        boolean zA2 = a("android.permission.CAMERA");
        this.b.log("LocalMediaPermissionProvider", "call permissions state updated, audio: " + this.c + "->" + zA + ", video: " + this.d + "->" + zA2);
        if (this.c != zA) {
            this.c = zA;
            z = true;
        } else {
            z = false;
        }
        if (this.d == zA2) {
            return z;
        }
        this.d = zA2;
        return true;
    }
}

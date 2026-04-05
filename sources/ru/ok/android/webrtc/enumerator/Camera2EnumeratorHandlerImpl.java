package ru.ok.android.webrtc.enumerator;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.Camera2Enumerator;
import org.webrtc.CameraEnumerator;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.enumerator.base.BaseCameraEnumeratorHandler;

/* JADX INFO: loaded from: classes5.dex */
public final class Camera2EnumeratorHandlerImpl extends BaseCameraEnumeratorHandler {
    public final Camera2Enumerator c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Camera2EnumeratorHandlerImpl(RTCLog log, Context context) {
        super(log);
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new Camera2Enumerator(context);
    }

    @Override // ru.ok.android.webrtc.enumerator.base.BaseCameraEnumeratorHandler
    public CameraEnumerator getEnumerator() {
        return this.c;
    }
}

package ru.ok.android.webrtc.enumerator;

import kotlin.jvm.internal.Intrinsics;
import org.webrtc.Camera1Enumerator;
import org.webrtc.CameraEnumerator;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.enumerator.base.BaseCameraEnumeratorHandler;

/* JADX INFO: loaded from: classes5.dex */
public final class Camera1EnumeratorHandlerImpl extends BaseCameraEnumeratorHandler {
    public final Camera1Enumerator c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Camera1EnumeratorHandlerImpl(RTCLog log, boolean z) {
        super(log);
        Intrinsics.checkNotNullParameter(log, "log");
        this.c = new Camera1Enumerator(z);
    }

    @Override // ru.ok.android.webrtc.enumerator.base.BaseCameraEnumeratorHandler
    public CameraEnumerator getEnumerator() {
        return this.c;
    }
}

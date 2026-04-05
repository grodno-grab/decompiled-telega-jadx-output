package ru.ok.android.webrtc.enumerator.base;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.CameraEnumerationAndroid;
import org.webrtc.CameraEnumerator;
import org.webrtc.CameraVideoCapturer;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.enumerator.camera.CameraInfo;
import ru.ok.android.webrtc.enumerator.camera.CameraParams;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseCameraEnumeratorHandler implements CameraEnumeratorHandler {
    public final RTCLog a;
    public final String b;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CameraParams.Facing.values().length];
            try {
                iArr[CameraParams.Facing.FRONT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraParams.Facing.BACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CameraParams.Facing.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public BaseCameraEnumeratorHandler(RTCLog log) {
        Intrinsics.checkNotNullParameter(log, "log");
        this.a = log;
        this.b = getClass().getSimpleName();
    }

    @Override // org.webrtc.CameraEnumerator
    public CameraVideoCapturer createCapturer(String cameraId, CameraVideoCapturer.CameraEventsHandler cameraEventsHandler, CameraVideoCapturer.CaptureFormatHelper captureFormatHelper, CameraVideoCapturer.CameraConfigurationProvider cameraConfigurationProvider) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        try {
            return getEnumerator().createCapturer(cameraId, cameraEventsHandler, captureFormatHelper, cameraConfigurationProvider);
        } catch (Exception e) {
            RTCLog rTCLog = this.a;
            String str = this.b;
            Intrinsics.checkNotNull(str);
            String message = e.getMessage();
            if (message == null) {
                message = "camera error";
            }
            rTCLog.reportException(str, message, e);
            return null;
        }
    }

    @Override // ru.ok.android.webrtc.enumerator.base.CameraEnumeratorHandler
    public List getCameraInfoList() {
        CameraInfo unknown;
        ArrayList arrayList = new ArrayList();
        for (String str : getDeviceNames()) {
            List<CameraEnumerationAndroid.CaptureFormat> supportedFormats = getEnumerator().getSupportedFormats(str);
            if (isFrontFacing(str)) {
                Intrinsics.checkNotNull(supportedFormats);
                unknown = new CameraInfo.Front(str, supportedFormats);
            } else if (isBackFacing(str)) {
                Intrinsics.checkNotNull(supportedFormats);
                unknown = new CameraInfo.Back(str, supportedFormats);
            } else {
                Intrinsics.checkNotNull(supportedFormats);
                unknown = new CameraInfo.Unknown(str, supportedFormats);
            }
            arrayList.add(unknown);
        }
        return arrayList;
    }

    @Override // org.webrtc.CameraEnumerator
    public String[] getDeviceNames() {
        String[] deviceNames = getEnumerator().getDeviceNames();
        Intrinsics.checkNotNullExpressionValue(deviceNames, "getDeviceNames(...)");
        return deviceNames;
    }

    public abstract CameraEnumerator getEnumerator();

    @Override // ru.ok.android.webrtc.enumerator.base.CameraEnumeratorHandler
    public CameraInfo getFirstCamera(CameraParams.Facing facing) {
        Intrinsics.checkNotNullParameter(facing, "facing");
        List cameraInfoList = getCameraInfoList();
        int i = WhenMappings.$EnumSwitchMapping$0[facing.ordinal()];
        Object obj = null;
        if (i == 1) {
            Iterator it = cameraInfoList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((CameraInfo) next) instanceof CameraInfo.Front) {
                    obj = next;
                    break;
                }
            }
            return (CameraInfo) obj;
        }
        if (i == 2) {
            Iterator it2 = cameraInfoList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (((CameraInfo) next2) instanceof CameraInfo.Back) {
                    obj = next2;
                    break;
                }
            }
            return (CameraInfo) obj;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        Iterator it3 = cameraInfoList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next3 = it3.next();
            if (((CameraInfo) next3) instanceof CameraInfo.Unknown) {
                obj = next3;
                break;
            }
        }
        return (CameraInfo) obj;
    }

    @Override // org.webrtc.CameraEnumerator
    public List getSupportedFormats(String cameraId) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        List<CameraEnumerationAndroid.CaptureFormat> supportedFormats = getEnumerator().getSupportedFormats(cameraId);
        Intrinsics.checkNotNullExpressionValue(supportedFormats, "getSupportedFormats(...)");
        return supportedFormats;
    }

    @Override // org.webrtc.CameraEnumerator
    public boolean isBackFacing(String cameraId) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        return getEnumerator().isBackFacing(cameraId);
    }

    @Override // org.webrtc.CameraEnumerator
    public boolean isFrontFacing(String cameraId) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        return getEnumerator().isFrontFacing(cameraId);
    }

    @Override // org.webrtc.CameraEnumerator
    public CameraVideoCapturer createCapturer(String cameraId, CameraVideoCapturer.CameraEventsHandler cameraEventsHandler, CameraVideoCapturer.CameraConfigurationProvider cameraConfigurationProvider) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        try {
            return getEnumerator().createCapturer(cameraId, cameraEventsHandler, cameraConfigurationProvider);
        } catch (Exception e) {
            RTCLog rTCLog = this.a;
            String str = this.b;
            Intrinsics.checkNotNull(str);
            String message = e.getMessage();
            if (message == null) {
                message = "camera error";
            }
            rTCLog.reportException(str, message, e);
            return null;
        }
    }
}

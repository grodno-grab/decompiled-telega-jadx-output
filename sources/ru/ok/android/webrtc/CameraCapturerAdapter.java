package ru.ok.android.webrtc;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import org.webrtc.CameraEnumerationAndroid;
import org.webrtc.CameraVideoCapturer;
import org.webrtc.VideoCapturer;
import ru.ok.android.webrtc.OKCameraCapturer;
import ru.ok.android.webrtc.enumerator.base.CameraEnumeratorHandler;
import ru.ok.android.webrtc.enumerator.camera.CameraInfo;
import ru.ok.android.webrtc.enumerator.camera.CameraParams;
import ru.ok.android.webrtc.utils.MiscHelper;

/* JADX INFO: loaded from: classes5.dex */
public class CameraCapturerAdapter {
    public final ArrayList a;
    public final ArrayList b;
    public final OKCameraCapturer c;
    public final CameraEnumeratorHandler d;
    public final RTCLog e;
    public final CopyOnWriteArraySet f;
    public final Object g;
    public volatile String h;
    public volatile boolean i;
    public volatile boolean j;
    public volatile boolean k;
    public int l;
    public int m;
    public int n;

    public interface EventListener {
        void onCameraCapturerStreamStarted();

        void onCameraCapturerSwitchDone(CameraCapturerAdapter cameraCapturerAdapter, boolean z);

        void onCaptureFormatChanged(CameraCapturerAdapter cameraCapturerAdapter, int i, int i2);
    }

    public CameraCapturerAdapter(OKCameraCapturer.Factory factory, CameraVideoCapturer cameraVideoCapturer, CameraEnumeratorHandler cameraEnumeratorHandler, List list, List list2, boolean z, RTCLog rTCLog) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.b = arrayList2;
        this.f = new CopyOnWriteArraySet();
        this.g = new Object();
        this.h = null;
        this.e = rTCLog;
        this.c = factory.create(cameraVideoCapturer);
        this.d = cameraEnumeratorHandler;
        arrayList.addAll(list);
        arrayList2.addAll(list2);
        this.i = z;
    }

    public void addEventListener(EventListener eventListener) {
        this.f.add(eventListener);
    }

    public void changeFormat(int i, int i2, int i3) {
        int iRound = i3 < 1000 ? i3 : Math.round(i3 / 1000.0f);
        if (iRound != i3) {
            String str = "Unexpected frame rate requested: " + i3 + ", truncated to " + iRound;
            this.e.reportException("CameraCapturerAdapter", str, new IllegalArgumentException(str));
        }
        this.e.log("CameraCapturerAdapter", "changeFormat, " + i + "x" + i2 + "@" + iRound);
        if (this.n == i && this.m == i2 && this.l == iRound) {
            return;
        }
        this.l = iRound;
        this.m = i2;
        this.n = i;
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((EventListener) it.next()).onCaptureFormatChanged(this, i, i2);
        }
        if (this.k) {
            this.e.log("CameraCapturerAdapter", "Camera is already started, just change capture format");
            this.c.instance.changeCaptureFormat(i, i2, iRound);
        }
    }

    public VideoCapturer getCapturer() {
        return this.c.instance;
    }

    public int getHeight() {
        return this.m;
    }

    public int getWidth() {
        return this.n;
    }

    public void handleCameraSwitchDone(String str, boolean z) {
        this.e.log("CameraCapturerAdapter", "onCameraSwitchDone, new camera: " + str + ", is front: " + z);
        synchronized (this.g) {
            this.h = str;
            this.i = z;
            this.j = false;
        }
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((EventListener) it.next()).onCameraCapturerSwitchDone(this, true);
        }
    }

    public boolean isFrontCamera() {
        return this.i;
    }

    public boolean isStarted() {
        return this.k;
    }

    public void release() {
        this.e.log("CameraCapturerAdapter", "release");
        this.f.clear();
        stop();
        this.c.instance.dispose();
    }

    public void start() {
        boolean z;
        ArrayList arrayList;
        synchronized (this.g) {
            try {
                z = this.i;
                arrayList = z ? this.a : this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.e.log("CameraCapturerAdapter", "select capture format for ".concat(z ? "front camera" : "back camera"));
        CameraEnumerationAndroid.CaptureFormat captureFormatSelectFormat = MiscHelper.selectFormat(arrayList, z);
        int iRound = Math.round(captureFormatSelectFormat.framerate.max / 1000.0f);
        int i = (iRound <= 0 || iRound > 60) ? 30 : iRound;
        this.e.log("CameraCapturerAdapter", "capture format selected, size: " + captureFormatSelectFormat.width + "x" + captureFormatSelectFormat.height + ", frame rate: " + iRound + ", actual frame rate: " + i);
        changeFormat(captureFormatSelectFormat.width, captureFormatSelectFormat.height, i);
        startImpl();
    }

    public void startImpl() {
        this.e.log("CameraCapturerAdapter", "start");
        if (this.k) {
            this.e.log("CameraCapturerAdapter", "Camera is already started");
            return;
        }
        if (this.n == 0 || this.m == 0 || this.l == 0) {
            this.e.log("CameraCapturerAdapter", "start camera capture invalid arguments: " + this.n + "x" + this.m + "@" + this.l);
        }
        try {
            this.c.instance.startCapture(this.n, this.m, this.l);
            this.k = true;
        } catch (RuntimeException e) {
            this.e.reportException("CameraCapturerAdapter", "Camera start was interrupted", e);
            Thread.currentThread().interrupt();
        }
    }

    public void stop() {
        this.e.log("CameraCapturerAdapter", "stop");
        if (!this.k) {
            this.e.log("CameraCapturerAdapter", "Camera is already stopped");
            return;
        }
        try {
            this.c.instance.stopCapture();
            this.k = false;
        } catch (InterruptedException e) {
            this.e.reportException("CameraCapturerAdapter", "Camera stop was interrupted", e);
            Thread.currentThread().interrupt();
        }
    }

    public void switchCamera(CameraParams cameraParams) {
        CameraInfo firstCamera;
        this.e.log("CameraCapturerAdapter", "switchCamera");
        if (!this.k) {
            this.e.log("CameraCapturerAdapter", "Camera is not started");
            return;
        }
        if (this.j) {
            synchronized (this.g) {
                try {
                    if (this.j) {
                        this.e.log("CameraCapturerAdapter", "Camera switch is pending");
                        return;
                    }
                    this.j = true;
                } finally {
                }
            }
        }
        if (cameraParams == null) {
            firstCamera = this.d.getFirstCamera(this.i ? CameraParams.Facing.BACK : CameraParams.Facing.FRONT);
        } else {
            firstCamera = this.d.getFirstCamera(cameraParams.getFacing());
        }
        if (firstCamera == null || Objects.equals(this.h, firstCamera.getCameraId())) {
            return;
        }
        final String cameraId = firstCamera.getCameraId();
        this.c.instance.switchCamera(new CameraVideoCapturer.CameraSwitchHandler() { // from class: ru.ok.android.webrtc.CameraCapturerAdapter.1
            @Override // org.webrtc.CameraVideoCapturer.CameraSwitchHandler
            public void onCameraSwitchDone(boolean z) {
                CameraCapturerAdapter.this.handleCameraSwitchDone(cameraId, z);
            }

            @Override // org.webrtc.CameraVideoCapturer.CameraSwitchHandler
            public void onCameraSwitchError(String str) {
                CameraCapturerAdapter cameraCapturerAdapter = CameraCapturerAdapter.this;
                cameraCapturerAdapter.e.reportException("CameraCapturerAdapter", "Error on camera switch", new IllegalStateException("onCameraSwitchError, " + str));
                synchronized (cameraCapturerAdapter.g) {
                    cameraCapturerAdapter.j = false;
                }
                Iterator it = cameraCapturerAdapter.f.iterator();
                while (it.hasNext()) {
                    ((EventListener) it.next()).onCameraCapturerSwitchDone(cameraCapturerAdapter, false);
                }
            }
        }, cameraId);
    }
}

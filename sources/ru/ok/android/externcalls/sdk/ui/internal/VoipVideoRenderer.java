package ru.ok.android.externcalls.sdk.ui.internal;

import android.view.Surface;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.RendererCommon;
import org.webrtc.VideoFrame;
import ru.ok.android.externcalls.sdk.ui.internal.VideoRendererInterface;
import ru.ok.android.webrtc.opengl.CallOpenGLRenderer;
import ru.ok.android.webrtc.opengl.CallVideoFrameDrawer;

/* JADX INFO: compiled from: VoipVideoRenderer.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class VoipVideoRenderer implements VideoRendererInterface {
    private final CallVideoFrameDrawer callVideoDrawer;
    private final CallVideoFrameDrawer.FrameListener drawerListener;
    private final CopyOnWriteArrayList listeners;

    public VoipVideoRenderer(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.callVideoDrawer = new CallVideoFrameDrawer(name);
        this.listeners = new CopyOnWriteArrayList();
        this.drawerListener = new CallVideoFrameDrawer.FrameListener() { // from class: ru.ok.android.externcalls.sdk.ui.internal.VoipVideoRenderer$$ExternalSyntheticLambda0
            @Override // ru.ok.android.webrtc.opengl.CallVideoFrameDrawer.FrameListener
            public final void onFrame(int i, int i2) {
                VoipVideoRenderer.drawerListener$lambda$1(this.f$0, i, i2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void drawerListener$lambda$1(VoipVideoRenderer this$0, int i, int i2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Iterator it = this$0.listeners.iterator();
        while (it.hasNext()) {
            ((VideoRendererInterface.FrameSizeListener) it.next()).onFrame(i, i2);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.ui.internal.VideoRendererInterface
    public void init(CallOpenGLRenderer renderer, RendererCommon.GlDrawer drawer) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(drawer, "drawer");
        this.callVideoDrawer.init(renderer, drawer);
        this.callVideoDrawer.addFrameListener(this.drawerListener);
    }

    @Override // ru.ok.android.externcalls.sdk.ui.internal.VideoRendererInterface
    public void addFrameSizeListener(VideoRendererInterface.FrameSizeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.add(listener);
    }

    @Override // ru.ok.android.externcalls.sdk.ui.internal.VideoRendererInterface
    public void removeFrameSizeListener(VideoRendererInterface.FrameSizeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.remove(listener);
    }

    @Override // ru.ok.android.externcalls.sdk.ui.internal.VideoRendererInterface
    public void setMirror(boolean z) {
        this.callVideoDrawer.setMirror(z);
    }

    @Override // ru.ok.android.externcalls.sdk.ui.internal.VideoRendererInterface
    public void setFpsReduction(float f) {
        this.callVideoDrawer.setFpsReduction(f);
    }

    @Override // ru.ok.android.externcalls.sdk.ui.internal.VideoRendererInterface
    public void clearImage() {
        this.callVideoDrawer.clearImage();
    }

    @Override // ru.ok.android.externcalls.sdk.ui.internal.VideoRendererInterface
    public void onFrame(VideoFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.callVideoDrawer.onFrame(frame);
    }

    @Override // ru.ok.android.externcalls.sdk.ui.internal.VideoRendererInterface
    public void setLayoutAspectRatio(float f) {
        this.callVideoDrawer.setLayoutAspectRatio(f);
    }

    @Override // ru.ok.android.externcalls.sdk.ui.internal.VideoRendererInterface
    public void createEglSurface(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.callVideoDrawer.createEglSurface(surface);
    }

    @Override // ru.ok.android.externcalls.sdk.ui.internal.VideoRendererInterface
    public void releaseEglSurface(Function0 onDone) {
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        this.callVideoDrawer.releaseEglSurface(onDone);
    }

    @Override // ru.ok.android.externcalls.sdk.ui.internal.VideoRendererInterface
    public void release() {
        this.callVideoDrawer.removeFrameListener(this.drawerListener);
        this.callVideoDrawer.release();
    }
}

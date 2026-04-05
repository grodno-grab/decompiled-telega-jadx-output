package ru.ok.android.externcalls.sdk.ui.internal;

import android.view.Surface;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.RendererCommon;
import org.webrtc.VideoFrame;
import ru.ok.android.webrtc.opengl.CallOpenGLRenderer;

/* JADX INFO: compiled from: VideoRendererInterface.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface VideoRendererInterface {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: VideoRendererInterface.kt */
    public interface FrameSizeListener {
        void onFrame(int i, int i2);
    }

    void addFrameSizeListener(FrameSizeListener frameSizeListener);

    void clearImage();

    void createEglSurface(Surface surface);

    void init(CallOpenGLRenderer callOpenGLRenderer, RendererCommon.GlDrawer glDrawer);

    void onFrame(VideoFrame videoFrame);

    void release();

    void releaseEglSurface(Function0 function0);

    void removeFrameSizeListener(FrameSizeListener frameSizeListener);

    void setFpsReduction(float f);

    void setLayoutAspectRatio(float f);

    void setMirror(boolean z);

    /* JADX INFO: compiled from: VideoRendererInterface.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final VideoRendererInterface createRenderer(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new VoipVideoRenderer(name);
        }
    }
}

package ru.dahl.messenger.calls;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.util.AttributeSet;
import android.view.TextureView;
import android.widget.FrameLayout;
import io.github.aakira.napier.Napier;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.RendererCommon;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
import ru.ok.android.externcalls.sdk.ui.FrameDecorator;
import ru.ok.android.externcalls.sdk.ui.TextureViewRenderer;
import ru.ok.android.webrtc.opengl.CallOpenGLRenderer;

/* JADX INFO: compiled from: DahlTextureViewRenderer.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DahlTextureViewRenderer extends FrameLayout implements VideoSink {
    private TextureView backgroundRenderer;
    private final BlurSettings blurSettings;
    private final BlurredTextureCopyHelper copyHelper;
    private final TextureViewRenderer textureViewRenderer;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DahlTextureViewRenderer(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ DahlTextureViewRenderer(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DahlTextureViewRenderer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        TextureViewRenderer textureViewRenderer = new TextureViewRenderer(context, attributeSet, 0, 4, null);
        this.textureViewRenderer = textureViewRenderer;
        this.copyHelper = new BlurredTextureCopyHelper(context);
        this.blurSettings = new BlurSettings();
        addView(textureViewRenderer, -1, -1);
    }

    public final boolean init$DahlCalls_release(CallOpenGLRenderer renderer, RendererCommon.RendererEvents rendererEvents, RendererCommon.GlDrawer drawer) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(drawer, "drawer");
        return this.textureViewRenderer.init(renderer, rendererEvents, drawer);
    }

    public final boolean init$DahlCalls_release(CallOpenGLRenderer renderer, RendererCommon.RendererEvents rendererEvents, FrameDecorator frameDecorator) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(frameDecorator, "frameDecorator");
        return this.textureViewRenderer.init(renderer, rendererEvents, frameDecorator);
    }

    @Override // org.webrtc.VideoSink
    public void onFrame(VideoFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.textureViewRenderer.onFrame(frame);
        TextureView textureView = this.backgroundRenderer;
        if (textureView != null) {
            this.copyHelper.copyTexture(this.textureViewRenderer, textureView, this.blurSettings);
        }
    }

    public final void setMirror(boolean z) {
        this.textureViewRenderer.setMirror(z);
    }

    public final void setScalingType(RendererCommon.ScalingType scalingType) {
        Intrinsics.checkNotNullParameter(scalingType, "scalingType");
        this.textureViewRenderer.setScalingType(scalingType);
    }

    public final void setFpsReduction(float f) {
        this.textureViewRenderer.setFpsReduction(f);
    }

    public final void setOpaque(boolean z) {
        this.textureViewRenderer.setOpaque(z);
    }

    public final void release() {
        TextureView textureView;
        if (Build.VERSION.SDK_INT >= 31 && (textureView = this.backgroundRenderer) != null) {
            textureView.setRenderEffect(null);
        }
        this.copyHelper.destroy();
        this.textureViewRenderer.release();
    }

    public final Bitmap getBitmap() {
        return this.textureViewRenderer.getBitmap();
    }

    public final boolean getHasImage() {
        return this.textureViewRenderer.getHasImage();
    }

    public final void setRenderEventsListener(RendererCommon.RendererEvents rendererEvents) {
        this.textureViewRenderer.setRenderEventsListener(rendererEvents);
    }

    public final void setUseAlternateLayout(boolean z) {
        this.textureViewRenderer.setUseAlternateLayout(z);
    }

    public final Bitmap getBitmap(int i, int i2) {
        return this.textureViewRenderer.getBitmap(i, i2);
    }

    public final void setBackgroundRenderer(TextureView textureView) {
        Napier.d$default(Napier.INSTANCE, "setBackgroundRenderer", null, null, 6, null);
        this.backgroundRenderer = textureView;
        if (textureView != null) {
            textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: ru.dahl.messenger.calls.DahlTextureViewRenderer.setBackgroundRenderer.1
                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    return false;
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureUpdated(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                }
            });
        }
        if (Build.VERSION.SDK_INT < 31 || textureView == null) {
            return;
        }
        textureView.setRenderEffect(RenderEffect.createBlurEffect(this.blurSettings.getRadius(), this.blurSettings.getRadius(), Shader.TileMode.CLAMP));
    }
}

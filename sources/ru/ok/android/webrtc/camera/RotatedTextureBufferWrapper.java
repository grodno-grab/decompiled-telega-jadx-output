package ru.ok.android.webrtc.camera;

import android.graphics.Matrix;
import android.os.Handler;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.TextureBufferImpl;
import org.webrtc.VideoFrame;
import org.webrtc.YuvConverter;

/* JADX INFO: loaded from: classes5.dex */
public final class RotatedTextureBufferWrapper implements VideoFrame.TextureBuffer {
    public final VideoFrame.TextureBuffer a;
    public final int b;
    public final Handler c;
    public final YuvConverter d;

    public RotatedTextureBufferWrapper(VideoFrame.TextureBuffer delegate, int i, Handler toI420Handler, YuvConverter yuvConverter) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(toI420Handler, "toI420Handler");
        Intrinsics.checkNotNullParameter(yuvConverter, "yuvConverter");
        this.a = delegate;
        this.b = i;
        this.c = toI420Handler;
        this.d = yuvConverter;
    }

    public static final void a(RotatedTextureBufferWrapper this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.a.release();
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public VideoFrame.Buffer cropAndScale(int i, int i2, int i3, int i4, int i5, int i6) {
        Matrix matrix = new Matrix(this.a.getTransformMatrix());
        if (this.b != 0) {
            matrix.preTranslate(0.5f, 0.5f);
            matrix.preRotate(this.b);
            matrix.preTranslate(-0.5f, -0.5f);
        }
        matrix.preTranslate(i / getWidth(), i2 / getHeight());
        matrix.preScale(i3 / getWidth(), i4 / getHeight());
        this.a.retain();
        return new TextureBufferImpl(i5, i6, this.a.getType(), this.a.getTextureId(), matrix, this.c, this.d, new Runnable() { // from class: ru.ok.android.webrtc.camera.RotatedTextureBufferWrapper$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                RotatedTextureBufferWrapper.a(this.f$0);
            }
        });
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public int getHeight() {
        return this.b % 180 == 0 ? this.a.getHeight() : this.a.getWidth();
    }

    @Override // org.webrtc.VideoFrame.TextureBuffer
    public int getTextureId() {
        return this.a.getTextureId();
    }

    @Override // org.webrtc.VideoFrame.TextureBuffer
    public Matrix getTransformMatrix() {
        Matrix transformMatrix = this.a.getTransformMatrix();
        Intrinsics.checkNotNullExpressionValue(transformMatrix, "getTransformMatrix(...)");
        return transformMatrix;
    }

    @Override // org.webrtc.VideoFrame.TextureBuffer
    public VideoFrame.TextureBuffer.Type getType() {
        VideoFrame.TextureBuffer.Type type = this.a.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public int getWidth() {
        return this.b % 180 == 0 ? this.a.getWidth() : this.a.getHeight();
    }

    @Override // org.webrtc.VideoFrame.Buffer, org.webrtc.RefCounted
    public void release() {
        this.a.release();
    }

    @Override // org.webrtc.VideoFrame.Buffer, org.webrtc.RefCounted
    public void retain() {
        this.a.retain();
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public VideoFrame.I420Buffer toI420() {
        return this.a.toI420();
    }
}

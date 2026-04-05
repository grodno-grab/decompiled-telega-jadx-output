package ru.ok.android.webrtc.opengl;

import android.graphics.Matrix;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class CallRendererFrameTransform {
    public final AtomicReference a = new AtomicReference(Float.valueOf(0.0f));
    public final AtomicBoolean b = new AtomicBoolean(false);

    public static final class Modifiers {
        public final float a;
        public final float b;
        public final boolean c;
        public final boolean d;

        public Modifiers(float f, float f2, boolean z, boolean z2) {
            this.a = f;
            this.b = f2;
            this.c = z;
            this.d = z2;
        }

        public final void apply(Matrix matrix) {
            Intrinsics.checkNotNullParameter(matrix, "matrix");
            matrix.preScale(this.c ? -1.0f : 1.0f, this.d ? -1.0f : 1.0f);
            matrix.preScale(this.a, this.b);
        }
    }

    public final Modifiers getModifiers(float f) {
        float fFloatValue;
        Float fValueOf = (Float) this.a.get();
        if (Intrinsics.areEqual(fValueOf, 0.0f)) {
            fValueOf = Float.valueOf(f);
        }
        Intrinsics.checkNotNull(fValueOf);
        float f2 = 1.0f;
        if (f > fValueOf.floatValue()) {
            float fFloatValue2 = fValueOf.floatValue() / f;
            fFloatValue = 1.0f;
            f2 = fFloatValue2;
        } else {
            fFloatValue = f / fValueOf.floatValue();
        }
        return new Modifiers(f2, fFloatValue, this.b.get(), false);
    }

    public final void setLayoutAspectRatio(float f) {
        this.a.set(Float.valueOf(f));
    }

    public final void setMirror(boolean z) {
        this.b.set(z);
    }
}

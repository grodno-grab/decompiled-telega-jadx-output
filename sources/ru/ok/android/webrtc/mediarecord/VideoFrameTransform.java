package ru.ok.android.webrtc.mediarecord;

import android.graphics.Matrix;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import okcalls.p3;
import org.webrtc.Size;
import org.webrtc.SurfaceTextureHelper;

/* JADX INFO: loaded from: classes5.dex */
public final class VideoFrameTransform {
    public final boolean a;
    public final Function1 b;
    public final int c;
    public volatile Integer d;
    public volatile Integer e;
    public Transform.CropAndScale f;
    public Integer g;
    public Integer h;
    public Integer i;

    public interface Transform {

        public static final class CropAndScale implements Transform {
            public final int a;
            public final int b;
            public final int c;
            public final int d;
            public final int e;
            public final int f;
            public final boolean g;
            public SurfaceTextureHelper.FrameGeometry h;
            public final Matrix i = new Matrix();

            public CropAndScale(int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
                this.a = i;
                this.b = i2;
                this.c = i3;
                this.d = i4;
                this.e = i5;
                this.f = i6;
                this.g = z;
            }

            @Override // ru.ok.android.webrtc.mediarecord.VideoFrameTransform.Transform
            public SurfaceTextureHelper.FrameGeometry apply(Matrix matrix, int i, int i2) {
                Matrix matrix2;
                Intrinsics.checkNotNullParameter(matrix, "matrix");
                SurfaceTextureHelper.FrameGeometry frameGeometry = this.h;
                Matrix matrix3 = this.i;
                if (frameGeometry != null && frameGeometry.width == i && frameGeometry.height == i2 && Intrinsics.areEqual(matrix3, matrix)) {
                    return frameGeometry;
                }
                if (this.g) {
                    Matrix matrix4 = new Matrix(matrix);
                    float f = i;
                    float f2 = i2;
                    matrix4.postTranslate(this.a / f, (i2 - (this.b + this.d)) / f2);
                    matrix4.postScale(this.c / f, this.d / f2);
                    matrix2 = matrix4;
                } else {
                    Matrix matrix5 = new Matrix();
                    float f3 = i;
                    float f4 = i2;
                    matrix5.preTranslate(this.a / f3, (i2 - (this.b + this.d)) / f4);
                    matrix5.preScale(this.c / f3, this.d / f4);
                    Matrix matrix6 = new Matrix(matrix);
                    matrix6.preConcat(matrix5);
                    matrix2 = matrix6;
                }
                SurfaceTextureHelper.FrameGeometry frameGeometry2 = new SurfaceTextureHelper.FrameGeometry(i, i2, this.e, this.f, matrix2);
                this.i.set(matrix);
                this.h = frameGeometry2;
                return frameGeometry2;
            }

            public final int getScaleHeight$webrtc_android_sdk_release() {
                return this.f;
            }

            public final int getScaleWidth$webrtc_android_sdk_release() {
                return this.e;
            }

            public Size toSize() {
                return new Size(this.e, this.f);
            }
        }

        public static final class NoOp implements Transform {
            public static final NoOp INSTANCE = new NoOp();

            @Override // ru.ok.android.webrtc.mediarecord.VideoFrameTransform.Transform
            public SurfaceTextureHelper.FrameGeometry apply(Matrix matrix, int i, int i2) {
                Intrinsics.checkNotNullParameter(matrix, "matrix");
                return null;
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof NoOp);
            }

            public int hashCode() {
                return -1657027572;
            }

            public String toString() {
                return "NoOp";
            }
        }

        SurfaceTextureHelper.FrameGeometry apply(Matrix matrix, int i, int i2);
    }

    public VideoFrameTransform(boolean z, int i, Function1 logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = z;
        this.b = logger;
        this.c = RangesKt.coerceIn(i - (i % 16), 320, 4096);
    }

    public final Transform.CropAndScale a(int i, int i2) {
        Pair pair;
        float f;
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Integer num = this.d;
        Integer num2 = this.e;
        int iIntValue = this.c;
        if (num != null && num2 != null) {
            iIntValue = Math.min(num.intValue(), num2.intValue());
        } else if (num != null) {
            iIntValue = num.intValue();
        } else if (num2 != null) {
            iIntValue = num2.intValue();
        }
        int iMax = Math.max(i, i2);
        if (iMax > iIntValue) {
            f = iIntValue / iMax;
            int iMin = Math.min(i, i2);
            if (iMin > 0) {
                float f2 = iMin;
                int iRoundToInt = MathKt.roundToInt(f * f2);
                int i9 = iRoundToInt % 16;
                if (i9 > 0) {
                    int i10 = (iRoundToInt - i9) + 16;
                    if (i9 > i10 - iRoundToInt) {
                        f = i10 / f2;
                    }
                }
            }
            pair = TuplesKt.to(Integer.valueOf(MathKt.roundToInt(i * f)), Integer.valueOf(MathKt.roundToInt(i2 * f)));
            z = true;
        } else {
            pair = TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
            f = 1.0f;
            z = false;
        }
        int iIntValue2 = ((Number) pair.component1()).intValue();
        int iIntValue3 = ((Number) pair.component2()).intValue();
        int iMax2 = Math.max(iIntValue2, iIntValue3);
        int iMax3 = iMax2 < 320 ? Math.max(320 / iMax2, 2) : 1;
        int i11 = iMax3 == 1 ? iMax2 : iMax2 * iMax3;
        int iMin2 = Math.min(iIntValue2, iIntValue3);
        int i12 = iMax3 == 1 ? iMin2 : iMin2 * iMax3;
        if (i11 < iIntValue) {
            iIntValue = i11 - (i11 % 16);
        }
        int i13 = iIntValue / 16;
        int i14 = i13 * 9;
        int iA = i14 > i12 ? p3.a(i12, i13, 0) : p3.a(i14, i13, i12);
        if (iMax3 == 1) {
            iMax2 = iIntValue;
        } else if (iIntValue != i11) {
            iMax2 = MathKt.roundToInt(iIntValue / iMax3);
        }
        if (z) {
            iMax2 = MathKt.roundToInt(iMax2 / f);
        }
        if (iMax3 == 1) {
            iMin2 = iA;
        } else if (iA != i12) {
            iMin2 = MathKt.roundToInt(iA / iMax3);
        }
        if (z) {
            iMin2 = MathKt.roundToInt(iMin2 / f);
        }
        if (i >= i2) {
            i3 = (i - iMax2) / 2;
            i4 = (i2 - iMin2) / 2;
            i8 = iMin2;
            i7 = iA;
            i6 = iIntValue;
            i5 = iMax2;
        } else {
            i3 = (i - iMin2) / 2;
            i4 = (i2 - iMax2) / 2;
            i5 = iMin2;
            i6 = iA;
            i7 = iIntValue;
            i8 = iMax2;
        }
        return new Transform.CropAndScale(i3, i4, i5, i8, i6, i7, this.a);
    }

    public final void restrictMaxDimension(Integer num) {
        Integer numValueOf;
        if (num == null || num.intValue() <= 0 || num.intValue() >= this.c) {
            numValueOf = null;
        } else {
            int iIntValue = num.intValue();
            numValueOf = Integer.valueOf(RangesKt.coerceIn(iIntValue - (iIntValue % 16), 320, 4096));
        }
        this.d = numValueOf;
    }

    public final void setScaleRestriction(Float f) {
        Integer numValueOf;
        if (f != null) {
            int iRoundToInt = MathKt.roundToInt(this.c * f.floatValue());
            numValueOf = Integer.valueOf(RangesKt.coerceIn(iRoundToInt - (iRoundToInt % 16), 320, 4096));
        } else {
            numValueOf = null;
        }
        this.e = numValueOf;
        this.b.invoke("Set scale restriction: " + f + " ");
    }

    public final Transform transform(int i, int i2) {
        Integer num;
        Integer num2;
        Integer num3;
        if (i == 0 || i2 == 0) {
            this.b.invoke("Wrong frame size: " + i + "x" + i2);
            return Transform.NoOp.INSTANCE;
        }
        Transform.CropAndScale cropAndScale = this.f;
        Integer num4 = this.d;
        Integer num5 = this.e;
        int iIntValue = this.c;
        if (num4 != null && num5 != null) {
            iIntValue = Math.min(num4.intValue(), num5.intValue());
        } else if (num4 != null) {
            iIntValue = num4.intValue();
        } else if (num5 != null) {
            iIntValue = num5.intValue();
        }
        if (cropAndScale != null && (num = this.g) != null && num.intValue() == i && (num2 = this.h) != null && num2.intValue() == i2 && (num3 = this.i) != null && num3.intValue() == iIntValue) {
            return cropAndScale;
        }
        Transform.CropAndScale cropAndScaleA = a(i, i2);
        this.f = cropAndScaleA;
        this.g = Integer.valueOf(i);
        this.h = Integer.valueOf(i2);
        this.i = Integer.valueOf(iIntValue);
        this.b.invoke("get new transform " + i + "x" + i2 + " -> " + cropAndScaleA.getScaleWidth$webrtc_android_sdk_release() + "x" + cropAndScaleA.getScaleHeight$webrtc_android_sdk_release());
        return cropAndScaleA;
    }

    public final Size transformToSize(int i, int i2) {
        if (i != 0 && i2 != 0) {
            return a(i, i2).toSize();
        }
        this.b.invoke("Wrong frame size: " + i + "x" + i2);
        return null;
    }
}

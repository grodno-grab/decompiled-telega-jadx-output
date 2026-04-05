package ru.ok.android.webrtc.mediarecord;

import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes5.dex */
public interface BaseVideoRecord {
    default VideoDimension calculateDimension(int i, int i2, int i3) {
        int iRoundToInt;
        if (i <= 0 || i2 <= 0 || i < i2 || i3 <= 0) {
            return null;
        }
        int i4 = 320;
        if (i < 320) {
            iRoundToInt = (MathKt.roundToInt(320 * (i2 / i)) / 16) * 16;
        } else {
            i4 = (i / 16) * 16;
            iRoundToInt = (i2 / 16) * 16;
        }
        int i5 = iRoundToInt;
        int i6 = i4;
        return new VideoDimension(i6, i5, i5, i6, i3);
    }
}

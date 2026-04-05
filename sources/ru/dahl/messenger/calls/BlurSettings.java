package ru.dahl.messenger.calls;

import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BlurredTextureCopyHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class BlurSettings {
    private float radius = 15.0f;
    private float scaleFactor = 0.5f;

    public final float getRadius() {
        return this.radius;
    }

    public final void setRadius(float f) {
        this.radius = RangesKt.coerceIn(f, 0.1f, 25.0f);
    }

    public final float getScaleFactor() {
        return this.scaleFactor;
    }

    public final void setScaleFactor(float f) {
        this.scaleFactor = RangesKt.coerceIn(f, 0.1f, 1.0f);
    }
}

package ru.ok.android.webrtc.stat.utils;

/* JADX INFO: loaded from: classes5.dex */
public class WeightedAverage {
    private volatile float value = Float.NaN;
    private final float weight;

    public WeightedAverage(float f) {
        this.weight = f;
    }

    public float update(float f) {
        float next = getNext(f);
        this.value = next;
        return next;
    }

    public float getNext(float f) {
        if (Float.isNaN(this.value)) {
            return f;
        }
        float f2 = this.value;
        float f3 = this.weight;
        return (f2 * (1.0f - f3)) + (f * f3);
    }

    public float getValue() {
        return this.value;
    }
}

package ru.ok.android.webrtc.stat.utils;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
public final class Ema {
    public final double a;
    public final double b;
    public final double c;
    public double d;

    public Ema(double d) {
        this(d, 0.0d, 0.0d, 6, null);
    }

    public final double getValue() {
        return this.d;
    }

    public final void submit(double d) {
        double d2 = this.d;
        if (!Double.isNaN(d2)) {
            double d3 = d > d2 ? this.a : this.b;
            d = (d * d3) + ((1.0d - d3) * d2);
        }
        this.d = d;
    }

    public Ema(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d3;
    }

    public /* synthetic */ Ema(double d, double d2, double d3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, (i & 2) != 0 ? d : d2, (i & 4) != 0 ? Double.NaN : d3);
    }
}

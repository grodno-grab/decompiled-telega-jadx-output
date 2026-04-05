package org.telegram.ui.Charts.view_data;

import kotlin.KotlinVersion;

/* JADX INFO: loaded from: classes6.dex */
public class ChartBottomSignatureData {
    public int alpha;
    public int fixedAlpha = KotlinVersion.MAX_COMPONENT_VALUE;
    public final int step;
    public final int stepMax;
    public final int stepMin;

    public ChartBottomSignatureData(int i, int i2, int i3) {
        this.step = i;
        this.stepMax = i2;
        this.stepMin = i3;
    }
}

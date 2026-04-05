package ru.ok.android.externcalls.sdk;

import android.os.Handler;
import ru.ok.android.external.sdk.MicSampleListener;
import ru.ok.android.processing.PCMWrapper;
import ru.ok.android.webrtc.stat.utils.WeightedAverage;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AudioLevelListener implements MicSampleListener {
    private final Handler handler;
    private boolean isActive;
    private final WeightedAverage noise;
    private final Runnable reporter;
    private final short triggerDiff;

    public AudioLevelListener(short s, Handler handler, Runnable runnable) {
        WeightedAverage weightedAverage = new WeightedAverage(0.05f);
        this.noise = weightedAverage;
        this.isActive = true;
        this.reporter = runnable;
        this.triggerDiff = s;
        this.handler = handler;
        weightedAverage.update(0.0f);
    }

    @Override // ru.ok.android.external.sdk.MicSampleListener
    public void onSample(int i, int i2, int i3, PCMWrapper pCMWrapper) {
        if (this.isActive) {
            WeightedAverage weightedAverage = new WeightedAverage(0.3f);
            weightedAverage.update(0.0f);
            for (int i4 = 0; i4 < pCMWrapper.size; i4++) {
                float fAbs = Math.abs((int) pCMWrapper.get16(i4));
                weightedAverage.update(fAbs);
                this.noise.update(fAbs);
                if (weightedAverage.getValue() - this.noise.getValue() > this.triggerDiff) {
                    this.handler.post(this.reporter);
                    return;
                }
            }
        }
    }
}

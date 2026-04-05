package ru.ok.android.externcalls.sdk;

import android.os.Handler;
import ru.ok.android.external.sdk.MicSampleListener;
import ru.ok.android.processing.PCMWrapper;
import ru.ok.android.webrtc.utils.AudioProcessor;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AudioSampleEnergyCalculator implements MicSampleListener {
    private final Handler mainThreadHandler;
    private final AudioProcessor processor = new AudioProcessor();

    public AudioSampleEnergyCalculator(Handler handler) {
        this.mainThreadHandler = handler;
    }

    @Override // ru.ok.android.external.sdk.MicSampleListener
    public void onSample(int i, int i2, int i3, PCMWrapper pCMWrapper) {
        long j = 0;
        int i4 = 0;
        while (true) {
            if (i4 < pCMWrapper.size) {
                short s = pCMWrapper.get16(i4);
                j += (long) (s * s);
                i4++;
            } else {
                final long jSqrt = (long) Math.sqrt(j / ((long) r0));
                this.mainThreadHandler.post(new Runnable() { // from class: ru.ok.android.externcalls.sdk.AudioSampleEnergyCalculator$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$onSample$0(jSqrt);
                    }
                });
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSample$0(long j) {
        this.processor.appendAudioLevel(j);
    }

    public AudioProcessor getProcessor() {
        return this.processor;
    }
}

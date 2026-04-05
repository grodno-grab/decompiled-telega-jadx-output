package ru.dahl.messenger.calls;

import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.calls.DahlCallManager;
import ru.dahl.messenger.utils.Utils;
import ru.ok.android.external.sdk.MicSampleListener;
import ru.ok.android.processing.PCMWrapper;
import ru.ok.android.webrtc.stat.utils.WeightedAverage;

/* JADX INFO: compiled from: DahlCallManager.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DahlCallManager$micLevelListener$1 implements MicSampleListener {
    final /* synthetic */ DahlCallManager this$0;
    private final WeightedAverage noise = new WeightedAverage(0.05f);
    private final WeightedAverage avg = new WeightedAverage(0.3f);

    DahlCallManager$micLevelListener$1(DahlCallManager dahlCallManager) {
        this.this$0 = dahlCallManager;
    }

    @Override // ru.ok.android.external.sdk.MicSampleListener
    public void onSample(int i, int i2, int i3, PCMWrapper data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.avg.update(0.0f);
        int i4 = data.size;
        for (int i5 = 0; i5 < i4; i5++) {
            float fAbs = (int) Math.abs(data.get16(i5));
            this.avg.update(fAbs);
            this.noise.update(fAbs);
            if (this.avg.getValue() - this.noise.getValue() > 0.1f) {
                Utils utils = Utils.INSTANCE;
                final DahlCallManager dahlCallManager = this.this$0;
                utils.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$micLevelListener$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        DahlCallManager$micLevelListener$1.onSample$lambda$0(dahlCallManager, this);
                    }
                });
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSample$lambda$0(DahlCallManager dahlCallManager, DahlCallManager$micLevelListener$1 dahlCallManager$micLevelListener$1) {
        DahlCallManager.Listener listener = dahlCallManager.getListener();
        if (listener != null) {
            listener.onMicLevelChanged(dahlCallManager$micLevelListener$1.avg.getValue());
        }
    }
}

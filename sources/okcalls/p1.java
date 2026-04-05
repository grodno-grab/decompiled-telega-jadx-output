package okcalls;

import io.reactivex.rxjava3.functions.Consumer;
import ru.ok.android.webrtc.stat.cpu.HardwareInfoPeriodicRetriever;

/* JADX INFO: loaded from: classes4.dex */
public final class p1 implements Consumer {
    public final /* synthetic */ HardwareInfoPeriodicRetriever a;

    public p1(HardwareInfoPeriodicRetriever hardwareInfoPeriodicRetriever) {
        this.a = hardwareInfoPeriodicRetriever;
    }

    @Override // io.reactivex.rxjava3.functions.Consumer
    public final void accept(Object obj) {
        ((Number) obj).longValue();
        this.a.c.update();
    }
}

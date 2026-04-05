package okcalls;

import io.reactivex.rxjava3.functions.Function;
import ru.ok.android.webrtc.stat.listener.StatListenerManager;

/* JADX INFO: loaded from: classes4.dex */
public final class k3 implements Function {
    public final /* synthetic */ StatListenerManager a;

    public k3(StatListenerManager statListenerManager) {
        this.a = statListenerManager;
    }

    @Override // io.reactivex.rxjava3.functions.Function
    public final Object apply(Object obj) {
        ((Number) obj).longValue();
        return this.a.a();
    }
}

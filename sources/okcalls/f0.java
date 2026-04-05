package okcalls;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.ok.android.webrtc.CallEvents;

/* JADX INFO: loaded from: classes4.dex */
public final class f0 extends Lambda implements Function2 {
    public static final f0 a = new f0();

    public f0() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((CallEvents) obj, "<anonymous parameter 0>");
        return Unit.INSTANCE;
    }
}

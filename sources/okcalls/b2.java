package okcalls;

import java.math.BigInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.ok.android.webrtc.stat.rtc.Ssrc;

/* JADX INFO: loaded from: classes4.dex */
public final class b2 extends Lambda implements Function1 {
    public static final b2 a = new b2();

    public b2() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ssrc.VideoRecv it = (Ssrc.VideoRecv) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BigInteger bigInteger = it.packetsLost;
        if (bigInteger != null) {
            return Long.valueOf(bigInteger.longValue());
        }
        return null;
    }
}

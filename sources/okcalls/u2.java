package okcalls;

import android.system.Os;
import android.system.OsConstants;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import ru.ok.android.webrtc.utils.MemoryUnitConverterKt;

/* JADX INFO: loaded from: classes4.dex */
public final class u2 extends Lambda implements Function0 {
    public static final u2 a = new u2();

    public u2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Long.valueOf(MemoryUnitConverterKt.byteToKb(Os.sysconf(OsConstants._SC_PAGESIZE)));
    }
}

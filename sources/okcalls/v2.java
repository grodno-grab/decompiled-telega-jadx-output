package okcalls;

import android.system.Os;
import android.system.OsConstants;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class v2 extends Lambda implements Function0 {
    public static final v2 a = new v2();

    public v2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Long.valueOf(Os.sysconf(OsConstants._SC_NPROCESSORS_CONF));
    }
}

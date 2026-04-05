package kotlinx.serialization.json.internal;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.telegram.tgnet.TLObject;

/* JADX INFO: compiled from: ArrayPools.kt */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ArrayPoolsKt {
    private static final int MAX_CHARS_IN_POOL;

    static {
        Object objM829constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            Intrinsics.checkNotNullExpressionValue(property, "getProperty(...)");
            objM829constructorimpl = Result.m829constructorimpl(StringsKt.toIntOrNull(property));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM829constructorimpl = Result.m829constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m833isFailureimpl(objM829constructorimpl)) {
            objM829constructorimpl = null;
        }
        Integer num = (Integer) objM829constructorimpl;
        MAX_CHARS_IN_POOL = num != null ? num.intValue() : TLObject.FLAG_21;
    }
}

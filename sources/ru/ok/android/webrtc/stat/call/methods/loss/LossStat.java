package ru.ok.android.webrtc.stat.call.methods.loss;

import java.math.BigInteger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
public final class LossStat {
    public BigInteger a;
    public BigInteger b;

    public final Integer getLoss(BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger2 != null && bigInteger != null) {
            BigInteger bigInteger3 = this.a;
            BigInteger bigInteger4 = this.b;
            this.a = bigInteger;
            this.b = bigInteger2;
            if (bigInteger3 != null && bigInteger4 != null) {
                if (bigInteger3.compareTo(bigInteger) <= 0 && bigInteger4.compareTo(bigInteger2) <= 0) {
                    BigInteger bigIntegerSubtract = bigInteger.subtract(bigInteger3);
                    Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract, "subtract(...)");
                    BigInteger bigIntegerSubtract2 = bigInteger2.subtract(bigInteger4);
                    Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract2, "subtract(...)");
                    if (bigIntegerSubtract.compareTo(BigInteger.ZERO) > 0) {
                        return Integer.valueOf(RangesKt.coerceIn((int) ((bigIntegerSubtract2.floatValue() * 100) / bigIntegerSubtract.floatValue()), new IntRange(0, 100)));
                    }
                    return null;
                }
                reset();
            }
        }
        return null;
    }

    public final void reset() {
        this.a = null;
        this.b = null;
    }
}

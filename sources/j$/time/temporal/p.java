package j$.time.temporal;

import j$.time.format.F;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public interface p {
    t B();

    t K(TemporalAccessor temporalAccessor);

    boolean X();

    boolean a0(TemporalAccessor temporalAccessor);

    Temporal q(Temporal temporal, long j);

    long s(TemporalAccessor temporalAccessor);

    default TemporalAccessor W(HashMap map, TemporalAccessor temporalAccessor, F f) {
        return null;
    }
}

package j$.time.temporal;

import j$.time.DateTimeException;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public interface TemporalAccessor {
    boolean g(p pVar);

    long h(p pVar);

    default t l(p pVar) {
        if (!(pVar instanceof a)) {
            Objects.requireNonNull(pVar, "field");
            return pVar.K(this);
        }
        if (g(pVar)) {
            return ((a) pVar).B();
        }
        throw new s(j$.time.b.a("Unsupported field: ", pVar));
    }

    default int j(p pVar) {
        t tVarL = l(pVar);
        if (!tVarL.h()) {
            throw new s("Invalid field " + pVar + " for get() method, use getLong() instead");
        }
        long jH = h(pVar);
        if (tVarL.i(jH)) {
            return (int) jH;
        }
        throw new DateTimeException("Invalid value for " + pVar + " (valid values " + tVarL + "): " + jH);
    }

    default Object c(r rVar) {
        if (rVar == q.a || rVar == q.b || rVar == q.c) {
            return null;
        }
        return rVar.l(this);
    }
}

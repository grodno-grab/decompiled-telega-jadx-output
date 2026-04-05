package io.appmetrica.analytics.coreapi.internal.data;

import kotlin.Result;
import kotlin.ResultKt;

/* JADX INFO: loaded from: classes4.dex */
public interface Parser<IN, OUT> {

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static <IN, OUT> OUT parseOrNull(Parser<? super IN, ? extends OUT> parser, IN in) {
            OUT out;
            try {
                Result.Companion companion = Result.Companion;
                out = (OUT) Result.m829constructorimpl(parser.parse(in));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                out = (OUT) Result.m829constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m833isFailureimpl(out)) {
                return null;
            }
            return out;
        }
    }

    OUT parse(IN in);

    OUT parseOrNull(IN in);
}

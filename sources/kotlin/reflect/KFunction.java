package kotlin.reflect;

import kotlin.Function;

/* JADX INFO: compiled from: KFunction.kt */
/* JADX INFO: loaded from: classes4.dex */
public interface KFunction extends KCallable, Function {
    boolean isExternal();

    boolean isInfix();

    boolean isInline();

    boolean isOperator();

    boolean isSuspend();
}

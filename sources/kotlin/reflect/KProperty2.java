package kotlin.reflect;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: KProperty.kt */
/* JADX INFO: loaded from: classes4.dex */
public interface KProperty2 extends KProperty, Function2 {

    /* JADX INFO: compiled from: KProperty.kt */
    public interface Getter extends KFunction, Function2 {
    }

    Object get(Object obj, Object obj2);

    Getter getGetter();
}

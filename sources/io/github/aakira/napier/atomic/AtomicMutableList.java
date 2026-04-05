package io.github.aakira.napier.atomic;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.AbstractList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtomicMutableList.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class AtomicMutableList extends AbstractList {
    private final AtomicRef atomicReference;

    public AtomicMutableList(List value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.atomicReference = new AtomicRef(value);
    }

    public AtomicMutableList() {
        this(CollectionsKt.emptyList());
    }

    public static /* synthetic */ void add$default(AtomicMutableList atomicMutableList, Object obj, int i, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            i = atomicMutableList.size();
        }
        atomicMutableList.add(obj, i);
    }

    public final void add(final Object obj, final int i) {
        modify(1, new Function1() { // from class: io.github.aakira.napier.atomic.AtomicMutableList.add.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((ArrayList) obj2);
                return Unit.INSTANCE;
            }

            public final void invoke(ArrayList modify) {
                Intrinsics.checkNotNullParameter(modify, "$this$modify");
                modify.add(i, obj);
            }
        });
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(final Object obj) {
        return ((Boolean) modify(-1, new Function1() { // from class: io.github.aakira.napier.atomic.AtomicMutableList.remove.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(ArrayList modify) {
                Intrinsics.checkNotNullParameter(modify, "$this$modify");
                return Boolean.valueOf(modify.remove(obj));
            }
        })).booleanValue();
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        modify(-size(), new Function1() { // from class: io.github.aakira.napier.atomic.AtomicMutableList.clear.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ArrayList) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(ArrayList modify) {
                Intrinsics.checkNotNullParameter(modify, "$this$modify");
                modify.clear();
            }
        });
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final Object set(final int i, final Object obj) {
        return modify(0, new Function1() { // from class: io.github.aakira.napier.atomic.AtomicMutableList.set.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(ArrayList modify) {
                Intrinsics.checkNotNullParameter(modify, "$this$modify");
                return modify.set(i, obj);
            }
        });
    }

    @Override // kotlin.collections.AbstractCollection
    public int getSize() {
        return ((List) this.atomicReference.getValue()).size();
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return ((List) this.atomicReference.getValue()).isEmpty();
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return ((List) this.atomicReference.getValue()).contains(obj);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public Object get(int i) {
        return ((List) this.atomicReference.getValue()).get(i);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public int indexOf(Object obj) {
        return ((List) this.atomicReference.getValue()).indexOf(obj);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        return ((List) this.atomicReference.getValue()).lastIndexOf(obj);
    }

    @Override // kotlin.collections.AbstractList, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return ((List) this.atomicReference.getValue()).iterator();
    }

    private final Object modify(int i, Function1 function1) {
        ArrayList arrayList = new ArrayList(size() + i);
        arrayList.addAll(this);
        Object objInvoke = function1.invoke(arrayList);
        this.atomicReference.setValue(arrayList);
        return objInvoke;
    }
}

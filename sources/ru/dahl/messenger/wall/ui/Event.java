package ru.dahl.messenger.wall.ui;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WallState.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class Event<T> {
    private final T data;
    private boolean handled;

    public Event(T t, boolean z) {
        this.data = t;
        this.handled = z;
    }

    public /* synthetic */ Event(Object obj, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i & 2) != 0 ? false : z);
    }

    public final T getDataIfNotHandled() {
        if (this.handled) {
            return null;
        }
        this.handled = true;
        return this.data;
    }
}

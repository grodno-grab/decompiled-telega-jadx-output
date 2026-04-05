package ru.dahl.messenger.wall.ui;

import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WallState.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class WallState {
    public static final Companion Companion = new Companion(null);
    private static final WallState Empty = new WallState(0, false, false, null, false, null, null, 127, null);
    private static final WallState Loading = new WallState(0, true, false, null, false, null, null, 125, null);
    private final Event<NewData> append;
    private final boolean appending;
    private final Event<Unit> jumBottom;
    private final Event<NewData> prepend;
    private final boolean prepending;
    private final boolean reloading;
    private final int unreadCount;

    public WallState() {
        this(0, false, false, null, false, null, null, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WallState copy$default(WallState wallState, int i, boolean z, boolean z2, Event event, boolean z3, Event event2, Event event3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = wallState.unreadCount;
        }
        if ((i2 & 2) != 0) {
            z = wallState.reloading;
        }
        boolean z4 = z;
        if ((i2 & 4) != 0) {
            z2 = wallState.appending;
        }
        boolean z5 = z2;
        if ((i2 & 8) != 0) {
            event = wallState.append;
        }
        Event event4 = event;
        if ((i2 & 16) != 0) {
            z3 = wallState.prepending;
        }
        boolean z6 = z3;
        if ((i2 & 32) != 0) {
            event2 = wallState.prepend;
        }
        Event event5 = event2;
        if ((i2 & 64) != 0) {
            event3 = wallState.jumBottom;
        }
        return wallState.copy(i, z4, z5, event4, z6, event5, event3);
    }

    public final int component1() {
        return this.unreadCount;
    }

    public final boolean component2() {
        return this.reloading;
    }

    public final boolean component3() {
        return this.appending;
    }

    public final Event<NewData> component4() {
        return this.append;
    }

    public final boolean component5() {
        return this.prepending;
    }

    public final Event<NewData> component6() {
        return this.prepend;
    }

    public final Event<Unit> component7() {
        return this.jumBottom;
    }

    public final WallState copy(int i, boolean z, boolean z2, Event<NewData> append, boolean z3, Event<NewData> prepend, Event<Unit> jumBottom) {
        Intrinsics.checkNotNullParameter(append, "append");
        Intrinsics.checkNotNullParameter(prepend, "prepend");
        Intrinsics.checkNotNullParameter(jumBottom, "jumBottom");
        return new WallState(i, z, z2, append, z3, prepend, jumBottom);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WallState)) {
            return false;
        }
        WallState wallState = (WallState) obj;
        return this.unreadCount == wallState.unreadCount && this.reloading == wallState.reloading && this.appending == wallState.appending && Intrinsics.areEqual(this.append, wallState.append) && this.prepending == wallState.prepending && Intrinsics.areEqual(this.prepend, wallState.prepend) && Intrinsics.areEqual(this.jumBottom, wallState.jumBottom);
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.unreadCount) * 31) + Boolean.hashCode(this.reloading)) * 31) + Boolean.hashCode(this.appending)) * 31) + this.append.hashCode()) * 31) + Boolean.hashCode(this.prepending)) * 31) + this.prepend.hashCode()) * 31) + this.jumBottom.hashCode();
    }

    public String toString() {
        return "WallState(unreadCount=" + this.unreadCount + ", reloading=" + this.reloading + ", appending=" + this.appending + ", append=" + this.append + ", prepending=" + this.prepending + ", prepend=" + this.prepend + ", jumBottom=" + this.jumBottom + ")";
    }

    public WallState(int i, boolean z, boolean z2, Event<NewData> append, boolean z3, Event<NewData> prepend, Event<Unit> jumBottom) {
        Intrinsics.checkNotNullParameter(append, "append");
        Intrinsics.checkNotNullParameter(prepend, "prepend");
        Intrinsics.checkNotNullParameter(jumBottom, "jumBottom");
        this.unreadCount = i;
        this.reloading = z;
        this.appending = z2;
        this.append = append;
        this.prepending = z3;
        this.prepend = prepend;
        this.jumBottom = jumBottom;
    }

    public final int getUnreadCount() {
        return this.unreadCount;
    }

    public final boolean getReloading() {
        return this.reloading;
    }

    public final boolean getAppending() {
        return this.appending;
    }

    public /* synthetic */ WallState(int i, boolean z, boolean z2, Event event, boolean z3, Event event2, Event event3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? new Event(new NewData(false, null, 3, null), true) : event, (i2 & 16) != 0 ? false : z3, (i2 & 32) != 0 ? new Event(new NewData(false, null, 3, null), true) : event2, (i2 & 64) != 0 ? new Event(Unit.INSTANCE, true) : event3);
    }

    public final Event<NewData> getAppend() {
        return this.append;
    }

    public final boolean getPrepending() {
        return this.prepending;
    }

    public final Event<NewData> getPrepend() {
        return this.prepend;
    }

    public final Event<Unit> getJumBottom() {
        return this.jumBottom;
    }

    public final boolean getCanAppend() {
        return (this.reloading || this.appending || this.prepending) ? false : true;
    }

    /* JADX INFO: compiled from: WallState.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WallState getEmpty() {
            return WallState.Empty;
        }

        public final WallState getLoading() {
            return WallState.Loading;
        }
    }
}

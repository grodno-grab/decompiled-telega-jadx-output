package okcalls;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.events.EventItemValue;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;

/* JADX INFO: loaded from: classes4.dex */
public final class m {
    public final String a;
    public final EventItemValue b;
    public final EventItemsMap c;
    public final Long d;

    public m(String name, EventItemValue eventItemValue, EventItemsMap custom, Long l) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(custom, "custom");
        this.a = name;
        this.b = eventItemValue;
        this.c = custom;
        this.d = l;
    }
}

package ru.ok.android.webrtc.stat.call.methods.call_stat;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.stat.rtc.Ssrc;

/* JADX INFO: loaded from: classes5.dex */
public final class SsrcsReset {
    public Set a = SetsKt.emptySet();

    public final boolean shouldReset(List stats) {
        Intrinsics.checkNotNullParameter(stats, "stats");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(stats, 10));
        Iterator it = stats.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((Ssrc) it.next()).ssrc));
        }
        Set set = CollectionsKt.toSet(arrayList);
        boolean z = !Intrinsics.areEqual(set, this.a);
        this.a = set;
        return z;
    }
}

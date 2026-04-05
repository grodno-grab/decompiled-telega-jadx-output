package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ed, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0214ed implements Tj {
    public final InterfaceC0626ul a;
    public final String b;
    public final SystemTimeProvider c;
    public final List d;
    public final String e;
    public final long f;

    public C0214ed(InterfaceC0626ul interfaceC0626ul, String str, SystemTimeProvider systemTimeProvider, List<C0137bd> list) {
        this.a = interfaceC0626ul;
        this.b = str;
        this.c = systemTimeProvider;
        this.d = list;
        this.e = str.toUpperCase(Locale.ROOT) + "_STATUS";
        this.f = TimeUnit.DAYS.toMillis(1L);
    }

    public final Sj a() {
        C0593td c0593td;
        C0137bd c0137bd;
        if (this.d.isEmpty()) {
            return null;
        }
        List listSortedWith = CollectionsKt.sortedWith(this.d, new C0189dd());
        String strC = ((AbstractC0718yd) this.a).c(this.e, (String) null);
        if (strC != null) {
            try {
                JSONObject jSONObject = new JSONObject(strC);
                JSONArray jSONArray = jSONObject.getJSONArray("modulesStatus");
                IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                Iterator it = intRangeUntil.iterator();
                while (it.hasNext()) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(((IntIterator) it).nextInt());
                    try {
                        c0137bd = new C0137bd(jSONObject2.getString("moduleName"), jSONObject2.getBoolean("loaded"));
                    } catch (Throwable unused) {
                        c0137bd = new C0137bd("", false);
                    }
                    arrayList.add(c0137bd);
                }
                c0593td = new C0593td(arrayList, jSONObject.getLong("lastSendTime"));
            } catch (Throwable unused2) {
                c0593td = new C0593td(CollectionsKt.emptyList(), 0L);
            }
        } else {
            c0593td = null;
        }
        long jCurrentTimeMillis = this.c.currentTimeMillis();
        if (c0593td != null && jCurrentTimeMillis - c0593td.b <= this.f && Intrinsics.areEqual(listSortedWith, c0593td.a)) {
            return null;
        }
        C0593td c0593td2 = new C0593td(listSortedWith, jCurrentTimeMillis);
        InterfaceC0626ul interfaceC0626ul = this.a;
        AbstractC0718yd abstractC0718yd = (AbstractC0718yd) interfaceC0626ul;
        return new Sj(this.b + "_status", c0593td2.a());
    }

    public /* synthetic */ C0214ed(InterfaceC0626ul interfaceC0626ul, String str, SystemTimeProvider systemTimeProvider, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC0626ul, str, (i & 4) != 0 ? new SystemTimeProvider() : systemTimeProvider, list);
    }
}

package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class Fn implements ProtobufConverter {
    public final Bl a;

    public Fn() {
        this(new Bl());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0130b6 fromModel(Gn gn) {
        C0130b6 c0130b6 = new C0130b6();
        c0130b6.a = (String) WrapUtils.getOrDefault(gn.a, "");
        c0130b6.b = StringUtils.correctIllFormedString((String) WrapUtils.getOrDefault(gn.b, ""));
        List<Dl> list = gn.c;
        if (list != null) {
            c0130b6.c = this.a.fromModel(list);
        }
        Gn gn2 = gn.d;
        if (gn2 != null) {
            c0130b6.d = fromModel(gn2);
        }
        List list2 = gn.e;
        int i = 0;
        if (list2 == null) {
            c0130b6.e = new C0130b6[0];
        } else {
            c0130b6.e = new C0130b6[list2.size()];
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                c0130b6.e[i] = fromModel((Gn) it.next());
                i++;
            }
        }
        return c0130b6;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public Fn(Bl bl) {
        this.a = bl;
    }

    public final Gn a(C0130b6 c0130b6) {
        throw new UnsupportedOperationException();
    }
}

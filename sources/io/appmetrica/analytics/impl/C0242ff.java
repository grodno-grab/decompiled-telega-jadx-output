package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ff, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0242ff implements ProtobufConverter {
    public final C0545rf a;
    public final C0113af b;

    public C0242ff() {
        this(new C0545rf(), new C0113af());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0446nf fromModel(C0191df c0191df) {
        C0446nf c0446nf = new C0446nf();
        c0446nf.a = this.a.fromModel(c0191df.a);
        c0446nf.b = new C0421mf[c0191df.b.size()];
        Iterator<C0165cf> it = c0191df.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            c0446nf.b[i] = this.b.fromModel(it.next());
            i++;
        }
        return c0446nf;
    }

    public C0242ff(C0545rf c0545rf, C0113af c0113af) {
        this.a = c0545rf;
        this.b = c0113af;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0191df toModel(C0446nf c0446nf) {
        C0521qf model;
        ArrayList arrayList = new ArrayList(c0446nf.b.length);
        for (C0421mf c0421mf : c0446nf.b) {
            arrayList.add(this.b.toModel(c0421mf));
        }
        C0396lf c0396lf = c0446nf.a;
        if (c0396lf == null) {
            model = this.a.toModel(new C0396lf());
        } else {
            model = this.a.toModel(c0396lf);
        }
        return new C0191df(model, arrayList);
    }
}

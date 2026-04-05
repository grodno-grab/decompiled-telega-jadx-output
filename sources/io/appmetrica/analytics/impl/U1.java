package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionState;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class U1 implements ProtobufConverter {
    public final C0632v2 a;

    public U1() {
        this(new C0632v2());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final X1 fromModel(T1 t1) {
        X1 x1 = new X1();
        x1.a = new W1[t1.a.size()];
        int i = 0;
        int i2 = 0;
        for (PermissionState permissionState : t1.a) {
            W1[] w1Arr = x1.a;
            W1 w1 = new W1();
            w1.a = permissionState.name;
            w1.b = permissionState.granted;
            w1Arr[i2] = w1;
            i2++;
        }
        C0682x2 c0682x2 = t1.b;
        if (c0682x2 != null) {
            x1.b = this.a.fromModel(c0682x2);
        }
        x1.c = new String[t1.c.size()];
        Iterator it = t1.c.iterator();
        while (it.hasNext()) {
            x1.c[i] = (String) it.next();
            i++;
        }
        return x1;
    }

    public U1(C0632v2 c0632v2) {
        this.a = c0632v2;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final T1 toModel(X1 x1) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        while (true) {
            W1[] w1Arr = x1.a;
            if (i2 >= w1Arr.length) {
                break;
            }
            W1 w1 = w1Arr[i2];
            arrayList.add(new PermissionState(w1.a, w1.b));
            i2++;
        }
        V1 v1 = x1.b;
        C0682x2 model = v1 != null ? this.a.toModel(v1) : null;
        ArrayList arrayList2 = new ArrayList();
        while (true) {
            String[] strArr = x1.c;
            if (i < strArr.length) {
                arrayList2.add(strArr[i]);
                i++;
            } else {
                return new T1(arrayList, model, arrayList2);
            }
        }
    }
}

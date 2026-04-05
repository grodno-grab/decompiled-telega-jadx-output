package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.hm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0301hm implements InterfaceC0378km {
    public volatile C0249fm a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();

    @Override // io.appmetrica.analytics.impl.InterfaceC0378km
    public final void a(C0249fm c0249fm) {
        this.a = c0249fm;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((InterfaceC0378km) it.next()).a(c0249fm);
        }
    }

    public final C0249fm b() {
        C0249fm c0249fm = this.a;
        if (c0249fm != null) {
            return c0249fm;
        }
        Intrinsics.throwUninitializedPropertyAccessException("startupState");
        return null;
    }

    public final void b(InterfaceC0378km interfaceC0378km) {
        this.b.remove(interfaceC0378km);
    }

    public final void a(InterfaceC0378km interfaceC0378km) {
        this.b.add(interfaceC0378km);
        if (this.a != null) {
            C0249fm c0249fm = this.a;
            if (c0249fm == null) {
                Intrinsics.throwUninitializedPropertyAccessException("startupState");
                c0249fm = null;
            }
            interfaceC0378km.a(c0249fm);
        }
    }

    public final void a(Context context) {
        String strOptStringOrNull;
        ProtobufStateStorage<Object> protobufStateStorageCreate = ((Rm) Pm.a(C0352jm.class)).create(context);
        wo woVarA = C0441na.k().D().a();
        synchronized (woVarA) {
            strOptStringOrNull = JsonUtils.optStringOrNull(woVarA.a.a(), "device_id");
        }
        a(new C0249fm(strOptStringOrNull, woVarA.a(), (C0352jm) protobufStateStorageCreate.read()));
    }
}

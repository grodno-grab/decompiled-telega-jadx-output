package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.rh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0547rh implements InterfaceC0504pn {
    public final /* synthetic */ C0339j9 a;
    public final /* synthetic */ C0622uh b;

    public C0547rh(C0622uh c0622uh, C0339j9 c0339j9) {
        this.b = c0622uh;
        this.a = c0339j9;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0504pn
    public final void a(Object obj) {
        List list = (List) obj;
        C0339j9 c0339j9 = this.a;
        if (lo.a((Collection) list)) {
            return;
        }
        c0339j9.d = new C0288h9[list.size()];
        for (int i = 0; i < list.size(); i++) {
            C0325il c0325il = (C0325il) list.get(i);
            C0288h9[] c0288h9Arr = c0339j9.d;
            Map map = Pf.a;
            C0288h9 c0288h9 = new C0288h9();
            Integer num = c0325il.a;
            if (num != null) {
                c0288h9.a = num.intValue();
            }
            Integer num2 = c0325il.b;
            if (num2 != null) {
                c0288h9.b = num2.intValue();
            }
            if (!TextUtils.isEmpty(c0325il.d)) {
                c0288h9.c = c0325il.d;
            }
            c0288h9.d = c0325il.c;
            c0288h9Arr[i] = c0288h9;
            this.b.g += CodedOutputByteBufferNano.computeMessageSizeNoTag(c0339j9.d[i]);
            this.b.g += CodedOutputByteBufferNano.computeTagSize(10);
        }
    }
}

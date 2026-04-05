package io.appmetrica.analytics.impl;

import java.util.HashMap;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
public final class X8 extends Ff {
    public final C0548ri a;
    public final HashMap b;
    public final C0510q4 c;

    public X8(X4 x4) {
        C0548ri c0548ri = new C0548ri(x4);
        this.a = c0548ri;
        this.c = new C0510q4(c0548ri);
        this.b = a();
    }

    public final HashMap a() {
        HashMap map = new HashMap();
        map.put(EnumC0135bb.EVENT_TYPE_ACTIVATION, new C0278h(this.a));
        map.put(EnumC0135bb.EVENT_TYPE_START, new El(this.a));
        map.put(EnumC0135bb.EVENT_TYPE_REGULAR, new Gg(this.a));
        C0316ib c0316ib = new C0316ib(this.a);
        map.put(EnumC0135bb.EVENT_TYPE_EXCEPTION_USER_PROTOBUF, c0316ib);
        map.put(EnumC0135bb.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF, c0316ib);
        map.put(EnumC0135bb.EVENT_TYPE_SEND_REFERRER, c0316ib);
        map.put(EnumC0135bb.EVENT_TYPE_CUSTOM_EVENT, c0316ib);
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_SET_SESSION_EXTRA;
        C0548ri c0548ri = this.a;
        map.put(enumC0135bb, new C0751zl(c0548ri, c0548ri.t));
        map.put(EnumC0135bb.EVENT_TYPE_APP_OPEN, new Ng(this.a));
        map.put(EnumC0135bb.EVENT_TYPE_PURGE_BUFFER, new Rf(this.a));
        map.put(EnumC0135bb.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF, new C0561s6(this.a));
        map.put(EnumC0135bb.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF, new C0645vf(this.a));
        map.put(EnumC0135bb.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE, new Vn(this.a));
        map.put(EnumC0135bb.EVENT_TYPE_PREV_SESSION_EXCEPTION_UNHANDLED_FROM_FILE, new C0670wf(this.a));
        map.put(EnumC0135bb.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF, new Un(this.a));
        map.put(EnumC0135bb.EVENT_TYPE_ANR, c0316ib);
        EnumC0135bb enumC0135bb2 = EnumC0135bb.EVENT_TYPE_APP_ENVIRONMENT_UPDATED;
        C0548ri c0548ri2 = this.a;
        map.put(enumC0135bb2, new C0751zl(c0548ri2, c0548ri2.e));
        EnumC0135bb enumC0135bb3 = EnumC0135bb.EVENT_TYPE_APP_ENVIRONMENT_CLEARED;
        C0548ri c0548ri3 = this.a;
        map.put(enumC0135bb3, new C0751zl(c0548ri3, c0548ri3.f));
        map.put(EnumC0135bb.EVENT_TYPE_SEND_USER_PROFILE, c0316ib);
        EnumC0135bb enumC0135bb4 = EnumC0135bb.EVENT_TYPE_SET_USER_PROFILE_ID;
        C0548ri c0548ri4 = this.a;
        map.put(enumC0135bb4, new C0751zl(c0548ri4, c0548ri4.k));
        map.put(EnumC0135bb.EVENT_TYPE_SEND_REVENUE_EVENT, c0316ib);
        map.put(EnumC0135bb.EVENT_TYPE_SEND_AD_REVENUE_EVENT, c0316ib);
        map.put(EnumC0135bb.EVENT_TYPE_CLEANUP, c0316ib);
        map.put(EnumC0135bb.EVENT_TYPE_SEND_ECOMMERCE_EVENT, c0316ib);
        map.put(EnumC0135bb.EVENT_TYPE_WEBVIEW_SYNC, c0316ib);
        map.put(EnumC0135bb.EVENT_CLIENT_EXTERNAL_ATTRIBUTION, new E9(this.a));
        return map;
    }

    public final C0548ri b() {
        return this.a;
    }

    public final void a(EnumC0135bb enumC0135bb, AbstractC0466oa abstractC0466oa) {
        this.b.put(enumC0135bb, abstractC0466oa);
    }

    @Override // io.appmetrica.analytics.impl.Ff
    public final W8 a(int i) {
        LinkedList linkedList = new LinkedList();
        EnumC0135bb enumC0135bbA = EnumC0135bb.a(i);
        C0510q4 c0510q4 = this.c;
        if (c0510q4 != null) {
            c0510q4.a(enumC0135bbA, linkedList);
        }
        AbstractC0466oa abstractC0466oa = (AbstractC0466oa) this.b.get(enumC0135bbA);
        if (abstractC0466oa != null) {
            abstractC0466oa.a(linkedList);
        }
        return new V8(linkedList);
    }

    public final AbstractC0466oa a(EnumC0135bb enumC0135bb) {
        return (AbstractC0466oa) this.b.get(enumC0135bb);
    }
}

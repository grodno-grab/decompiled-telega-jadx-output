package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.ApiKeyUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.db.DBUtils;
import io.appmetrica.analytics.coreutils.internal.io.GZIPCompressor;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.networktasks.internal.DefaultNetworkResponseHandler;
import io.appmetrica.analytics.networktasks.internal.FullUrlFormer;
import io.appmetrica.analytics.networktasks.internal.RequestBodyEncrypter;
import io.appmetrica.analytics.networktasks.internal.RequestDataHolder;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import io.appmetrica.analytics.networktasks.internal.SendingDataTaskHelper;
import io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.uh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0622uh implements UnderlyingNetworkTask {
    public final X4 a;
    public final LinkedHashMap b;
    public C0388l7 c;
    public C0339j9 d;
    public final L6 e;
    public List f;
    public int g;
    public int h;
    public int i;
    public C0597th j;
    public final Z2 k;
    public final PublicLogger l;
    public final xo m;
    public final Ra n;
    public final Zg o;
    public final FullUrlFormer p;
    public final C0716yb q;
    public final RequestDataHolder r;
    public final ResponseDataHolder s;
    public final SendingDataTaskHelper t;
    public int u;
    public boolean v;

    public C0622uh(X4 x4, Zg zg, C0716yb c0716yb, FullUrlFormer<C0373kh> fullUrlFormer, RequestDataHolder requestDataHolder, ResponseDataHolder responseDataHolder, RequestBodyEncrypter requestBodyEncrypter) {
        this(x4, zg, c0716yb, fullUrlFormer, requestDataHolder, responseDataHolder, x4.i(), x4.p(), x4.u(), requestBodyEncrypter);
    }

    public final C0339j9 a(C0597th c0597th, List list, C0373kh c0373kh) {
        C0339j9 c0339j9 = new C0339j9();
        C0133b9 c0133b9 = new C0133b9();
        c0133b9.a = WrapUtils.getOrDefaultIfEmpty(this.c.b, c0373kh.getUuid());
        c0133b9.b = WrapUtils.getOrDefaultIfEmpty(this.c.a, c0373kh.getDeviceId());
        this.g = CodedOutputByteBufferNano.computeMessageSize(4, c0133b9) + this.g;
        c0339j9.b = c0133b9;
        C0479on c0479onC = C0441na.I.C();
        C0547rh c0547rh = new C0547rh(this, c0339j9);
        synchronized (c0479onC) {
            c0479onC.a.a(c0547rh);
        }
        c0339j9.a = (C0262g9[]) c0597th.a.toArray(new C0262g9[0]);
        c0339j9.c = a(c0597th.c);
        c0339j9.e = (String[]) list.toArray(new String[0]);
        Set set = c0373kh.x;
        String[] strArr = (String[]) set.toArray(new String[0]);
        c0339j9.f = new byte[strArr.length][];
        for (int i = 0; i < set.size(); i++) {
            c0339j9.f[i] = StringUtils.getUTF8Bytes(strArr[i]);
        }
        return c0339j9;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final String description() {
        return "ReportTask_" + ApiKeyUtils.createPartialApiKey(this.a.b.b);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final FullUrlFormer<?> getFullUrlFormer() {
        return this.p;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final RequestDataHolder getRequestDataHolder() {
        return this.r;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final ResponseDataHolder getResponseDataHolder() {
        return this.s;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final RetryPolicyConfig getRetryPolicyConfig() {
        return ((C0373kh) this.a.k.a()).getRetryPolicyConfig();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final SSLSocketFactory getSslSocketFactory() {
        ((Al) C0441na.I.z()).getClass();
        return null;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final boolean onCreateTask() {
        Cursor cursorRawQuery;
        int iOptInt;
        L6 l6 = this.a.e;
        l6.getClass();
        ArrayList arrayList = new ArrayList();
        l6.a.lock();
        try {
            SQLiteDatabase readableDatabase = l6.c.getReadableDatabase();
            if (readableDatabase != null) {
                cursorRawQuery = readableDatabase.rawQuery(AbstractC0610u5.b, null);
                while (cursorRawQuery.moveToNext()) {
                    try {
                        ContentValues contentValues = new ContentValues();
                        DatabaseUtils.cursorRowToContentValues(cursorRawQuery, contentValues);
                        arrayList.add(contentValues);
                    } catch (Throwable unused) {
                        try {
                            arrayList = new ArrayList();
                        } finally {
                            lo.a(cursorRawQuery);
                            l6.a.unlock();
                        }
                    }
                }
            } else {
                cursorRawQuery = null;
            }
        } catch (Throwable unused2) {
            cursorRawQuery = null;
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        ContentValues contentValues2 = (ContentValues) arrayList.get(0);
        this.b.clear();
        for (Map.Entry<String, Object> entry : contentValues2.valueSet()) {
            this.b.put(entry.getKey(), entry.getValue().toString());
        }
        String asString = contentValues2.getAsString("report_request_parameters");
        if (TextUtils.isEmpty(asString)) {
            C0388l7 c0388l7 = new C0388l7();
            this.c = c0388l7;
            this.o.c = c0388l7;
        } else {
            try {
                C0388l7 c0388l72 = new C0388l7(new C0238fb(asString));
                this.c = c0388l72;
                this.o.c = c0388l72;
            } catch (Throwable unused3) {
                C0388l7 c0388l73 = new C0388l7();
                this.c = c0388l73;
                this.o.c = c0388l73;
            }
        }
        C0373kh config = this.q.getConfig();
        List list = config.w;
        if (lo.a((Collection) list)) {
            return false;
        }
        this.p.setHosts(config.q);
        if (!config.u() || lo.a((Collection) this.p.getAllHosts())) {
            this.v = true;
            return false;
        }
        this.f = null;
        C0597th c0597thA = a(config);
        this.j = c0597thA;
        if (c0597thA.a.isEmpty()) {
            return false;
        }
        xo xoVar = this.m;
        synchronized (xoVar) {
            iOptInt = xoVar.a.a().optInt("report_request_id", -1);
        }
        int i = iOptInt + 1;
        this.u = i;
        this.o.e = i;
        C0339j9 c0339j9A = a(this.j, list, config);
        this.d = c0339j9A;
        this.f = this.j.b;
        this.t.prepareAndSetPostData(MessageNano.toByteArray(c0339j9A));
        return true;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onPerformRequest() {
        this.t.onPerformRequest();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onPostRequestComplete(boolean z) {
        String strA;
        if (z) {
            a(false);
        } else if (this.s.getResponseCode() == 400) {
            a(true);
        }
        if (z) {
            for (int i = 0; i < this.j.a.size(); i++) {
                for (C0210e9 c0210e9 : ((C0262g9) this.j.a.get(i)).c) {
                    if (c0210e9 != null && (strA = Qf.a(c0210e9)) != null) {
                        this.l.info(strA, new Object[0]);
                    }
                }
            }
        }
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final boolean onRequestComplete() {
        return this.t.isResponseValid();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onRequestError(Throwable th) {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onShouldNotExecute() {
        this.v = true;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onSuccessfulTaskFinished() {
        this.v = true;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskAdded() {
        ((C0361k5) this.a.p).d.set(false);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskFinished() {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskRemoved() {
        ((C0361k5) this.a.p).d.set(true);
        if (this.v) {
            ((C0361k5) this.a.p).f();
        }
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onUnsuccessfulTaskFinished() {
    }

    public C0622uh(X4 x4, Zg zg, C0716yb c0716yb, FullUrlFormer fullUrlFormer, RequestDataHolder requestDataHolder, ResponseDataHolder responseDataHolder, L6 l6, PublicLogger publicLogger, xo xoVar, RequestBodyEncrypter requestBodyEncrypter) {
        this(x4, publicLogger, l6, zg, xoVar, c0716yb, new Z2(1024000, "event value in ReportTask", publicLogger), AbstractC0681x1.a(), fullUrlFormer, requestDataHolder, responseDataHolder, requestBodyEncrypter);
    }

    public C0622uh(X4 x4, PublicLogger publicLogger, L6 l6, Zg zg, xo xoVar, C0716yb c0716yb, Z2 z2, Qj qj, FullUrlFormer fullUrlFormer, RequestDataHolder requestDataHolder, ResponseDataHolder responseDataHolder, RequestBodyEncrypter requestBodyEncrypter) {
        this.b = new LinkedHashMap();
        this.g = 0;
        this.h = 0;
        this.i = -1;
        this.v = false;
        this.t = new SendingDataTaskHelper(requestBodyEncrypter, new GZIPCompressor(), requestDataHolder, responseDataHolder, new DefaultNetworkResponseHandler());
        this.o = zg;
        this.a = x4;
        this.e = l6;
        this.l = publicLogger;
        this.k = z2;
        this.m = xoVar;
        this.q = c0716yb;
        this.n = qj;
        this.r = requestDataHolder;
        this.s = responseDataHolder;
        this.p = fullUrlFormer;
    }

    public static Y8[] a(JSONObject jSONObject) {
        int length = jSONObject.length();
        if (length <= 0) {
            return null;
        }
        Y8[] y8Arr = new Y8[length];
        Iterator<String> itKeys = jSONObject.keys();
        int i = 0;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Y8 y8 = new Y8();
                y8.a = next;
                y8.b = jSONObject.getString(next);
                y8Arr[i] = y8;
            } catch (Throwable unused) {
            }
            i++;
        }
        return y8Arr;
    }

    public final void a(boolean z) {
        xo xoVar = this.m;
        int i = this.u;
        synchronized (xoVar) {
            yo yoVar = xoVar.a;
            yoVar.a(yoVar.a().put("report_request_id", i));
        }
        C0262g9[] c0262g9Arr = this.d.a;
        for (int i2 = 0; i2 < c0262g9Arr.length; i2++) {
            try {
                C0262g9 c0262g9 = c0262g9Arr[i2];
                long jLongValue = ((Long) this.f.get(i2)).longValue();
                Vk vk = (Vk) Pf.b.get(c0262g9.b.c);
                if (vk == null) {
                    vk = Vk.FOREGROUND;
                }
                this.e.a(jLongValue, vk.a, c0262g9.c.length, z);
                Pf.a(c0262g9);
            } catch (Throwable unused) {
            }
        }
        L6 l6 = this.e;
        long jA = this.a.j.a();
        l6.b.lock();
        try {
            if (AbstractC0660w5.a.booleanValue()) {
                l6.c();
            }
            SQLiteDatabase writableDatabase = l6.c.getWritableDatabase();
            if (writableDatabase != null) {
                writableDatabase.delete("sessions", AbstractC0610u5.c, new String[]{String.valueOf(jA)});
            }
        } catch (Throwable unused2) {
        }
        l6.b.unlock();
    }

    public final C0597th a(C0373kh c0373kh) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList3 = new ArrayList();
        Cursor cursor = null;
        try {
            Cursor cursorA = a();
            if (cursorA != null) {
                JSONObject jSONObject2 = jSONObject;
                C0305i0 c0305i0 = null;
                while (cursorA.moveToNext() && this.h < 100) {
                    try {
                        ContentValues contentValues = new ContentValues();
                        DBUtils.cursorRowToContentValues(cursorA, contentValues);
                        C0562s7 model = new C0587t7(null, 1, null).toModel(contentValues);
                        Long l = model.a;
                        if (l != null) {
                            C0537r7 c0537r7 = model.d;
                            C0314i9 c0314i9A = Pf.a(c0537r7.a, c0537r7.b, c0537r7.c);
                            String locale = c0373kh.getLocale();
                            Vk vk = model.b;
                            C0236f9 c0236f9 = new C0236f9();
                            c0236f9.a = c0314i9A;
                            c0236f9.b = locale;
                            if (vk != null) {
                                Integer num = (Integer) Pf.a.get(vk);
                                c0236f9.c = num != null ? num.intValue() : 0;
                            }
                            int iComputeUInt64Size = this.g + CodedOutputByteBufferNano.computeUInt64Size(1, Long.MAX_VALUE);
                            this.g = iComputeUInt64Size;
                            int iComputeMessageSize = iComputeUInt64Size + CodedOutputByteBufferNano.computeMessageSize(2, c0236f9);
                            this.g = iComputeMessageSize;
                            if (iComputeMessageSize >= 250880) {
                                break;
                            }
                            C0572sh c0572shA = a(l.longValue(), c0236f9, c0373kh, arrayList3, arrayList.size());
                            if (c0572shA == null) {
                                continue;
                            } else {
                                if (c0305i0 == null) {
                                    c0305i0 = c0572shA.b;
                                } else if (!c0305i0.equals(c0572shA.b)) {
                                    break;
                                }
                                arrayList2.add(l);
                                arrayList.add(c0572shA.a);
                                if (!TextUtils.isEmpty(c0572shA.b.a)) {
                                    try {
                                        jSONObject2 = new JSONObject(c0572shA.b.a);
                                    } catch (Throwable unused) {
                                    }
                                }
                                if (c0572shA.c) {
                                    break;
                                }
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorA;
                        jSONObject = jSONObject2;
                        try {
                            arrayList3.add(th);
                        } finally {
                            lo.a(cursor);
                        }
                    }
                }
                jSONObject = jSONObject2;
            }
            lo.a(cursorA);
        } catch (Throwable th2) {
            th = th2;
        }
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            this.n.reportError("protobuf_serialization_error", (Throwable) it.next());
        }
        return new C0597th(arrayList, arrayList2, jSONObject);
    }

    public static C0305i0 a(ContentValues contentValues) {
        C0208e7 model = new C0234f7(null, 1, null).toModel(contentValues);
        return new C0305i0((String) WrapUtils.getOrDefault(model.g.g, ""), ((Long) WrapUtils.getOrDefault(model.g.h, 0L)).longValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.impl.C0572sh a(long r17, io.appmetrica.analytics.impl.C0236f9 r19, io.appmetrica.analytics.impl.C0373kh r20, java.util.ArrayList r21, int r22) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0622uh.a(long, io.appmetrica.analytics.impl.f9, io.appmetrica.analytics.impl.kh, java.util.ArrayList, int):io.appmetrica.analytics.impl.sh");
    }

    public final Cursor a() {
        SQLiteDatabase readableDatabase;
        L6 l6 = this.e;
        LinkedHashMap linkedHashMap = this.b;
        l6.a.lock();
        try {
            readableDatabase = l6.c.getReadableDatabase();
        } catch (Throwable unused) {
        }
        Cursor cursorQuery = readableDatabase != null ? readableDatabase.query("sessions", null, L6.a(linkedHashMap), L6.a(new String[]{Long.toString(0L)}, linkedHashMap), null, null, "id ASC", null) : null;
        l6.a.unlock();
        return cursorQuery;
    }

    public final Cursor a(long j, Vk vk) {
        SQLiteDatabase readableDatabase;
        L6 l6 = this.e;
        l6.a.lock();
        try {
            readableDatabase = l6.c.getReadableDatabase();
        } catch (Throwable unused) {
        }
        Cursor cursorQuery = readableDatabase != null ? readableDatabase.query("events", null, "session_id = ? AND session_type = ?", new String[]{Long.toString(j), Integer.toString(vk.a)}, null, null, "number_in_session ASC", null) : null;
        l6.a.unlock();
        return cursorQuery;
    }
}

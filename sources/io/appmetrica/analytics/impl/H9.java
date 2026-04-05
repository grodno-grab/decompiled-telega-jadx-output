package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.Map;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class H9 extends Rg {
    public final I9 b;

    public H9(X4 x4, TimeProvider timeProvider) {
        super(x4);
        this.b = new I9(x4, timeProvider);
    }

    @Override // io.appmetrica.analytics.impl.Rg
    public final boolean a(P5 p5) {
        long jOptLong;
        I9 i9 = this.b;
        B9 b9 = i9.a.t().B;
        Long lValueOf = b9 != null ? Long.valueOf(b9.a) : null;
        if (lValueOf != null) {
            xo xoVar = i9.a.t;
            synchronized (xoVar) {
                jOptLong = xoVar.a.a().optLong("external_attribution_window_start", -1L);
            }
            if (jOptLong < 0) {
                jOptLong = i9.b.currentTimeMillis();
                i9.a.t.a(jOptLong);
            }
            if (i9.b.currentTimeMillis() - jOptLong <= lValueOf.longValue()) {
                A9 a9 = (A9) MessageNano.mergeFrom(new A9(), p5.getValueBytes());
                int i = a9.a;
                String str = new String(a9.b, Charsets.UTF_8);
                String str2 = this.b.a.c.k().get(Integer.valueOf(i));
                if (str2 != null) {
                    try {
                        if (JsonUtils.isEqualTo(new JSONObject(str), new JSONObject(str2))) {
                            this.a.m.info("Ignoring attribution of type `" + K9.a(i) + "` with value `" + str + "` since it is not new", new Object[0]);
                            return true;
                        }
                    } catch (Throwable unused) {
                    }
                }
                I9 i92 = this.b;
                Map<Integer, String> mapK = i92.a.c.k();
                mapK.put(Integer.valueOf(i), str);
                i92.a.c.b(mapK);
                this.a.m.info("Handling attribution of type `" + K9.a(i) + '`', new Object[0]);
                return false;
            }
        }
        this.a.m.info("Ignoring attribution since out of collecting interval", new Object[0]);
        return true;
    }
}

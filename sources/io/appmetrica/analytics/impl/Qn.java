package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class Qn {
    public final Gn a;
    public final V b;
    public final List c;
    public final String d;
    public final String e;
    public final Map f;
    public final String g;
    public final Boolean h;

    public Qn(Gn gn, V v, ArrayList arrayList, String str, String str2, Map map, String str3, Boolean bool) {
        this.a = gn;
        this.b = v;
        this.c = arrayList;
        this.d = str;
        this.e = str2;
        this.f = map;
        this.g = str3;
        this.h = bool;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        Gn gn = this.a;
        if (gn != null) {
            for (Dl dl : gn.c) {
                sb.append("at " + dl.a + "." + dl.e + "(" + dl.b + StringUtils.PROCESS_POSTFIX_DELIMITER + dl.c + StringUtils.PROCESS_POSTFIX_DELIMITER + dl.d + ")\n");
            }
        }
        return "UnhandledException{exception=" + this.a + "\n" + sb.toString() + '}';
    }
}

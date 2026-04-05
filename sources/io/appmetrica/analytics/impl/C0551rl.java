package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.rl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0551rl {
    public final Cc a;
    public final Bc b;

    public C0551rl(PublicLogger publicLogger, String str) {
        this(new Cc(str, publicLogger), new Bc(str, publicLogger));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized boolean a(Fc fc, String str, String str2) {
        try {
            int size = fc.size();
            int i = this.a.c.a;
            if (size < i || (i == fc.size() && fc.containsKey(str))) {
                this.b.getClass();
                int length = fc.a;
                if (str2 != null) {
                    length += str2.length();
                }
                if (fc.containsKey(str)) {
                    String str3 = (String) fc.get(str);
                    if (str3 != null) {
                        length -= str3.length();
                    }
                } else {
                    length += str.length();
                }
                if (length <= 4500) {
                    fc.put(str, str2);
                    return true;
                }
                Bc bc = this.b;
                bc.b.warning("The %s has reached the total size limit that equals %d symbols. Item with key %s will be ignored", bc.a, 4500, str);
            } else {
                Cc cc = this.a;
                cc.d.warning("The %s has reached the limit of %d items. Item with key %s will be ignored", cc.e, Integer.valueOf(cc.c.a), str);
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean b(Fc fc, String str, String str2) {
        if (fc == null) {
            return false;
        }
        String strA = this.a.a.a(str);
        String strA2 = this.a.b.a(str2);
        if (!fc.containsKey(strA)) {
            if (strA2 != null) {
                return a(fc, strA, strA2);
            }
            return false;
        }
        String str3 = (String) fc.get(strA);
        if (strA2 == null || !strA2.equals(str3)) {
            return a(fc, strA, strA2);
        }
        return false;
    }

    public C0551rl(Cc cc, Bc bc) {
        this.a = cc;
        this.b = bc;
    }
}

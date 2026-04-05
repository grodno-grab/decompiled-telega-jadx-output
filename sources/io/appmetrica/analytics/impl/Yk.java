package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes4.dex */
public final class Yk {
    public final InterfaceC0358k2 a;

    public Yk(InterfaceC0358k2 interfaceC0358k2) {
        this.a = interfaceC0358k2;
    }

    public final ArrayList a(Iterable iterable) {
        String hexString;
        String strA;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                strA = this.a.a(str);
            } catch (NoSuchAlgorithmException unused) {
            }
            if (strA == null || (hexString = StringUtils.toHexString(MessageDigest.getInstance("SHA-256").digest(strA.getBytes(Charsets.UTF_8)))) == null) {
                PublicLogger.Companion.getAnonymousInstance().info("Input " + str + " is not a valid data", new Object[0]);
                hexString = null;
            }
            if (hexString != null) {
                arrayList.add(hexString);
            }
        }
        return arrayList;
    }
}

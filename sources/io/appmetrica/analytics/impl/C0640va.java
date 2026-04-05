package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.va, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0640va extends C2 {
    public final C0565sa b;
    public final C0565sa c;
    public final C0615ua d;

    public C0640va(int i, int i2, int i3) {
        this(i, new C0565sa(i2), new C0565sa(i3));
    }

    public C0640va(int i, C0565sa c0565sa, C0565sa c0565sa2) {
        super(i);
        this.d = new C0615ua();
        this.b = c0565sa;
        this.c = c0565sa2;
    }

    @Override // io.appmetrica.analytics.impl.C2, io.appmetrica.analytics.impl.InterfaceC0590ta
    public final Mn a(Map<String, String> map) {
        HashMap map2;
        int bytesTruncated;
        int i = 0;
        if (map != null) {
            map2 = new HashMap();
            Set<Map.Entry<String, String>> setEntrySet = map.entrySet();
            Map.Entry[] entryArr = (Map.Entry[]) setEntrySet.toArray(new Map.Entry[setEntrySet.size()]);
            Arrays.sort(entryArr, this.d);
            int length = entryArr.length;
            bytesTruncated = 0;
            int i2 = 0;
            boolean z = false;
            int i3 = 0;
            while (i < length) {
                Map.Entry entry = entryArr[i];
                Mn mnA = this.b.a((String) entry.getKey());
                Mn mnA2 = this.c.a((String) entry.getValue());
                int utf8BytesLength = StringUtils.getUtf8BytesLength((String) entry.getValue()) + StringUtils.getUtf8BytesLength((String) entry.getKey());
                int utf8BytesLength2 = StringUtils.getUtf8BytesLength((String) mnA2.a) + StringUtils.getUtf8BytesLength((String) mnA.a);
                if (z || utf8BytesLength2 + i3 > this.a) {
                    i2++;
                    bytesTruncated += utf8BytesLength;
                    z = true;
                } else {
                    bytesTruncated = mnA2.b.getBytesTruncated() + mnA.b.getBytesTruncated() + bytesTruncated;
                    int utf8BytesLength3 = StringUtils.getUtf8BytesLength((String) mnA2.a) + StringUtils.getUtf8BytesLength((String) mnA.a) + i3;
                    map2.put((String) mnA.a, (String) mnA2.a);
                    i3 = utf8BytesLength3;
                }
                i++;
            }
            i = i2;
        } else {
            map2 = null;
            bytesTruncated = 0;
        }
        return new Mn(map2, new C0435n4(i, bytesTruncated));
    }
}

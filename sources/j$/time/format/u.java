package j$.time.format;

import java.lang.ref.SoftReference;
import java.text.DateFormatSymbols;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
final class u extends t {
    private static final ConcurrentHashMap i = new ConcurrentHashMap();
    private final TextStyle e;
    private final boolean f;
    private final HashMap g;
    private final HashMap h;

    u(TextStyle textStyle, boolean z) {
        super(j$.time.temporal.q.f(), "ZoneText(" + textStyle + ")");
        this.g = new HashMap();
        this.h = new HashMap();
        Objects.requireNonNull(textStyle, "textStyle");
        this.e = textStyle;
        this.f = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f5  */
    @Override // j$.time.format.t, j$.time.format.InterfaceC0796f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean q(j$.time.format.z r14, java.lang.StringBuilder r15) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.format.u.q(j$.time.format.z, java.lang.StringBuilder):boolean");
    }

    @Override // j$.time.format.t
    protected final n a(w wVar) {
        n nVarF;
        TextStyle textStyle = TextStyle.NARROW;
        TextStyle textStyle2 = this.e;
        if (textStyle2 == textStyle) {
            return super.a(wVar);
        }
        Locale localeI = wVar.i();
        boolean zK = wVar.k();
        Set setA = j$.time.zone.i.a();
        int size = setA.size();
        HashMap map = zK ? this.g : this.h;
        Map.Entry entry = (Map.Entry) map.get(localeI);
        if (entry == null || ((Integer) entry.getKey()).intValue() != size || (nVarF = (n) ((SoftReference) entry.getValue()).get()) == null) {
            nVarF = n.f(wVar);
            String[][] zoneStrings = DateFormatSymbols.getInstance(localeI).getZoneStrings();
            int length = zoneStrings.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                String[] strArr = zoneStrings[i2];
                String str = strArr[0];
                if (setA.contains(str)) {
                    nVarF.a(str, str);
                    String strA = H.a(str, localeI);
                    for (int i3 = textStyle2 != TextStyle.FULL ? 2 : 1; i3 < strArr.length; i3 += 2) {
                        nVarF.a(strArr[i3], strA);
                    }
                }
                i2++;
            }
            map.put(localeI, new AbstractMap.SimpleImmutableEntry(Integer.valueOf(size), new SoftReference(nVarF)));
        }
        return nVarF;
    }
}

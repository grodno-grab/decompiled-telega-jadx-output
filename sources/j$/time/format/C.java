package j$.time.format;

import java.text.DateFormatSymbols;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
class C {
    private static final ConcurrentHashMap a = new ConcurrentHashMap(16, 0.75f, 2);
    private static final Comparator b = new A();
    private static final C c = new C();
    public static final /* synthetic */ int d = 0;

    static C c() {
        return c;
    }

    public String e(j$.time.temporal.p pVar, long j, TextStyle textStyle, Locale locale) {
        Object objB = b(pVar, locale);
        if (objB instanceof B) {
            return ((B) objB).a(j, textStyle);
        }
        return null;
    }

    public String d(j$.time.chrono.k kVar, j$.time.temporal.p pVar, long j, TextStyle textStyle, Locale locale) {
        if (kVar == j$.time.chrono.r.d || !(pVar instanceof j$.time.temporal.a)) {
            return e(pVar, j, textStyle, locale);
        }
        return null;
    }

    public Iterator g(j$.time.temporal.p pVar, TextStyle textStyle, Locale locale) {
        Object objB = b(pVar, locale);
        if (objB instanceof B) {
            return ((B) objB).b(textStyle);
        }
        return null;
    }

    public Iterator f(j$.time.chrono.k kVar, j$.time.temporal.p pVar, TextStyle textStyle, Locale locale) {
        if (kVar == j$.time.chrono.r.d || !(pVar instanceof j$.time.temporal.a)) {
            return g(pVar, textStyle, locale);
        }
        return null;
    }

    private static Object b(j$.time.temporal.p pVar, Locale locale) {
        Object b2;
        AbstractMap.SimpleImmutableEntry simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(pVar, locale);
        ConcurrentHashMap concurrentHashMap = a;
        Object obj = concurrentHashMap.get(simpleImmutableEntry);
        if (obj != null) {
            return obj;
        }
        HashMap map = new HashMap();
        if (pVar == j$.time.temporal.a.ERA) {
            DateFormatSymbols dateFormatSymbols = DateFormatSymbols.getInstance(locale);
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            String[] eras = dateFormatSymbols.getEras();
            for (int i = 0; i < eras.length; i++) {
                if (!eras[i].isEmpty()) {
                    long j = i;
                    map2.put(Long.valueOf(j), eras[i]);
                    Long lValueOf = Long.valueOf(j);
                    String str = eras[i];
                    map3.put(lValueOf, str.substring(0, Character.charCount(str.codePointAt(0))));
                }
            }
            if (!map2.isEmpty()) {
                map.put(TextStyle.FULL, map2);
                map.put(TextStyle.SHORT, map2);
                map.put(TextStyle.NARROW, map3);
            }
            b2 = new B(map);
        } else if (pVar == j$.time.temporal.a.MONTH_OF_YEAR) {
            j$.time.c.e(map, DateFormatSymbols.getInstance(locale), locale);
            b2 = new B(map);
        } else if (pVar == j$.time.temporal.a.DAY_OF_WEEK) {
            j$.time.c.d(map, DateFormatSymbols.getInstance(locale), locale);
            b2 = new B(map);
        } else if (pVar == j$.time.temporal.a.AMPM_OF_DAY) {
            DateFormatSymbols dateFormatSymbols2 = DateFormatSymbols.getInstance(locale);
            HashMap map4 = new HashMap();
            HashMap map5 = new HashMap();
            String[] amPmStrings = dateFormatSymbols2.getAmPmStrings();
            for (int i2 = 0; i2 < amPmStrings.length; i2++) {
                if (!amPmStrings[i2].isEmpty()) {
                    long j2 = i2;
                    map4.put(Long.valueOf(j2), amPmStrings[i2]);
                    Long lValueOf2 = Long.valueOf(j2);
                    String str2 = amPmStrings[i2];
                    map5.put(lValueOf2, str2.substring(0, Character.charCount(str2.codePointAt(0))));
                }
            }
            if (!map4.isEmpty()) {
                map.put(TextStyle.FULL, map4);
                map.put(TextStyle.SHORT, map4);
                map.put(TextStyle.NARROW, map5);
            }
            b2 = new B(map);
        } else {
            b2 = "";
        }
        concurrentHashMap.putIfAbsent(simpleImmutableEntry, b2);
        return concurrentHashMap.get(simpleImmutableEntry);
    }
}

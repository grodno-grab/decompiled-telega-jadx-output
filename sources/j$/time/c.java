package j$.time;

import j$.time.format.TextStyle;
import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class c {
    public static /* synthetic */ List c(Object[] objArr) {
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static void e(HashMap map, DateFormatSymbols dateFormatSymbols, Locale locale) {
        int length = dateFormatSymbols.getMonths().length;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (long j = 1; j <= length; j++) {
            String strB = b(j, "LLLL", locale);
            linkedHashMap.put(Long.valueOf(j), strB);
            linkedHashMap2.put(Long.valueOf(j), strB.substring(0, Character.charCount(strB.codePointAt(0))));
            linkedHashMap3.put(Long.valueOf(j), b(j, "LLL", locale));
        }
        if (length > 0) {
            map.put(TextStyle.FULL_STANDALONE, linkedHashMap);
            map.put(TextStyle.NARROW_STANDALONE, linkedHashMap2);
            map.put(TextStyle.SHORT_STANDALONE, linkedHashMap3);
            map.put(TextStyle.FULL, linkedHashMap);
            map.put(TextStyle.NARROW, linkedHashMap2);
            map.put(TextStyle.SHORT, linkedHashMap3);
        }
    }

    private static String b(long j, String str, Locale locale) {
        TimeZone timeZone = TimeZone.getTimeZone("UTC");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, locale);
        simpleDateFormat.setTimeZone(timeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(timeZone);
        calendar.set(0, (int) j, 0, 0, 0, 0);
        return simpleDateFormat.format(calendar.getTime());
    }

    public static void d(HashMap map, DateFormatSymbols dateFormatSymbols, Locale locale) {
        String strSubstring;
        int length = dateFormatSymbols.getWeekdays().length;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        boolean z = locale == Locale.SIMPLIFIED_CHINESE || locale == Locale.TRADITIONAL_CHINESE;
        for (long j = 1; j <= length; j++) {
            String strA = a(j, "cccc", locale);
            linkedHashMap.put(Long.valueOf(j), strA);
            Long lValueOf = Long.valueOf(j);
            if (!z) {
                strSubstring = strA.substring(0, Character.charCount(strA.codePointAt(0)));
            } else {
                strSubstring = new StringBuilder().appendCodePoint(strA.codePointBefore(strA.length())).toString();
            }
            linkedHashMap2.put(lValueOf, strSubstring);
            linkedHashMap3.put(Long.valueOf(j), a(j, "ccc", locale));
        }
        if (length > 0) {
            map.put(TextStyle.FULL_STANDALONE, linkedHashMap);
            map.put(TextStyle.NARROW_STANDALONE, linkedHashMap2);
            map.put(TextStyle.SHORT_STANDALONE, linkedHashMap3);
            map.put(TextStyle.FULL, linkedHashMap);
            map.put(TextStyle.NARROW, linkedHashMap2);
            map.put(TextStyle.SHORT, linkedHashMap3);
        }
    }

    private static String a(long j, String str, Locale locale) {
        TimeZone timeZone = TimeZone.getTimeZone("UTC");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, locale);
        simpleDateFormat.setTimeZone(timeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(timeZone);
        calendar.set(2016, 1, (int) j, 0, 0, 0);
        return simpleDateFormat.format(calendar.getTime());
    }
}

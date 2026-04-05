package ru.ok.android.webrtc.utils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.RTCStatistics;
import ru.ok.android.webrtc.StatKeys;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CodecPreferenceUtils {
    public static f a(boolean z, String[] strArr, RTCLog rTCLog) {
        int iFindMediaDescriptionLine = findMediaDescriptionLine(z, strArr);
        if (iFindMediaDescriptionLine == -1) {
            rTCLog.log("CodecPrefUtil", "parseMSection: didn't find section: ".concat(z ? "m=audio" : "m=video"));
            return null;
        }
        f fVarA = f.a(strArr[iFindMediaDescriptionLine], iFindMediaDescriptionLine);
        if (fVarA == null) {
            rTCLog.log("CodecPrefUtil", "parseMSection: failed to parse line: ".concat(z ? "m=audio" : "m=video"));
            return null;
        }
        while (true) {
            iFindMediaDescriptionLine++;
            if (iFindMediaDescriptionLine >= strArr.length || strArr[iFindMediaDescriptionLine].startsWith("m=")) {
                break;
            }
            fVarA.b(strArr[iFindMediaDescriptionLine], iFindMediaDescriptionLine);
        }
        return fVarA;
    }

    public static void dumpCodecs(String str, boolean z, RTCLog rTCLog) {
        String[] strArrSplit = str.split("\r\n");
        f fVarA = a(true, strArrSplit, rTCLog);
        if (fVarA == null) {
            rTCLog.log("CodecPrefUtil", "dumpCodecs: failed to parse m=audio line");
        } else {
            rTCLog.log("CodecPrefUtil", "dumpCodecs: m=audio section priority:");
            Iterator it = fVarA.d.entrySet().iterator();
            while (it.hasNext()) {
                rTCLog.log("CodecPrefUtil", "dumpCodecs: " + ((e) ((Map.Entry) it.next()).getValue()).b);
            }
        }
        f fVarA2 = a(false, strArrSplit, rTCLog);
        if (fVarA2 == null) {
            rTCLog.log("CodecPrefUtil", "dumpCodecs: failed to parse m=video line");
            return;
        }
        rTCLog.log("CodecPrefUtil", "dumpCodecs: m=video section priority:");
        Iterator it2 = fVarA2.d.entrySet().iterator();
        while (it2.hasNext()) {
            rTCLog.log("CodecPrefUtil", "dumpCodecs: " + ((e) ((Map.Entry) it2.next()).getValue()).b);
        }
    }

    public static int findMediaDescriptionLine(boolean z, String[] strArr) {
        String str = z ? "m=audio " : "m=video ";
        for (int i = 0; i < strArr.length; i++) {
            if (strArr[i].startsWith(str)) {
                return i;
            }
        }
        return -1;
    }

    public static boolean hasAnyCodec(String str, List list, boolean z, RTCLog rTCLog) {
        f fVarA = a(z, str.split("\r\n"), rTCLog);
        return fVarA != null && fVarA.a(list);
    }

    public static String preferCodec2(String str, List list, String str2, RTCStatistics rTCStatistics, RTCLog rTCLog) {
        String[] strArrSplit = str.split("\r\n");
        String str3 = "m=" + str2;
        int i = 0;
        while (true) {
            if (i >= strArrSplit.length) {
                i = -1;
                break;
            }
            if (strArrSplit[i].startsWith(str3)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            a(rTCStatistics, rTCLog, "failed to find " + str3 + " line in sdp");
            return str;
        }
        f fVarA = f.a(strArrSplit[i], i);
        if (fVarA == null) {
            a(rTCStatistics, rTCLog, "failed to parse " + str3 + " line");
            return str;
        }
        for (int i2 = i + 1; i2 < strArrSplit.length && !strArrSplit[i2].startsWith(str3); i2++) {
            fVarA.b(strArrSplit[i2], i2);
        }
        if (!fVarA.a(list)) {
            a(rTCStatistics, rTCLog, "failed to find any desired codecs");
            return str;
        }
        StringBuilder sb = new StringBuilder();
        int i3 = fVarA.c;
        boolean z = false;
        for (int i4 = 0; i4 < strArrSplit.length; i4++) {
            if (i4 == i3) {
                fVarA.b(sb, list, false);
            } else if (i4 != fVarA.c && !fVarA.a.contains(Integer.valueOf(i4))) {
                sb.append(strArrSplit[i4]);
                sb.append("\r\n");
            } else if (!z) {
                fVarA.a(sb, list, false);
                z = true;
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0031 A[PHI: r2
      0x0031: PHI (r2v1 ru.ok.android.webrtc.utils.f) = (r2v0 ru.ok.android.webrtc.utils.f), (r2v3 ru.ok.android.webrtc.utils.f), (r2v3 ru.ok.android.webrtc.utils.f) binds: [B:12:0x001f, B:14:0x0025, B:17:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String preferCodec3(java.lang.String r10, boolean r11, java.util.List r12, java.util.List r13, ru.ok.android.webrtc.RTCStatistics r14, ru.ok.android.webrtc.RTCLog r15) {
        /*
            java.lang.String r14 = "\r\n"
            java.lang.String[] r0 = r10.split(r14)
            r1 = 1
            r2 = 0
            r3 = 0
            if (r12 == 0) goto L1d
            ru.ok.android.webrtc.utils.f r4 = a(r1, r0, r15)
            if (r4 == 0) goto L1b
            boolean r5 = r4.a(r12)
            if (r5 != 0) goto L19
            if (r11 == 0) goto L1b
        L19:
            r5 = r1
            goto L1f
        L1b:
            r5 = r3
            goto L1f
        L1d:
            r4 = r2
            goto L1b
        L1f:
            if (r13 == 0) goto L31
            ru.ok.android.webrtc.utils.f r2 = a(r3, r0, r15)
            if (r2 == 0) goto L31
            boolean r15 = r2.a(r13)
            if (r15 != 0) goto L2f
            if (r11 == 0) goto L31
        L2f:
            r15 = r1
            goto L32
        L31:
            r15 = r3
        L32:
            if (r5 != 0) goto L37
            if (r15 != 0) goto L37
            return r10
        L37:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r6 = r3
            r7 = r6
        L3e:
            int r8 = r0.length
            if (r3 >= r8) goto L8a
            if (r5 == 0) goto L60
            int r8 = r4.c
            if (r3 != r8) goto L4b
            r4.b(r10, r12, r11)
            goto L87
        L4b:
            if (r3 == r8) goto L59
            java.util.HashSet r8 = r4.a
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
            boolean r8 = r8.contains(r9)
            if (r8 == 0) goto L60
        L59:
            if (r6 != 0) goto L87
            r4.a(r10, r12, r11)
            r6 = r1
            goto L87
        L60:
            if (r15 == 0) goto L7f
            int r8 = r2.c
            if (r3 != r8) goto L6a
            r2.b(r10, r13, r11)
            goto L87
        L6a:
            if (r3 == r8) goto L78
            java.util.HashSet r8 = r2.a
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
            boolean r8 = r8.contains(r9)
            if (r8 == 0) goto L7f
        L78:
            if (r7 != 0) goto L87
            r2.a(r10, r13, r11)
            r7 = r1
            goto L87
        L7f:
            r8 = r0[r3]
            r10.append(r8)
            r10.append(r14)
        L87:
            int r3 = r3 + 1
            goto L3e
        L8a:
            java.lang.String r10 = r10.toString()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.webrtc.utils.CodecPreferenceUtils.preferCodec3(java.lang.String, boolean, java.util.List, java.util.List, ru.ok.android.webrtc.RTCStatistics, ru.ok.android.webrtc.RTCLog):java.lang.String");
    }

    public static String addFmtpParam(String str, String str2, String str3, String str4, String str5, boolean z, RTCStatistics rTCStatistics, RTCLog rTCLog) {
        String str6;
        String str7;
        int i;
        String string;
        d dVar;
        int iIndexOf;
        String strSubstring;
        String[] strArrSplit = str.split("\r\n");
        String str8 = "m=" + str3;
        int i2 = 0;
        while (true) {
            if (i2 >= strArrSplit.length) {
                i2 = -1;
                break;
            }
            if (strArrSplit[i2].startsWith(str8)) {
                break;
            }
            i2++;
        }
        if (i2 == -1) {
            a(rTCStatistics, rTCLog, "failed to find " + str8 + " line in sdp");
            return str;
        }
        f fVarA = f.a(strArrSplit[i2], i2);
        if (fVarA == null) {
            a(rTCStatistics, rTCLog, "failed to parse " + str8 + " line");
            return str;
        }
        for (int i3 = i2 + 1; i3 < strArrSplit.length && !strArrSplit[i3].startsWith(str8); i3++) {
            fVarA.b(strArrSplit[i3], i3);
        }
        if (fVarA.a(str2).isEmpty()) {
            a(rTCStatistics, rTCLog, "failed to find desired codec");
            return str;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListA = fVarA.a(str2);
        int size = arrayListA.size();
        int i4 = 0;
        String str9 = null;
        String str10 = null;
        while (i4 < size) {
            Object obj = arrayListA.get(i4);
            i4++;
            e eVar = (e) obj;
            str10 = eVar.a;
            ArrayList arrayList2 = eVar.c;
            int size2 = arrayList2.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                String str11 = (String) obj2;
                arrayList.add(str11);
                if (str11.startsWith("a=fmtp:")) {
                    str9 = str11;
                }
            }
        }
        if (str10 == null) {
            a(rTCStatistics, rTCLog, "failed to find desired lines");
            return str;
        }
        if (str9 != null) {
            if (str9.startsWith("a=fmtp:") && (iIndexOf = str9.indexOf(32, 6)) >= 0) {
                String strSubstring2 = str9.substring(0, iIndexOf);
                String strSubstring3 = str9.substring(iIndexOf + 1);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String[] strArrSplit2 = strSubstring3.split(";");
                int length = strArrSplit2.length;
                int i6 = 0;
                while (i6 < length) {
                    String strTrim = strArrSplit2[i6].trim();
                    String[] strArr = strArrSplit2;
                    int iIndexOf2 = strTrim.indexOf(61);
                    if (iIndexOf2 < 0) {
                        strSubstring = null;
                    } else {
                        String strSubstring4 = strTrim.substring(0, iIndexOf2);
                        strSubstring = strTrim.substring(iIndexOf2 + 1);
                        strTrim = strSubstring4;
                    }
                    linkedHashMap.put(strTrim, strSubstring);
                    i6++;
                    strArrSplit2 = strArr;
                }
                i = 0;
                dVar = new d(strSubstring2, linkedHashMap);
            } else {
                i = 0;
                dVar = null;
            }
            if (dVar != null) {
                str6 = "a=fmtp:";
                str7 = str9;
                string = dVar.a(str4, str5, z, rTCStatistics, rTCLog) ? dVar.toString() : null;
            }
            return str;
        }
        str6 = "a=fmtp:";
        str7 = str9;
        i = 0;
        StringBuilder sb = new StringBuilder();
        if (string == null) {
            int i7 = i;
            while (i7 < strArrSplit.length) {
                String str12 = strArrSplit[i7];
                sb.append(str12);
                sb.append("\r\n");
                int i8 = i7 + 1;
                int i9 = i8 < strArrSplit.length ? 1 : i;
                if (arrayList.contains(str12) && (i9 == 0 || !arrayList.contains(strArrSplit[i8]))) {
                    d dVar2 = new d(str6.concat(str10), null);
                    if (dVar2.a(str4, str5, true, rTCStatistics, rTCLog)) {
                        sb.append(dVar2);
                        sb.append("\r\n");
                    }
                }
                i7 = i8;
            }
        } else {
            int length2 = strArrSplit.length;
            for (int i10 = i; i10 < length2; i10++) {
                String str13 = strArrSplit[i10];
                if (str13.equals(str7)) {
                    sb.append(string);
                } else {
                    sb.append(str13);
                }
                sb.append("\r\n");
            }
        }
        return sb.toString();
    }

    public static void a(RTCStatistics rTCStatistics, RTCLog rTCLog, String str) {
        rTCStatistics.log(StatKeys.callPreferH264Sdp, "fail", (String) null);
        rTCLog.log("CodecPrefUtil", str);
    }
}

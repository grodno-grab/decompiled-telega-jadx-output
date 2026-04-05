package org.telegram.PhoneFormat;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.FileLog;

/* JADX INFO: loaded from: classes4.dex */
public class PhoneFormat {
    private static volatile PhoneFormat Instance;
    public ByteBuffer buffer;
    public HashMap callingCodeCountries;
    public HashMap callingCodeData;
    public HashMap callingCodeOffsets;
    public HashMap countryCallingCode;
    public byte[] data;
    public String defaultCallingCode;
    public String defaultCountry;
    private boolean initialzed = false;

    public static PhoneFormat getInstance() {
        PhoneFormat phoneFormat = Instance;
        if (phoneFormat == null) {
            synchronized (PhoneFormat.class) {
                try {
                    phoneFormat = Instance;
                    if (phoneFormat == null) {
                        phoneFormat = new PhoneFormat();
                        Instance = phoneFormat;
                    }
                } finally {
                }
            }
        }
        return phoneFormat;
    }

    public static String strip(String str) {
        StringBuilder sb = new StringBuilder(str);
        for (int length = sb.length() - 1; length >= 0; length--) {
            if (!"0123456789+*#".contains(sb.substring(length, length + 1))) {
                sb.deleteCharAt(length);
            }
        }
        return sb.toString();
    }

    public static String stripExceptNumbers(String str, boolean z) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(str);
        String str2 = z ? "0123456789+" : "0123456789";
        for (int length = sb.length() - 1; length >= 0; length--) {
            if (!str2.contains(sb.substring(length, length + 1))) {
                sb.deleteCharAt(length);
            }
        }
        return sb.toString();
    }

    public static String stripExceptNumbers(String str) {
        return stripExceptNumbers(str, false);
    }

    public PhoneFormat() throws Throwable {
        init(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void init(java.lang.String r9) throws java.lang.Throwable {
        /*
            r8 = this;
            r0 = 0
            android.content.Context r1 = org.telegram.messenger.ApplicationLoader.applicationContext     // Catch: java.lang.Throwable -> L91 java.lang.Exception -> L94
            android.content.res.AssetManager r1 = r1.getAssets()     // Catch: java.lang.Throwable -> L91 java.lang.Exception -> L94
            java.lang.String r2 = "PhoneFormats.dat"
            java.io.InputStream r1 = r1.open(r2)     // Catch: java.lang.Throwable -> L91 java.lang.Exception -> L94
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L8a java.lang.Exception -> L8f
            r2.<init>()     // Catch: java.lang.Throwable -> L8a java.lang.Exception -> L8f
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r3 = new byte[r0]     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
        L16:
            r4 = 0
            int r5 = r1.read(r3, r4, r0)     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
            r6 = -1
            if (r5 == r6) goto L27
            r2.write(r3, r4, r5)     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
            goto L16
        L22:
            r9 = move-exception
            goto Lb0
        L25:
            r9 = move-exception
            goto L88
        L27:
            byte[] r0 = r2.toByteArray()     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
            r8.data = r0     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r0)     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
            r8.buffer = r0     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
            r0.order(r3)     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
            r2.close()     // Catch: java.lang.Exception -> L3c
            goto L40
        L3c:
            r0 = move-exception
            org.telegram.messenger.FileLog.e(r0)
        L40:
            r1.close()     // Catch: java.lang.Exception -> L44
            goto L48
        L44:
            r0 = move-exception
            org.telegram.messenger.FileLog.e(r0)
        L48:
            if (r9 == 0) goto L53
            int r0 = r9.length()
            if (r0 == 0) goto L53
            r8.defaultCountry = r9
            goto L61
        L53:
            java.util.Locale r9 = java.util.Locale.getDefault()
            java.lang.String r9 = r9.getCountry()
            java.lang.String r9 = r9.toLowerCase()
            r8.defaultCountry = r9
        L61:
            java.util.HashMap r9 = new java.util.HashMap
            r0 = 255(0xff, float:3.57E-43)
            r9.<init>(r0)
            r8.callingCodeOffsets = r9
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>(r0)
            r8.callingCodeCountries = r9
            java.util.HashMap r9 = new java.util.HashMap
            r1 = 10
            r9.<init>(r1)
            r8.callingCodeData = r9
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>(r0)
            r8.countryCallingCode = r9
            r8.parseDataHeader()
            r9 = 1
            r8.initialzed = r9
            return
        L88:
            r0 = r2
            goto L96
        L8a:
            r9 = move-exception
            r7 = r1
            r1 = r0
            r0 = r7
            goto Lae
        L8f:
            r9 = move-exception
            goto L96
        L91:
            r9 = move-exception
            r1 = r0
            goto Lae
        L94:
            r9 = move-exception
            r1 = r0
        L96:
            r9.printStackTrace()     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto La3
            r0.close()     // Catch: java.lang.Exception -> L9f
            goto La3
        L9f:
            r9 = move-exception
            org.telegram.messenger.FileLog.e(r9)
        La3:
            if (r1 == 0) goto Lad
            r1.close()     // Catch: java.lang.Exception -> La9
            goto Lad
        La9:
            r9 = move-exception
            org.telegram.messenger.FileLog.e(r9)
        Lad:
            return
        Lae:
            r2 = r1
            r1 = r0
        Lb0:
            if (r2 == 0) goto Lba
            r2.close()     // Catch: java.lang.Exception -> Lb6
            goto Lba
        Lb6:
            r0 = move-exception
            org.telegram.messenger.FileLog.e(r0)
        Lba:
            if (r1 == 0) goto Lc4
            r1.close()     // Catch: java.lang.Exception -> Lc0
            goto Lc4
        Lc0:
            r0 = move-exception
            org.telegram.messenger.FileLog.e(r0)
        Lc4:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.PhoneFormat.PhoneFormat.init(java.lang.String):void");
    }

    public CallingCodeInfo findCallingCodeInfo(String str) {
        CallingCodeInfo callingCodeInfo = null;
        int i = 0;
        while (i < 3 && i < str.length()) {
            i++;
            callingCodeInfo = callingCodeInfo(str.substring(0, i));
            if (callingCodeInfo != null) {
                break;
            }
        }
        return callingCodeInfo;
    }

    public String format(String str) {
        if (!this.initialzed) {
            return str;
        }
        try {
            String strStrip = strip(str);
            if (strStrip.startsWith("+")) {
                String strSubstring = strStrip.substring(1);
                CallingCodeInfo callingCodeInfoFindCallingCodeInfo = findCallingCodeInfo(strSubstring);
                if (callingCodeInfoFindCallingCodeInfo == null) {
                    return str;
                }
                return "+" + callingCodeInfoFindCallingCodeInfo.format(strSubstring);
            }
            CallingCodeInfo callingCodeInfo = callingCodeInfo(this.defaultCallingCode);
            if (callingCodeInfo == null) {
                return str;
            }
            String strMatchingAccessCode = callingCodeInfo.matchingAccessCode(strStrip);
            if (strMatchingAccessCode != null) {
                String strSubstring2 = strStrip.substring(strMatchingAccessCode.length());
                CallingCodeInfo callingCodeInfoFindCallingCodeInfo2 = findCallingCodeInfo(strSubstring2);
                if (callingCodeInfoFindCallingCodeInfo2 != null) {
                    strSubstring2 = callingCodeInfoFindCallingCodeInfo2.format(strSubstring2);
                }
                return strSubstring2.length() == 0 ? strMatchingAccessCode : String.format("%s %s", strMatchingAccessCode, strSubstring2);
            }
            return callingCodeInfo.format(strStrip);
        } catch (Exception e) {
            FileLog.e(e);
            return str;
        }
    }

    int value32(int i) {
        if (i + 4 > this.data.length) {
            return 0;
        }
        this.buffer.position(i);
        return this.buffer.getInt();
    }

    short value16(int i) {
        if (i + 2 > this.data.length) {
            return (short) 0;
        }
        this.buffer.position(i);
        return this.buffer.getShort();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0015, code lost:
    
        return new java.lang.String(r2, r5, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000c, code lost:
    
        r1 = r1 - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x000d, code lost:
    
        if (r5 != r1) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x000f, code lost:
    
        return "";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String valueString(int r5) {
        /*
            r4 = this;
            java.lang.String r0 = ""
            r1 = r5
        L3:
            byte[] r2 = r4.data     // Catch: java.lang.Exception -> L16
            int r3 = r2.length     // Catch: java.lang.Exception -> L16
            if (r1 >= r3) goto L1b
            r3 = r2[r1]     // Catch: java.lang.Exception -> L16
            if (r3 != 0) goto L18
            int r1 = r1 - r5
            if (r5 != r1) goto L10
            return r0
        L10:
            java.lang.String r3 = new java.lang.String     // Catch: java.lang.Exception -> L16
            r3.<init>(r2, r5, r1)     // Catch: java.lang.Exception -> L16
            return r3
        L16:
            r5 = move-exception
            goto L1c
        L18:
            int r1 = r1 + 1
            goto L3
        L1b:
            return r0
        L1c:
            r5.printStackTrace()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.PhoneFormat.PhoneFormat.valueString(int):java.lang.String");
    }

    public CallingCodeInfo callingCodeInfo(String str) {
        Integer num;
        boolean z;
        byte[] bArr;
        boolean z2;
        PhoneFormat phoneFormat = this;
        CallingCodeInfo callingCodeInfo = (CallingCodeInfo) phoneFormat.callingCodeData.get(str);
        if (callingCodeInfo != null || (num = (Integer) phoneFormat.callingCodeOffsets.get(str)) == null) {
            return callingCodeInfo;
        }
        byte[] bArr2 = phoneFormat.data;
        int iIntValue = num.intValue();
        CallingCodeInfo callingCodeInfo2 = new CallingCodeInfo();
        callingCodeInfo2.callingCode = str;
        callingCodeInfo2.countries = (ArrayList) phoneFormat.callingCodeCountries.get(str);
        phoneFormat.callingCodeData.put(str, callingCodeInfo2);
        short sValue16 = phoneFormat.value16(iIntValue);
        short sValue162 = phoneFormat.value16(iIntValue + 4);
        short sValue163 = phoneFormat.value16(iIntValue + 8);
        int length = iIntValue + 12;
        ArrayList arrayList = new ArrayList(5);
        while (true) {
            String strValueString = phoneFormat.valueString(length);
            z = true;
            if (strValueString.length() == 0) {
                break;
            }
            arrayList.add(strValueString);
            length += strValueString.length() + 1;
        }
        callingCodeInfo2.trunkPrefixes = arrayList;
        int length2 = length + 1;
        ArrayList arrayList2 = new ArrayList(5);
        while (true) {
            String strValueString2 = phoneFormat.valueString(length2);
            if (strValueString2.length() == 0) {
                break;
            }
            arrayList2.add(strValueString2);
            length2 += strValueString2.length() + 1;
        }
        callingCodeInfo2.intlPrefixes = arrayList2;
        ArrayList arrayList3 = new ArrayList(sValue163);
        int i = iIntValue + sValue16;
        int i2 = i;
        int i3 = 0;
        while (i3 < sValue163) {
            RuleSet ruleSet = new RuleSet();
            ruleSet.matchLen = phoneFormat.value16(i2);
            short sValue164 = phoneFormat.value16(i2 + 2);
            i2 += 4;
            ArrayList arrayList4 = new ArrayList(sValue164);
            int i4 = 0;
            while (i4 < sValue164) {
                PhoneRule phoneRule = new PhoneRule();
                phoneRule.minVal = phoneFormat.value32(i2);
                phoneRule.maxVal = phoneFormat.value32(i2 + 4);
                phoneRule.byte8 = bArr2[i2 + 8];
                phoneRule.maxLen = bArr2[i2 + 9];
                phoneRule.otherFlag = bArr2[i2 + 10];
                phoneRule.prefixLen = bArr2[i2 + 11];
                phoneRule.flag12 = bArr2[i2 + 12];
                phoneRule.flag13 = bArr2[i2 + 13];
                short sValue165 = phoneFormat.value16(i2 + 14);
                i2 += 16;
                String strValueString3 = phoneFormat.valueString(i + sValue162 + sValue165);
                phoneRule.format = strValueString3;
                int iIndexOf = strValueString3.indexOf("[[");
                if (iIndexOf != -1) {
                    bArr = bArr2;
                    phoneRule.format = String.format("%s%s", phoneRule.format.substring(0, iIndexOf), phoneRule.format.substring(phoneRule.format.indexOf("]]") + 2));
                } else {
                    bArr = bArr2;
                }
                arrayList4.add(phoneRule);
                if (phoneRule.hasIntlPrefix) {
                    z2 = true;
                    ruleSet.hasRuleWithIntlPrefix = true;
                } else {
                    z2 = true;
                }
                if (phoneRule.hasTrunkPrefix) {
                    ruleSet.hasRuleWithTrunkPrefix = z2;
                }
                i4++;
                z = z2;
                bArr2 = bArr;
                phoneFormat = this;
            }
            ruleSet.rules = arrayList4;
            arrayList3.add(ruleSet);
            i3++;
            bArr2 = bArr2;
            phoneFormat = this;
        }
        callingCodeInfo2.ruleSets = arrayList3;
        return callingCodeInfo2;
    }

    public void parseDataHeader() {
        int iValue32 = value32(0);
        int i = 4;
        int i2 = (iValue32 * 12) + 4;
        for (int i3 = 0; i3 < iValue32; i3++) {
            String strValueString = valueString(i);
            String strValueString2 = valueString(i + 4);
            int iValue322 = value32(i + 8) + i2;
            i += 12;
            if (strValueString2.equals(this.defaultCountry)) {
                this.defaultCallingCode = strValueString;
            }
            this.countryCallingCode.put(strValueString2, strValueString);
            this.callingCodeOffsets.put(strValueString, Integer.valueOf(iValue322));
            ArrayList arrayList = (ArrayList) this.callingCodeCountries.get(strValueString);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.callingCodeCountries.put(strValueString, arrayList);
            }
            arrayList.add(strValueString2);
        }
        String str = this.defaultCallingCode;
        if (str != null) {
            callingCodeInfo(str);
        }
    }
}

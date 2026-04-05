package j$.time.format;

/* JADX INFO: loaded from: classes7.dex */
final class i implements InterfaceC0796f {
    public final /* synthetic */ int a;
    private final Object b;

    public /* synthetic */ i(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // j$.time.format.InterfaceC0796f
    public final boolean q(z zVar, StringBuilder sb) {
        switch (this.a) {
            case 0:
                Long lE = zVar.e(j$.time.temporal.a.OFFSET_SECONDS);
                if (lE != null) {
                    sb.append("GMT");
                    int intExact = Math.toIntExact(lE.longValue());
                    if (intExact != 0) {
                        int iAbs = Math.abs((intExact / 3600) % 100);
                        int iAbs2 = Math.abs((intExact / 60) % 60);
                        int iAbs3 = Math.abs(intExact % 60);
                        sb.append(intExact < 0 ? "-" : "+");
                        if (((TextStyle) this.b) == TextStyle.FULL) {
                            a(sb, iAbs);
                            sb.append(':');
                            a(sb, iAbs2);
                            if (iAbs3 != 0) {
                                sb.append(':');
                                a(sb, iAbs3);
                            }
                        } else {
                            if (iAbs >= 10) {
                                sb.append((char) ((iAbs / 10) + 48));
                            }
                            sb.append((char) ((iAbs % 10) + 48));
                            if (iAbs2 != 0 || iAbs3 != 0) {
                                sb.append(':');
                                a(sb, iAbs2);
                                if (iAbs3 != 0) {
                                    sb.append(':');
                                    a(sb, iAbs3);
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                sb.append((String) this.b);
                break;
        }
        return true;
    }

    @Override // j$.time.format.InterfaceC0796f
    public final int s(w wVar, CharSequence charSequence, int i) {
        int i2;
        int iB;
        int i3;
        int i4;
        int i5;
        int i6;
        switch (this.a) {
            case 0:
                int length = charSequence.length();
                if (wVar.s(charSequence, i, "GMT", 0, 3)) {
                    int i7 = i + 3;
                    if (i7 == length) {
                        return wVar.o(j$.time.temporal.a.OFFSET_SECONDS, 0L, i, i7);
                    }
                    char cCharAt = charSequence.charAt(i7);
                    if (cCharAt == '+') {
                        i2 = 1;
                    } else {
                        if (cCharAt != '-') {
                            return wVar.o(j$.time.temporal.a.OFFSET_SECONDS, 0L, i, i7);
                        }
                        i2 = -1;
                    }
                    int i8 = i + 4;
                    int i9 = 0;
                    if (((TextStyle) this.b) == TextStyle.FULL) {
                        int iB2 = b(charSequence, i8);
                        int i10 = i + 6;
                        int iB3 = b(charSequence, i + 5);
                        if (iB2 >= 0 && iB3 >= 0) {
                            int i11 = i + 7;
                            if (charSequence.charAt(i10) == ':') {
                                iB = (iB2 * 10) + iB3;
                                int iB4 = b(charSequence, i11);
                                i6 = i + 9;
                                int iB5 = b(charSequence, i + 8);
                                if (iB4 >= 0 && iB5 >= 0) {
                                    i5 = (iB4 * 10) + iB5;
                                    int i12 = i + 11;
                                    if (i12 < length && charSequence.charAt(i6) == ':') {
                                        int iB6 = b(charSequence, i + 10);
                                        int iB7 = b(charSequence, i12);
                                        if (iB6 >= 0 && iB7 >= 0) {
                                            i9 = (iB6 * 10) + iB7;
                                            i6 = i + 12;
                                        }
                                    }
                                    i3 = i9;
                                    i4 = i6;
                                }
                            }
                        }
                    } else {
                        int i13 = i + 5;
                        iB = b(charSequence, i8);
                        if (iB >= 0) {
                            if (i13 < length) {
                                int iB8 = b(charSequence, i13);
                                if (iB8 >= 0) {
                                    iB = (iB * 10) + iB8;
                                    i13 = i + 6;
                                }
                                int i14 = i13 + 2;
                                if (i14 < length && charSequence.charAt(i13) == ':' && i14 < length && charSequence.charAt(i13) == ':') {
                                    int iB9 = b(charSequence, i13 + 1);
                                    int iB10 = b(charSequence, i14);
                                    if (iB9 >= 0 && iB10 >= 0) {
                                        i5 = (iB9 * 10) + iB10;
                                        int i15 = i13 + 3;
                                        int i16 = i13 + 5;
                                        if (i16 < length && charSequence.charAt(i15) == ':') {
                                            int iB11 = b(charSequence, i13 + 4);
                                            int iB12 = b(charSequence, i16);
                                            if (iB11 >= 0 && iB12 >= 0) {
                                                i9 = (iB11 * 10) + iB12;
                                                i6 = i13 + 6;
                                                i3 = i9;
                                                i4 = i6;
                                            }
                                        }
                                        i4 = i15;
                                        i3 = 0;
                                    }
                                }
                            }
                            i3 = 0;
                            i4 = i13;
                            return wVar.o(j$.time.temporal.a.OFFSET_SECONDS, ((((long) i9) * 60) + (((long) iB) * 3600) + ((long) i3)) * ((long) i2), i, i4);
                        }
                    }
                    i9 = i5;
                    return wVar.o(j$.time.temporal.a.OFFSET_SECONDS, ((((long) i9) * 60) + (((long) iB) * 3600) + ((long) i3)) * ((long) i2), i, i4);
                }
                return ~i;
            default:
                if (i > charSequence.length() || i < 0) {
                    throw new IndexOutOfBoundsException();
                }
                String str = (String) this.b;
                return !wVar.s(charSequence, i, str, 0, str.length()) ? ~i : str.length() + i;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "LocalizedOffset(" + ((TextStyle) this.b) + ")";
            default:
                return "'" + ((String) this.b).replace("'", "''") + "'";
        }
    }

    private static void a(StringBuilder sb, int i) {
        sb.append((char) ((i / 10) + 48));
        sb.append((char) ((i % 10) + 48));
    }

    static int b(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if (cCharAt < '0' || cCharAt > '9') {
            return -1;
        }
        return cCharAt - '0';
    }
}

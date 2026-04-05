package com.fasterxml.jackson.core.internal.shaded.fdp.v2_20_1;

import com.fasterxml.jackson.core.JsonFactory;

/* JADX INFO: loaded from: classes.dex */
abstract class AbstractJavaFloatingPointBitsFromCharSequence extends AbstractFloatValueParser {
    abstract long nan();

    abstract long negativeInfinity();

    abstract long positiveInfinity();

    abstract long valueOfFloatLiteral(CharSequence charSequence, int i, int i2, boolean z, long j, int i3, boolean z2, int i4);

    abstract long valueOfHexLiteral(CharSequence charSequence, int i, int i2, boolean z, long j, int i3, boolean z2, int i4);

    AbstractJavaFloatingPointBitsFromCharSequence() {
    }

    private static int skipWhitespace(CharSequence charSequence, int i, int i2) {
        while (i < i2 && charSequence.charAt(i) <= ' ') {
            i++;
        }
        return i;
    }

    private long parseDecFloatLiteral(CharSequence charSequence, int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        long j;
        boolean z2;
        int i12;
        int i13 = i;
        int i14 = -1;
        int i15 = i13;
        long j2 = 0;
        int i16 = 0;
        char cCharAt = 0;
        while (true) {
            if (i15 >= i3) {
                break;
            }
            cCharAt = charSequence.charAt(i15);
            char c = (char) (cCharAt - '0');
            if (c >= '\n') {
                if (cCharAt != '.') {
                    break;
                }
                i16 |= i14 < 0 ? 0 : 1;
                i14 = i15 - i13;
            } else {
                j2 = (j2 * 10) + ((long) c);
            }
            i15++;
        }
        if (i14 < 0) {
            i7 = i15 - i13;
            i6 = i7;
            i5 = 0;
        } else {
            int i17 = (i15 - i13) - 1;
            i5 = i14 - i17;
            i6 = i14;
            i7 = i17;
        }
        int i18 = i16 | ((i7 != 0 || i15 <= i13) ? 0 : 1);
        if ((cCharAt | ' ') == 101) {
            i8 = i15 + 1;
            char cCharAt2 = AbstractNumberParser.charAt(charSequence, i8, i3);
            boolean z3 = cCharAt2 == '-';
            if (z3 || cCharAt2 == '+') {
                i8 = i15 + 2;
                cCharAt2 = AbstractNumberParser.charAt(charSequence, i8, i3);
            }
            char c2 = (char) (cCharAt2 - '0');
            i9 = (c2 >= '\n' ? 1 : 0) | i18;
            int i19 = 0;
            while (true) {
                if (i19 < 1024) {
                    i19 = (i19 * 10) + c2;
                }
                i8 += i4;
                cCharAt = AbstractNumberParser.charAt(charSequence, i8, i3);
                char c3 = (char) (cCharAt - '0');
                if (c3 >= '\n') {
                    break;
                }
                c2 = c3;
                i4 = 1;
            }
            if (z3) {
                i19 = -i19;
            }
            int i20 = i19;
            i10 = i5 + i19;
            i11 = i20;
        } else {
            i8 = i15;
            i9 = i18;
            i10 = i5;
            i11 = 0;
        }
        if (i9 == 0 && i7 == 0) {
            return parseNaNOrInfinity(charSequence, i8, i3, z);
        }
        if ((cCharAt | JsonFactory.DEFAULT_QUOTE_CHAR) == 102) {
            i8++;
        }
        int iSkipWhitespace = skipWhitespace(charSequence, i8, i3);
        if (i9 != 0 || iSkipWhitespace < i3) {
            return AbstractNumberParser.SYNTAX_ERROR_BITS;
        }
        if (i7 > 19) {
            int i21 = 0;
            long j3 = 0;
            while (i13 < i15) {
                char cCharAt3 = (char) (charSequence.charAt(i13) - '0');
                if (cCharAt3 < '\n') {
                    if (Long.compare(j3 ^ Long.MIN_VALUE, 1000000000000000000L ^ Long.MIN_VALUE) >= 0) {
                        break;
                    }
                    j3 = (j3 * 10) + ((long) cCharAt3);
                    i21++;
                }
                i13++;
            }
            long j4 = j3;
            i12 = (i6 - i21) + i11;
            z2 = i13 < i15;
            j = j4;
        } else {
            j = j2;
            z2 = false;
            i12 = 0;
        }
        return valueOfFloatLiteral(charSequence, i2, i3, z, j, i10, z2, i12);
    }

    public final long parseFloatingPointLiteral(CharSequence charSequence, int i, int i2) {
        int iCheckBounds = AbstractNumberParser.checkBounds(charSequence.length(), i, i2);
        int iSkipWhitespace = skipWhitespace(charSequence, i, iCheckBounds);
        if (iSkipWhitespace == iCheckBounds) {
            return AbstractNumberParser.SYNTAX_ERROR_BITS;
        }
        char cCharAt = charSequence.charAt(iSkipWhitespace);
        boolean z = cCharAt == '-';
        if ((z || cCharAt == '+') && (cCharAt = AbstractNumberParser.charAt(charSequence, (iSkipWhitespace = iSkipWhitespace + 1), iCheckBounds)) == 0) {
            return AbstractNumberParser.SYNTAX_ERROR_BITS;
        }
        int i3 = iSkipWhitespace;
        if (cCharAt == '0' && (AbstractNumberParser.charAt(charSequence, i3 + 1, iCheckBounds) | ' ') == 120) {
            return parseHexFloatLiteral(charSequence, i3 + 2, i, iCheckBounds, z);
        }
        return parseDecFloatLiteral(charSequence, i3, i, iCheckBounds, z);
    }

    private long parseHexFloatLiteral(CharSequence charSequence, int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        int iMin;
        int i6;
        int i7;
        int i8;
        boolean z2;
        char cCharAt;
        int i9 = -1;
        int i10 = i;
        long j = 0;
        char cCharAt2 = 0;
        boolean z3 = false;
        while (true) {
            i4 = 1;
            if (i10 >= i3) {
                break;
            }
            cCharAt2 = charSequence.charAt(i10);
            int iLookupHex = AbstractNumberParser.lookupHex(cCharAt2);
            if (iLookupHex < 0) {
                if (iLookupHex != -4) {
                    break;
                }
                z3 |= i9 >= 0;
                int i11 = i10;
                while (i11 < i3 - 8) {
                    long jTryToParseEightHexDigits = FastDoubleSwar.tryToParseEightHexDigits(charSequence, i11 + 1);
                    if (jTryToParseEightHexDigits < 0) {
                        break;
                    }
                    j = (j << 32) + jTryToParseEightHexDigits;
                    i11 += 8;
                }
                int i12 = i10;
                i10 = i11;
                i9 = i12;
            } else {
                j = (j << 4) | ((long) iLookupHex);
            }
            i10++;
        }
        if (i9 < 0) {
            i5 = i10 - i;
            i9 = i10;
            iMin = 0;
        } else {
            i5 = (i10 - i) - 1;
            iMin = Math.min((i9 - i10) + 1, 1024) * 4;
        }
        boolean z4 = (cCharAt2 | ' ') == 112;
        if (z4) {
            i6 = i10 + 1;
            char cCharAt3 = AbstractNumberParser.charAt(charSequence, i6, i3);
            boolean z5 = cCharAt3 == '-';
            if (z5 || cCharAt3 == '+') {
                i6 = i10 + 2;
                cCharAt3 = AbstractNumberParser.charAt(charSequence, i6, i3);
            }
            char c = (char) (cCharAt3 - '0');
            boolean z6 = z3 | (c >= '\n');
            int i13 = 0;
            while (true) {
                if (i13 < 1024) {
                    i13 = (i13 * 10) + c;
                }
                i6 += i4;
                cCharAt = AbstractNumberParser.charAt(charSequence, i6, i3);
                char c2 = (char) (cCharAt - '0');
                if (c2 >= '\n') {
                    break;
                }
                c = c2;
                i4 = 1;
            }
            if (z5) {
                i13 = -i13;
            }
            iMin += i13;
            cCharAt2 = cCharAt;
            i7 = i13;
            z3 = z6;
        } else {
            i6 = i10;
            i7 = 0;
        }
        if ((cCharAt2 | JsonFactory.DEFAULT_QUOTE_CHAR) == 102) {
            i6++;
        }
        int iSkipWhitespace = skipWhitespace(charSequence, i6, i3);
        if (z3 || iSkipWhitespace < i3 || i5 == 0 || !z4) {
            return AbstractNumberParser.SYNTAX_ERROR_BITS;
        }
        if (i5 > 16) {
            int i14 = i;
            int i15 = 0;
            j = 0;
            while (i14 < i10) {
                int iLookupHex2 = AbstractNumberParser.lookupHex(charSequence.charAt(i14));
                if (iLookupHex2 < 0) {
                    i15++;
                } else {
                    if (Long.compare(j ^ Long.MIN_VALUE, 1000000000000000000L ^ Long.MIN_VALUE) >= 0) {
                        break;
                    }
                    j = (j << 4) | ((long) iLookupHex2);
                }
                i14++;
            }
            z2 = i14 < i10;
            int i16 = i15;
            iSkipWhitespace = i14;
            i8 = i16;
        } else {
            i8 = 0;
            z2 = false;
        }
        return valueOfHexLiteral(charSequence, i2, i3, z, j, iMin, z2, (((i9 - iSkipWhitespace) + i8) * 4) + i7);
    }

    private long parseNaNOrInfinity(CharSequence charSequence, int i, int i2, boolean z) {
        if (i >= i2) {
            return AbstractNumberParser.SYNTAX_ERROR_BITS;
        }
        if (charSequence.charAt(i) == 'N') {
            int i3 = i + 2;
            return (i3 < i2 && charSequence.charAt(i + 1) == 'a' && charSequence.charAt(i3) == 'N' && skipWhitespace(charSequence, i + 3, i2) == i2) ? nan() : AbstractNumberParser.SYNTAX_ERROR_BITS;
        }
        int i4 = i + 7;
        return (i4 < i2 && charSequence.charAt(i) == 'I' && charSequence.charAt(i + 1) == 'n' && charSequence.charAt(i + 2) == 'f' && charSequence.charAt(i + 3) == 'i' && charSequence.charAt(i + 4) == 'n' && charSequence.charAt(i + 5) == 'i' && charSequence.charAt(i + 6) == 't' && charSequence.charAt(i4) == 'y' && skipWhitespace(charSequence, i + 8, i2) == i2) ? z ? negativeInfinity() : positiveInfinity() : AbstractNumberParser.SYNTAX_ERROR_BITS;
    }
}

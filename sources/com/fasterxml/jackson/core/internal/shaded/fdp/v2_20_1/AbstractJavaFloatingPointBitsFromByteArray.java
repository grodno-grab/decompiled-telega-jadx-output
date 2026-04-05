package com.fasterxml.jackson.core.internal.shaded.fdp.v2_20_1;

import org.msgpack.core.MessagePack;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes.dex */
abstract class AbstractJavaFloatingPointBitsFromByteArray extends AbstractFloatValueParser {
    abstract long nan();

    abstract long negativeInfinity();

    abstract long positiveInfinity();

    abstract long valueOfFloatLiteral(byte[] bArr, int i, int i2, boolean z, long j, int i3, boolean z2, int i4);

    abstract long valueOfHexLiteral(byte[] bArr, int i, int i2, boolean z, long j, int i3, boolean z2, int i4);

    AbstractJavaFloatingPointBitsFromByteArray() {
    }

    private static int skipWhitespace(byte[] bArr, int i, int i2) {
        while (i < i2 && (bArr[i] & 255) <= 32) {
            i++;
        }
        return i;
    }

    private long parseDecFloatLiteral(byte[] bArr, int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        long j;
        boolean z2;
        int i11;
        int i12 = i;
        int iMin = Math.min(i3 - 4, TLObject.FLAG_30);
        int i13 = -1;
        int i14 = i12;
        long j2 = 0;
        boolean z3 = false;
        byte bCharAt = 0;
        while (true) {
            if (i14 >= i3) {
                break;
            }
            bCharAt = bArr[i14];
            char c = (char) (bCharAt + MessagePack.Code.INT8);
            if (c >= '\n') {
                if (bCharAt != 46) {
                    break;
                }
                z3 |= i13 >= 0;
                int i15 = i14 - i12;
                while (i14 < iMin) {
                    int iTryToParseFourDigits = FastDoubleSwar.tryToParseFourDigits(bArr, i14 + 1);
                    if (iTryToParseFourDigits < 0) {
                        break;
                    }
                    j2 = (j2 * 10000) + ((long) iTryToParseFourDigits);
                    i14 += 4;
                }
                i13 = i15;
            } else {
                j2 = (j2 * 10) + ((long) c);
            }
            i14++;
        }
        if (i13 < 0) {
            i5 = i14 - i12;
            i6 = i5;
            i4 = 0;
        } else {
            int i16 = (i14 - i12) - 1;
            i4 = i13 - i16;
            int i17 = i13;
            i5 = i16;
            i6 = i17;
        }
        boolean z4 = (i5 == 0 && i14 > i12) | z3;
        if ((bCharAt | 32) == 101) {
            i8 = i14 + 1;
            byte bCharAt2 = AbstractNumberParser.charAt(bArr, i8, i3);
            boolean z5 = bCharAt2 == 45;
            if (z5 || bCharAt2 == 43) {
                i8 = i14 + 2;
                bCharAt2 = AbstractNumberParser.charAt(bArr, i8, i3);
            }
            char c2 = (char) (bCharAt2 + MessagePack.Code.INT8);
            boolean z6 = z4 | (c2 >= '\n');
            int i18 = 0;
            do {
                if (i18 < 1024) {
                    i18 = (i18 * 10) + c2;
                }
                i8++;
                bCharAt = AbstractNumberParser.charAt(bArr, i8, i3);
                c2 = (char) (bCharAt + MessagePack.Code.INT8);
            } while (c2 < '\n');
            if (z5) {
                i18 = -i18;
            }
            i7 = i4 + i18;
            i9 = i18;
            z4 = z6;
        } else {
            i7 = i4;
            i8 = i14;
            i9 = 0;
        }
        if (!z4 && i5 == 0) {
            return parseNaNOrInfinity(bArr, i8, i3, z);
        }
        if ((bCharAt | 34) == 102) {
            i8++;
        }
        int iSkipWhitespace = skipWhitespace(bArr, i8, i3);
        if (z4 || iSkipWhitespace < i3) {
            return AbstractNumberParser.SYNTAX_ERROR_BITS;
        }
        if (i5 > 19) {
            j = 0;
            int i19 = 0;
            while (true) {
                if (i12 >= i14) {
                    i10 = i7;
                    break;
                }
                char c3 = (char) (bArr[i12] + MessagePack.Code.INT8);
                i10 = i7;
                if (c3 < '\n') {
                    if (Long.compare(j ^ Long.MIN_VALUE, 1000000000000000000L ^ Long.MIN_VALUE) >= 0) {
                        break;
                    }
                    j = (j * 10) + ((long) c3);
                    i19++;
                }
                i12++;
                i7 = i10;
            }
            i11 = (i6 - i19) + i9;
            z2 = i12 < i14;
        } else {
            i10 = i7;
            j = j2;
            z2 = false;
            i11 = 0;
        }
        return valueOfFloatLiteral(bArr, i2, i3, z, j, i10, z2, i11);
    }

    public long parseFloatingPointLiteral(byte[] bArr, int i, int i2) {
        int iCheckBounds = AbstractNumberParser.checkBounds(bArr.length, i, i2);
        int iSkipWhitespace = skipWhitespace(bArr, i, iCheckBounds);
        if (iSkipWhitespace == iCheckBounds) {
            return AbstractNumberParser.SYNTAX_ERROR_BITS;
        }
        byte bCharAt = bArr[iSkipWhitespace];
        boolean z = bCharAt == 45;
        if ((z || bCharAt == 43) && (bCharAt = AbstractNumberParser.charAt(bArr, (iSkipWhitespace = iSkipWhitespace + 1), iCheckBounds)) == 0) {
            return AbstractNumberParser.SYNTAX_ERROR_BITS;
        }
        int i3 = iSkipWhitespace;
        if (bCharAt == 48 && (AbstractNumberParser.charAt(bArr, i3 + 1, iCheckBounds) | 32) == 120) {
            return parseHexFloatingPointLiteral(bArr, i3 + 2, i, iCheckBounds, z);
        }
        return parseDecFloatLiteral(bArr, i3, i, iCheckBounds, z);
    }

    private long parseHexFloatingPointLiteral(byte[] bArr, int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        int iMin;
        int i6;
        int i7;
        int i8;
        boolean z2;
        byte bCharAt;
        int i9 = -1;
        int i10 = i;
        long j = 0;
        byte b = 0;
        int i11 = 0;
        while (true) {
            if (i10 >= i3) {
                break;
            }
            b = bArr[i10];
            int iLookupHex = AbstractNumberParser.lookupHex(b);
            if (iLookupHex < 0) {
                if (iLookupHex != -4) {
                    break;
                }
                i11 |= i9 < 0 ? 0 : 1;
                i9 = i10;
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
        boolean z3 = (b | 32) == 112;
        if (z3) {
            i6 = i10 + 1;
            byte bCharAt2 = AbstractNumberParser.charAt(bArr, i6, i3);
            boolean z4 = bCharAt2 == 45;
            if (z4 || bCharAt2 == 43) {
                i6 = i10 + 2;
                bCharAt2 = AbstractNumberParser.charAt(bArr, i6, i3);
            }
            char c = (char) (bCharAt2 + MessagePack.Code.INT8);
            int i12 = i11 | (c >= '\n' ? 1 : 0);
            int i13 = 0;
            while (true) {
                if (i13 < 1024) {
                    i13 = (i13 * 10) + c;
                }
                i6 += i4;
                bCharAt = AbstractNumberParser.charAt(bArr, i6, i3);
                char c2 = (char) (bCharAt + MessagePack.Code.INT8);
                if (c2 >= '\n') {
                    break;
                }
                c = c2;
                i4 = 1;
            }
            if (z4) {
                i13 = -i13;
            }
            iMin += i13;
            b = bCharAt;
            i7 = i13;
            i11 = i12;
        } else {
            i6 = i10;
            i7 = 0;
        }
        if ((b | 34) == 102) {
            i6++;
        }
        int iSkipWhitespace = skipWhitespace(bArr, i6, i3);
        if (i11 != 0 || iSkipWhitespace < i3 || i5 == 0 || !z3) {
            return AbstractNumberParser.SYNTAX_ERROR_BITS;
        }
        if (i5 > 16) {
            int i14 = i;
            int i15 = 0;
            j = 0;
            while (i14 < i10) {
                int iLookupHex2 = AbstractNumberParser.lookupHex(bArr[i14]);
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
        return valueOfHexLiteral(bArr, i2, i3, z, j, iMin, z2, (((i9 - iSkipWhitespace) + i8) * 4) + i7);
    }

    private long parseNaNOrInfinity(byte[] bArr, int i, int i2, boolean z) {
        if (i >= i2) {
            return AbstractNumberParser.SYNTAX_ERROR_BITS;
        }
        if (bArr[i] != 78) {
            return (i + 7 < i2 && FastDoubleSwar.readLongLE(bArr, i) == 8751735898823355977L && skipWhitespace(bArr, i + 8, i2) == i2) ? z ? negativeInfinity() : positiveInfinity() : AbstractNumberParser.SYNTAX_ERROR_BITS;
        }
        int i3 = i + 2;
        return (i3 < i2 && bArr[i + 1] == 97 && bArr[i3] == 78 && skipWhitespace(bArr, i + 3, i2) == i2) ? nan() : AbstractNumberParser.SYNTAX_ERROR_BITS;
    }
}

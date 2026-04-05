package ru.ok.android.commons.nio.charset;

import java.nio.charset.CharacterCodingException;

/* JADX INFO: loaded from: classes5.dex */
public final class Utf8Encoder extends CharsetEncoder {
    private char highSurrogate = 0;

    @Override // ru.ok.android.commons.nio.charset.CharsetEncoder
    public int maxBytesPerChar() {
        return 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    @Override // ru.ok.android.commons.nio.charset.CharsetEncoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long encode(char[] r6, int r7, int r8, byte[] r9, int r10, int r11) throws java.nio.charset.CharacterCodingException {
        /*
            r5 = this;
            char r0 = r5.highSurrogate
            int r8 = r8 + r7
            int r11 = r11 + r10
            int r11 = r11 + (-4)
        L6:
            if (r7 >= r8) goto Lb8
            if (r10 > r11) goto Lb8
            int r1 = r7 + 1
            char r7 = r6[r7]
            r2 = 55296(0xd800, float:7.7486E-41)
            if (r7 < r2) goto L21
            r2 = 56319(0xdbff, float:7.892E-41)
            if (r7 > r2) goto L21
            if (r0 == 0) goto L1e
            int r10 = r5.encodeError(r9, r10)
        L1e:
            r0 = r7
        L1f:
            r7 = r1
            goto L6
        L21:
            r2 = 56320(0xdc00, float:7.8921E-41)
            r3 = 0
            if (r7 < r2) goto L3e
            r2 = 57343(0xdfff, float:8.0355E-41)
            if (r7 > r2) goto L3e
            if (r0 != 0) goto L33
            int r10 = r5.encodeError(r9, r10)
            goto L1f
        L33:
            r0 = r0 & 1023(0x3ff, float:1.434E-42)
            int r0 = r0 << 10
            r2 = r7 & 1023(0x3ff, float:1.434E-42)
            r0 = r0 | r2
            r2 = 65536(0x10000, float:9.1835E-41)
            int r0 = r0 + r2
            goto L47
        L3e:
            if (r0 == 0) goto L45
            int r10 = r5.encodeError(r9, r10)
            r0 = r3
        L45:
            r3 = r0
            r0 = r7
        L47:
            r2 = 127(0x7f, float:1.78E-43)
            if (r0 > r2) goto L52
            int r0 = r10 + 1
            byte r7 = (byte) r7
            r9[r10] = r7
            r10 = r0
            goto Lb4
        L52:
            r7 = 2047(0x7ff, float:2.868E-42)
            if (r0 > r7) goto L69
            int r7 = r10 + 1
            int r2 = r0 >> 6
            r2 = r2 | 192(0xc0, float:2.69E-43)
            byte r2 = (byte) r2
            r9[r10] = r2
            int r10 = r10 + 2
            r0 = r0 & 63
            r0 = r0 | 128(0x80, float:1.8E-43)
            byte r0 = (byte) r0
            r9[r7] = r0
            goto Lb4
        L69:
            r7 = 65535(0xffff, float:9.1834E-41)
            if (r0 > r7) goto L8c
            int r7 = r10 + 1
            int r2 = r0 >> 12
            r2 = r2 | 224(0xe0, float:3.14E-43)
            byte r2 = (byte) r2
            r9[r10] = r2
            int r2 = r10 + 2
            int r4 = r0 >> 6
            r4 = r4 & 63
            r4 = r4 | 128(0x80, float:1.8E-43)
            byte r4 = (byte) r4
            r9[r7] = r4
            int r10 = r10 + 3
            r7 = r0 & 63
            r7 = r7 | 128(0x80, float:1.8E-43)
            byte r7 = (byte) r7
            r9[r2] = r7
            goto Lb4
        L8c:
            int r7 = r10 + 1
            int r2 = r0 >> 18
            r2 = r2 | 240(0xf0, float:3.36E-43)
            byte r2 = (byte) r2
            r9[r10] = r2
            int r2 = r10 + 2
            int r4 = r0 >> 12
            r4 = r4 & 63
            r4 = r4 | 128(0x80, float:1.8E-43)
            byte r4 = (byte) r4
            r9[r7] = r4
            int r7 = r10 + 3
            int r4 = r0 >> 6
            r4 = r4 & 63
            r4 = r4 | 128(0x80, float:1.8E-43)
            byte r4 = (byte) r4
            r9[r2] = r4
            int r10 = r10 + 4
            r0 = r0 & 63
            r0 = r0 | 128(0x80, float:1.8E-43)
            byte r0 = (byte) r0
            r9[r7] = r0
        Lb4:
            r7 = r1
            r0 = r3
            goto L6
        Lb8:
            r5.highSurrogate = r0
            long r6 = (long) r7
            r8 = 32
            long r6 = r6 << r8
            long r8 = (long) r10
            long r6 = r6 | r8
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.commons.nio.charset.Utf8Encoder.encode(char[], int, int, byte[], int, int):long");
    }

    @Override // ru.ok.android.commons.nio.charset.CharsetEncoder
    public int encodeEnd(byte[] bArr, int i, int i2) throws CharacterCodingException {
        if (this.highSurrogate == 0) {
            return i;
        }
        int iEncodeError = encodeError(bArr, i);
        this.highSurrogate = (char) 0;
        return iEncodeError;
    }
}

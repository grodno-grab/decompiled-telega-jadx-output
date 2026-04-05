package org.telegram.messenger.wallpaper.pgm;

import android.graphics.Bitmap;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PGMImage {
    public static void write(Bitmap bitmap, OutputStream outputStream, List list) throws IOException {
        if (bitmap.getConfig() != Bitmap.Config.ALPHA_8) {
            throw new IllegalArgumentException("Only Bitmap.Config.ALPHA_8 is supported");
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        outputStream.write("P5\n".getBytes(StandardCharsets.US_ASCII));
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                outputStream.write(("#" + (str == null ? "" : str.replace('\r', ' ').replace('\n', ' ')) + "\n").getBytes(StandardCharsets.US_ASCII));
            }
        }
        Charset charset = StandardCharsets.US_ASCII;
        outputStream.write((width + " " + height + "\n").getBytes(charset));
        outputStream.write("255\n".getBytes(charset));
        int rowBytes = bitmap.getRowBytes();
        byte[] bArr = new byte[rowBytes * height];
        bitmap.copyPixelsToBuffer(ByteBuffer.wrap(bArr));
        int i = 0;
        int i2 = 0;
        while (i < height) {
            outputStream.write(bArr, i2, width);
            i++;
            i2 += rowBytes;
        }
    }

    public static Bitmap read(InputStream inputStream, List list) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        String strNextToken = nextToken(bufferedInputStream, list);
        if (!"P5".equals(strNextToken)) {
            throw new IOException("Not a binary PGM (P5), got: " + strNextToken);
        }
        int positiveInt = parsePositiveInt(nextNonCommentToken(bufferedInputStream, list), "width");
        int positiveInt2 = parsePositiveInt(nextNonCommentToken(bufferedInputStream, list), "height");
        int positiveInt3 = parsePositiveInt(nextNonCommentToken(bufferedInputStream, list), "maxval");
        if (positiveInt3 != 255) {
            throw new IOException("Only 8-bit PGM supported (maxval=255), got: " + positiveInt3);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(positiveInt, positiveInt2, Bitmap.Config.ALPHA_8);
        int rowBytes = bitmapCreateBitmap.getRowBytes();
        byte[] bArr = new byte[rowBytes * positiveInt2];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byte[] bArr2 = new byte[positiveInt];
        int i = 0;
        for (int i2 = 0; i2 < positiveInt2; i2++) {
            readFully(bufferedInputStream, bArr2, 0, positiveInt);
            System.arraycopy(bArr2, 0, bArr, i, positiveInt);
            i += rowBytes;
        }
        bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferWrap);
        return bitmapCreateBitmap;
    }

    private static int parsePositiveInt(String str, String str2) throws IOException {
        try {
            int i = Integer.parseInt(str);
            if (i > 0) {
                return i;
            }
            throw new IOException("Invalid " + str2 + ": " + i);
        } catch (NumberFormatException e) {
            throw new IOException("Invalid " + str2 + ": " + str, e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x006d, code lost:
    
        return r0.toString();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String nextToken(java.io.BufferedInputStream r5, java.util.List r6) throws java.io.IOException {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
        L5:
            r1 = 1
            r5.mark(r1)
            int r2 = r5.read()
            r3 = -1
            if (r2 != r3) goto L1d
            int r5 = r0.length()
            if (r5 != 0) goto L18
            r5 = 0
            goto L1c
        L18:
            java.lang.String r5 = r0.toString()
        L1c:
            return r5
        L1d:
            boolean r4 = java.lang.Character.isWhitespace(r2)
            if (r4 == 0) goto L2e
            int r1 = r0.length()
            if (r1 <= 0) goto L5
            java.lang.String r5 = r0.toString()
            return r5
        L2e:
            r4 = 35
            if (r2 != r4) goto L46
            java.lang.String r1 = readLineAscii(r5)
            if (r6 == 0) goto L3b
            r6.add(r1)
        L3b:
            int r1 = r0.length()
            if (r1 <= 0) goto L5
            java.lang.String r5 = r0.toString()
            return r5
        L46:
            char r6 = (char) r2
            r0.append(r6)
        L4a:
            r5.mark(r1)
            int r6 = r5.read()
            if (r6 == r3) goto L69
            boolean r2 = java.lang.Character.isWhitespace(r6)
            if (r2 == 0) goto L5a
            goto L69
        L5a:
            if (r6 != r4) goto L64
            r5.reset()
            java.lang.String r5 = r0.toString()
            return r5
        L64:
            char r6 = (char) r6
            r0.append(r6)
            goto L4a
        L69:
            java.lang.String r5 = r0.toString()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.wallpaper.pgm.PGMImage.nextToken(java.io.BufferedInputStream, java.util.List):java.lang.String");
    }

    private static String nextNonCommentToken(BufferedInputStream bufferedInputStream, List list) throws IOException {
        String strNextToken;
        do {
            strNextToken = nextToken(bufferedInputStream, list);
            if (strNextToken == null) {
                throw new IOException("Unexpected EOF in header");
            }
        } while (strNextToken.startsWith("#"));
        return strNextToken;
    }

    private static String readLineAscii(InputStream inputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i = inputStream.read();
            if (i == -1 || i == 10) {
                break;
            }
            if (i != 13) {
                sb.append((char) i);
            }
        }
        return sb.toString();
    }

    private static void readFully(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i + i3, i2 - i3);
            if (i4 < 0) {
                throw new IOException("Unexpected EOF");
            }
            i3 += i4;
        }
    }
}

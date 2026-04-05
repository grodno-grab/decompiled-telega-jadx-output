package tech.kwik.flupke.core;

import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public abstract class StreamUtil {
    public static int readNBytes(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        Objects.requireNonNull(bArr);
        if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
            throw new IndexOutOfBoundsException();
        }
        int i3 = 0;
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i + i3, i2 - i3);
            if (i4 < 0) {
                break;
            }
            i3 += i4;
        }
        return i3;
    }

    public static byte[] readNBytes(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int nBytes = readNBytes(inputStream, bArr, 0, i);
        if (nBytes >= i) {
            return bArr;
        }
        byte[] bArr2 = new byte[nBytes];
        System.arraycopy(bArr, 0, bArr2, 0, nBytes);
        return bArr2;
    }
}

package tech.kwik.core.generic;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import kotlin.KotlinVersion;
import org.msgpack.core.MessagePack;

/* JADX INFO: loaded from: classes5.dex */
public abstract class VariableLengthInteger {
    public static int bytesNeeded(long j) {
        if (j <= 63) {
            return 1;
        }
        if (j <= 16383) {
            return 2;
        }
        return j <= 1073741823 ? 4 : 8;
    }

    public static int parse(ByteBuffer byteBuffer) throws InvalidIntegerEncodingException {
        long j = parseLong(byteBuffer);
        if (j <= 2147483647L) {
            return (int) j;
        }
        throw new IllegalArgumentException("value to large for Java int");
    }

    public static int parseInt(ByteBuffer byteBuffer) throws InvalidIntegerEncodingException, IntegerTooLargeException {
        long j = parseLong(byteBuffer);
        if (j <= 2147483647L) {
            return (int) j;
        }
        throw new IntegerTooLargeException();
    }

    public static long parseLong(ByteBuffer byteBuffer) throws InvalidIntegerEncodingException {
        int i;
        if (byteBuffer.remaining() < 1) {
            throw new InvalidIntegerEncodingException();
        }
        byte b = byteBuffer.get();
        int i2 = (b & MessagePack.Code.NIL) >> 6;
        if (i2 == 0) {
            return b;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    if (byteBuffer.remaining() < 7) {
                        throw new InvalidIntegerEncodingException();
                    }
                    return byteBuffer.getLong() & 4611686018427387903L;
                }
                throw new RuntimeException();
            }
            if (byteBuffer.remaining() < 3) {
                throw new InvalidIntegerEncodingException();
            }
            i = byteBuffer.getInt() & 1073741823;
        } else {
            if (byteBuffer.remaining() < 1) {
                throw new InvalidIntegerEncodingException();
            }
            i = byteBuffer.getShort() & 16383;
        }
        return i;
    }

    public static int parse(InputStream inputStream) throws IOException {
        long j = parseLong(inputStream);
        if (j <= 2147483647L) {
            return (int) j;
        }
        throw new RuntimeException("value to large for Java int");
    }

    public static long parseLong(InputStream inputStream) throws IOException {
        int i;
        long j;
        int i2 = inputStream.read();
        if (i2 == -1) {
            throw new EOFException();
        }
        int i3 = (i2 & 192) >> 6;
        if (i3 == 0) {
            return i2;
        }
        if (i3 == 1) {
            i = inputStream.read();
            if (i == -1) {
                throw new EOFException();
            }
            j = ((long) (i2 & 63)) << 8;
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    byte[] bArr = new byte[8];
                    int i4 = 0;
                    bArr[0] = (byte) (i2 & 63);
                    while (i4 != 7) {
                        int i5 = inputStream.read(bArr, i4 + 1, 7 - i4);
                        if (i5 <= 0) {
                            throw new EOFException();
                        }
                        i4 += i5;
                    }
                    return ByteBuffer.wrap(bArr).getLong();
                }
                throw new RuntimeException();
            }
            int i6 = inputStream.read();
            int i7 = inputStream.read();
            i = inputStream.read();
            if (i6 == -1 || i7 == -1 || i == -1) {
                throw new EOFException();
            }
            j = (((long) (i2 & 63)) << 24) | ((long) ((i6 & KotlinVersion.MAX_COMPONENT_VALUE) << 16)) | ((long) ((i7 & KotlinVersion.MAX_COMPONENT_VALUE) << 8));
        }
        return j | ((long) (i & KotlinVersion.MAX_COMPONENT_VALUE));
    }

    public static int encode(int i, ByteBuffer byteBuffer) {
        if (i <= 63) {
            byteBuffer.put((byte) i);
            return 1;
        }
        if (i <= 16383) {
            byteBuffer.put((byte) ((i / 256) | 64));
            byteBuffer.put((byte) (i % 256));
            return 2;
        }
        if (i <= 1073741823) {
            int iPosition = byteBuffer.position();
            byteBuffer.putInt(i);
            byteBuffer.put(iPosition, (byte) (byteBuffer.get(iPosition) | (-128)));
            return 4;
        }
        int iPosition2 = byteBuffer.position();
        byteBuffer.putLong(i);
        byteBuffer.put(iPosition2, (byte) (byteBuffer.get(iPosition2) | MessagePack.Code.NIL));
        return 8;
    }

    public static int encode(long j, ByteBuffer byteBuffer) {
        if (j <= 2147483647L) {
            return encode((int) j, byteBuffer);
        }
        if (j <= 4611686018427387903L) {
            int iPosition = byteBuffer.position();
            byteBuffer.putLong(j);
            byteBuffer.put(iPosition, (byte) (byteBuffer.get(iPosition) | MessagePack.Code.NIL));
            return 8;
        }
        throw new IllegalArgumentException("value cannot be encoded in variable-length integer");
    }
}

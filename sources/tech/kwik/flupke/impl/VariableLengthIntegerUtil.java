package tech.kwik.flupke.impl;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PushbackInputStream;
import java.nio.ByteBuffer;
import tech.kwik.core.generic.VariableLengthInteger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class VariableLengthIntegerUtil {
    public static void write(long j, OutputStream outputStream) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        int iEncode = VariableLengthInteger.encode(j, byteBufferAllocate);
        for (int i = 0; i < iEncode; i++) {
            outputStream.write(byteBufferAllocate.get());
        }
    }

    public static long peekLong(PushbackInputStream pushbackInputStream) throws IOException {
        long j = VariableLengthInteger.parseLong(pushbackInputStream);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        pushbackInputStream.unread(byteBufferAllocate.array(), 0, VariableLengthInteger.encode(j, byteBufferAllocate));
        return j;
    }
}

package tech.kwik.flupke.webtransport.impl;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.flupke.core.Capsule;
import tech.kwik.flupke.core.StreamUtil;

/* JADX INFO: loaded from: classes5.dex */
public class CloseWebtransportSessionCapsule implements Capsule {
    private final int applicationErrorCode;
    private final String applicationErrorMessage;

    @Override // tech.kwik.flupke.core.Capsule
    public long getType() {
        return 10307L;
    }

    protected CloseWebtransportSessionCapsule(InputStream inputStream) throws IOException {
        VariableLengthInteger.parse(inputStream);
        int i = VariableLengthInteger.parse(inputStream);
        byte[] bArr = new byte[i];
        if (StreamUtil.readNBytes(inputStream, bArr, 0, i) != i) {
            throw new EOFException("Unexpected end of stream");
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.applicationErrorCode = byteBufferWrap.getInt();
        this.applicationErrorMessage = new String(byteBufferWrap.array(), byteBufferWrap.position(), byteBufferWrap.remaining());
    }

    public CloseWebtransportSessionCapsule(int i, String str) {
        if (str.getBytes(StandardCharsets.UTF_8).length > 1024) {
            throw new IllegalArgumentException("Error message must not be longer than 1024 bytes");
        }
        this.applicationErrorCode = i;
        this.applicationErrorMessage = str;
    }

    public int getApplicationErrorCode() {
        return this.applicationErrorCode;
    }

    public String getApplicationErrorMessage() {
        return this.applicationErrorMessage;
    }

    public String toString() {
        return String.format("CloseWebtransportSessionCapsule[%d,%s]", Integer.valueOf(this.applicationErrorCode), this.applicationErrorMessage);
    }

    @Override // tech.kwik.flupke.core.Capsule
    public int write(OutputStream outputStream) throws IOException {
        byte[] bytes = this.applicationErrorMessage.getBytes(StandardCharsets.UTF_8);
        int length = bytes.length + 4;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(VariableLengthInteger.bytesNeeded(10307L) + VariableLengthInteger.bytesNeeded(length) + length);
        VariableLengthInteger.encode(10307, byteBufferAllocate);
        VariableLengthInteger.encode(length, byteBufferAllocate);
        byteBufferAllocate.putInt(this.applicationErrorCode);
        byteBufferAllocate.put(bytes);
        outputStream.write(byteBufferAllocate.array(), 0, byteBufferAllocate.position());
        return byteBufferAllocate.position();
    }
}

package tech.kwik.flupke.core;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import tech.kwik.core.generic.VariableLengthInteger;

/* JADX INFO: loaded from: classes5.dex */
public class GenericCapsule implements Capsule {
    private long length;
    private long type;
    private byte[] value;

    public GenericCapsule(long j, byte[] bArr) {
        this.type = j;
        this.length = bArr.length;
        this.value = bArr;
    }

    @Override // tech.kwik.flupke.core.Capsule
    public int write(OutputStream outputStream) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.value.length + 16);
        VariableLengthInteger.encode(this.type, byteBufferAllocate);
        VariableLengthInteger.encode(this.length, byteBufferAllocate);
        byteBufferAllocate.put(this.value);
        outputStream.write(byteBufferAllocate.array(), 0, byteBufferAllocate.position());
        return byteBufferAllocate.position();
    }

    @Override // tech.kwik.flupke.core.Capsule
    public long getType() {
        return this.type;
    }

    public String toString() {
        return "Capsule[type=" + this.type + ", length=" + this.length + "]";
    }
}

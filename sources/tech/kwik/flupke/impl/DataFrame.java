package tech.kwik.flupke.impl;

import java.nio.ByteBuffer;
import tech.kwik.core.generic.VariableLengthInteger;

/* JADX INFO: loaded from: classes5.dex */
public class DataFrame extends Http3Frame {
    private ByteBuffer payload;

    public DataFrame() {
        this.payload = ByteBuffer.allocate(0);
    }

    public DataFrame(byte[] bArr) {
        this.payload = ByteBuffer.wrap(bArr);
    }

    public DataFrame(ByteBuffer byteBuffer) {
        this.payload = byteBuffer;
    }

    public byte[] toBytes() {
        int iLimit = this.payload.limit();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        int iEncode = VariableLengthInteger.encode(iLimit, byteBufferAllocate);
        int i = iEncode + 1;
        byte[] bArr = new byte[i + iLimit];
        bArr[0] = 0;
        byteBufferAllocate.get(bArr, 1, iEncode);
        this.payload.get(bArr, i, iLimit);
        return bArr;
    }

    public DataFrame parsePayload(byte[] bArr) {
        this.payload = ByteBuffer.wrap(bArr);
        return this;
    }

    public byte[] getPayload() {
        int iLimit = this.payload.limit();
        if (iLimit == this.payload.array().length) {
            return this.payload.array();
        }
        byte[] bArr = new byte[iLimit];
        this.payload.get(bArr);
        return bArr;
    }

    public String toString() {
        return "DataFrame[" + (this.payload.limit() - this.payload.position()) + "]";
    }
}

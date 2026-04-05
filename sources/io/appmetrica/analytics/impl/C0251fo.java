package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.fo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0251fo extends MessageNano {
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 2;
    public static final int h = 3;
    public static volatile C0251fo[] i;
    public byte[] a;
    public int b;
    public C0277go c;
    public C0303ho d;

    public C0251fo() {
        a();
    }

    public static C0251fo[] b() {
        if (i == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (i == null) {
                        i = new C0251fo[0];
                    }
                } finally {
                }
            }
        }
        return i;
    }

    public final C0251fo a() {
        this.a = WireFormatNano.EMPTY_BYTES;
        this.b = 0;
        this.c = null;
        this.d = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeInt32Size = CodedOutputByteBufferNano.computeInt32Size(2, this.b) + CodedOutputByteBufferNano.computeBytesSize(1, this.a) + super.computeSerializedSize();
        C0277go c0277go = this.c;
        if (c0277go != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(3, c0277go);
        }
        C0303ho c0303ho = this.d;
        return c0303ho != null ? iComputeInt32Size + CodedOutputByteBufferNano.computeMessageSize(4, c0303ho) : iComputeInt32Size;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeBytes(1, this.a);
        codedOutputByteBufferNano.writeInt32(2, this.b);
        C0277go c0277go = this.c;
        if (c0277go != null) {
            codedOutputByteBufferNano.writeMessage(3, c0277go);
        }
        C0303ho c0303ho = this.d;
        if (c0303ho != null) {
            codedOutputByteBufferNano.writeMessage(4, c0303ho);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0251fo mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.a = codedInputByteBufferNano.readBytes();
            } else if (tag == 16) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2 || int32 == 3) {
                    this.b = int32;
                }
            } else if (tag == 26) {
                if (this.c == null) {
                    this.c = new C0277go();
                }
                codedInputByteBufferNano.readMessage(this.c);
            } else if (tag != 34) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                if (this.d == null) {
                    this.d = new C0303ho();
                }
                codedInputByteBufferNano.readMessage(this.d);
            }
        }
    }

    public static C0251fo b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0251fo().mergeFrom(codedInputByteBufferNano);
    }

    public static C0251fo a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0251fo) MessageNano.mergeFrom(new C0251fo(), bArr);
    }
}

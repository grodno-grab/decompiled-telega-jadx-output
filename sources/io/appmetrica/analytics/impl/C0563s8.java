package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.s8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0563s8 extends MessageNano {
    public static volatile C0563s8[] c;
    public C0439n8 a;
    public C0489p8 b;

    public C0563s8() {
        a();
    }

    public static C0563s8[] b() {
        if (c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (c == null) {
                        c = new C0563s8[0];
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public final C0563s8 a() {
        this.a = null;
        this.b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C0439n8 c0439n8 = this.a;
        if (c0439n8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c0439n8);
        }
        C0489p8 c0489p8 = this.b;
        return c0489p8 != null ? iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, c0489p8) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C0439n8 c0439n8 = this.a;
        if (c0439n8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0439n8);
        }
        C0489p8 c0489p8 = this.b;
        if (c0489p8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c0489p8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0563s8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.a == null) {
                    this.a = new C0439n8();
                }
                codedInputByteBufferNano.readMessage(this.a);
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                if (this.b == null) {
                    this.b = new C0489p8();
                }
                codedInputByteBufferNano.readMessage(this.b);
            }
        }
    }

    public static C0563s8 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0563s8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0563s8 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0563s8) MessageNano.mergeFrom(new C0563s8(), bArr);
    }
}

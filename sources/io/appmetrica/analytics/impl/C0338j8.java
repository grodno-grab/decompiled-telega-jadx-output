package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.j8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0338j8 extends MessageNano {
    public static volatile C0338j8[] b;
    public C0287h8 a;

    public C0338j8() {
        a();
    }

    public static C0338j8[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (b == null) {
                        b = new C0338j8[0];
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public final C0338j8 a() {
        this.a = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C0287h8 c0287h8 = this.a;
        return c0287h8 != null ? iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(1, c0287h8) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C0287h8 c0287h8 = this.a;
        if (c0287h8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0287h8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0338j8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag != 10) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                if (this.a == null) {
                    this.a = new C0287h8();
                }
                codedInputByteBufferNano.readMessage(this.a);
            }
        }
    }

    public static C0338j8 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0338j8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0338j8 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0338j8) MessageNano.mergeFrom(new C0338j8(), bArr);
    }
}

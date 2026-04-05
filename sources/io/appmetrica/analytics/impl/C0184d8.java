package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.d8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0184d8 extends MessageNano {
    public static volatile C0184d8[] b;
    public C0209e8 a;

    public C0184d8() {
        a();
    }

    public static C0184d8[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (b == null) {
                        b = new C0184d8[0];
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public final C0184d8 a() {
        this.a = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C0209e8 c0209e8 = this.a;
        return c0209e8 != null ? iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(1, c0209e8) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C0209e8 c0209e8 = this.a;
        if (c0209e8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0209e8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0184d8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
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
                    this.a = new C0209e8();
                }
                codedInputByteBufferNano.readMessage(this.a);
            }
        }
    }

    public static C0184d8 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0184d8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0184d8 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0184d8) MessageNano.mergeFrom(new C0184d8(), bArr);
    }
}

package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.i8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0313i8 extends MessageNano {
    public static volatile C0313i8[] c;
    public int a;
    public C0209e8 b;

    public C0313i8() {
        a();
    }

    public static C0313i8[] b() {
        if (c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (c == null) {
                        c = new C0313i8[0];
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public final C0313i8 a() {
        this.a = 0;
        this.b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i = this.a;
        if (i != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(1, i);
        }
        C0209e8 c0209e8 = this.b;
        return c0209e8 != null ? iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, c0209e8) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i = this.a;
        if (i != 0) {
            codedOutputByteBufferNano.writeUInt32(1, i);
        }
        C0209e8 c0209e8 = this.b;
        if (c0209e8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c0209e8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0313i8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.a = codedInputByteBufferNano.readUInt32();
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                if (this.b == null) {
                    this.b = new C0209e8();
                }
                codedInputByteBufferNano.readMessage(this.b);
            }
        }
    }

    public static C0313i8 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0313i8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0313i8 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0313i8) MessageNano.mergeFrom(new C0313i8(), bArr);
    }
}

package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.c8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0158c8 extends MessageNano {
    public static volatile C0158c8[] c;
    public byte[] a;
    public C0261g8 b;

    public C0158c8() {
        a();
    }

    public static C0158c8[] b() {
        if (c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (c == null) {
                        c = new C0158c8[0];
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public final C0158c8 a() {
        this.a = WireFormatNano.EMPTY_BYTES;
        this.b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!Arrays.equals(this.a, WireFormatNano.EMPTY_BYTES)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.a);
        }
        C0261g8 c0261g8 = this.b;
        return c0261g8 != null ? iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, c0261g8) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!Arrays.equals(this.a, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(1, this.a);
        }
        C0261g8 c0261g8 = this.b;
        if (c0261g8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c0261g8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0158c8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.a = codedInputByteBufferNano.readBytes();
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                if (this.b == null) {
                    this.b = new C0261g8();
                }
                codedInputByteBufferNano.readMessage(this.b);
            }
        }
    }

    public static C0158c8 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0158c8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0158c8 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0158c8) MessageNano.mergeFrom(new C0158c8(), bArr);
    }
}

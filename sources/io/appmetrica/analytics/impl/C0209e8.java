package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.e8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0209e8 extends MessageNano {
    public static volatile C0209e8[] e;
    public C0439n8 a;
    public C0489p8 b;
    public C0261g8 c;
    public C0414m8 d;

    public C0209e8() {
        a();
    }

    public static C0209e8[] b() {
        if (e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (e == null) {
                        e = new C0209e8[0];
                    }
                } finally {
                }
            }
        }
        return e;
    }

    public final C0209e8 a() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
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
        if (c0489p8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c0489p8);
        }
        C0261g8 c0261g8 = this.c;
        if (c0261g8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, c0261g8);
        }
        C0414m8 c0414m8 = this.d;
        return c0414m8 != null ? iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(4, c0414m8) : iComputeSerializedSize;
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
        C0261g8 c0261g8 = this.c;
        if (c0261g8 != null) {
            codedOutputByteBufferNano.writeMessage(3, c0261g8);
        }
        C0414m8 c0414m8 = this.d;
        if (c0414m8 != null) {
            codedOutputByteBufferNano.writeMessage(4, c0414m8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0209e8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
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
            } else if (tag == 18) {
                if (this.b == null) {
                    this.b = new C0489p8();
                }
                codedInputByteBufferNano.readMessage(this.b);
            } else if (tag == 26) {
                if (this.c == null) {
                    this.c = new C0261g8();
                }
                codedInputByteBufferNano.readMessage(this.c);
            } else if (tag != 34) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                if (this.d == null) {
                    this.d = new C0414m8();
                }
                codedInputByteBufferNano.readMessage(this.d);
            }
        }
    }

    public static C0209e8 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0209e8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0209e8 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0209e8) MessageNano.mergeFrom(new C0209e8(), bArr);
    }
}

package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.u8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0613u8 extends MessageNano {
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 2;
    public static final int j = 3;
    public static final int k = 4;
    public static final int l = 5;
    public static final int m = 6;
    public static final int n = 7;
    public static volatile C0613u8[] o;
    public int a;
    public C0588t8 b;
    public C0538r8 c;
    public C0563s8 d;
    public C0184d8 e;
    public C0338j8 f;

    public C0613u8() {
        a();
    }

    public static C0613u8[] b() {
        if (o == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (o == null) {
                        o = new C0613u8[0];
                    }
                } finally {
                }
            }
        }
        return o;
    }

    public final C0613u8 a() {
        this.a = 0;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i2 = this.a;
        if (i2 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i2);
        }
        C0588t8 c0588t8 = this.b;
        if (c0588t8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c0588t8);
        }
        C0538r8 c0538r8 = this.c;
        if (c0538r8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, c0538r8);
        }
        C0563s8 c0563s8 = this.d;
        if (c0563s8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, c0563s8);
        }
        C0184d8 c0184d8 = this.e;
        if (c0184d8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, c0184d8);
        }
        C0338j8 c0338j8 = this.f;
        return c0338j8 != null ? iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(6, c0338j8) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i2 = this.a;
        if (i2 != 0) {
            codedOutputByteBufferNano.writeInt32(1, i2);
        }
        C0588t8 c0588t8 = this.b;
        if (c0588t8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c0588t8);
        }
        C0538r8 c0538r8 = this.c;
        if (c0538r8 != null) {
            codedOutputByteBufferNano.writeMessage(3, c0538r8);
        }
        C0563s8 c0563s8 = this.d;
        if (c0563s8 != null) {
            codedOutputByteBufferNano.writeMessage(4, c0563s8);
        }
        C0184d8 c0184d8 = this.e;
        if (c0184d8 != null) {
            codedOutputByteBufferNano.writeMessage(5, c0184d8);
        }
        C0338j8 c0338j8 = this.f;
        if (c0338j8 != null) {
            codedOutputByteBufferNano.writeMessage(6, c0338j8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0613u8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                int int32 = codedInputByteBufferNano.readInt32();
                switch (int32) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        this.a = int32;
                        break;
                }
            } else if (tag == 18) {
                if (this.b == null) {
                    this.b = new C0588t8();
                }
                codedInputByteBufferNano.readMessage(this.b);
            } else if (tag == 26) {
                if (this.c == null) {
                    this.c = new C0538r8();
                }
                codedInputByteBufferNano.readMessage(this.c);
            } else if (tag == 34) {
                if (this.d == null) {
                    this.d = new C0563s8();
                }
                codedInputByteBufferNano.readMessage(this.d);
            } else if (tag == 42) {
                if (this.e == null) {
                    this.e = new C0184d8();
                }
                codedInputByteBufferNano.readMessage(this.e);
            } else if (tag != 50) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                if (this.f == null) {
                    this.f = new C0338j8();
                }
                codedInputByteBufferNano.readMessage(this.f);
            }
        }
    }

    public static C0613u8 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0613u8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0613u8 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0613u8) MessageNano.mergeFrom(new C0613u8(), bArr);
    }
}

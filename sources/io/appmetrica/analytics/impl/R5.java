package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class R5 extends MessageNano {
    public static volatile R5[] d;
    public C0104a6 a;
    public C0104a6[] b;
    public String c;

    public R5() {
        a();
    }

    public static R5[] b() {
        if (d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (d == null) {
                        d = new R5[0];
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public final R5 a() {
        this.a = null;
        this.b = C0104a6.b();
        this.c = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C0104a6 c0104a6 = this.a;
        if (c0104a6 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c0104a6);
        }
        C0104a6[] c0104a6Arr = this.b;
        if (c0104a6Arr != null && c0104a6Arr.length > 0) {
            int i = 0;
            while (true) {
                C0104a6[] c0104a6Arr2 = this.b;
                if (i >= c0104a6Arr2.length) {
                    break;
                }
                C0104a6 c0104a62 = c0104a6Arr2[i];
                if (c0104a62 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(2, c0104a62) + iComputeSerializedSize;
                }
                i++;
            }
        }
        return !this.c.equals("") ? iComputeSerializedSize + CodedOutputByteBufferNano.computeStringSize(3, this.c) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C0104a6 c0104a6 = this.a;
        if (c0104a6 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0104a6);
        }
        C0104a6[] c0104a6Arr = this.b;
        if (c0104a6Arr != null && c0104a6Arr.length > 0) {
            int i = 0;
            while (true) {
                C0104a6[] c0104a6Arr2 = this.b;
                if (i >= c0104a6Arr2.length) {
                    break;
                }
                C0104a6 c0104a62 = c0104a6Arr2[i];
                if (c0104a62 != null) {
                    codedOutputByteBufferNano.writeMessage(2, c0104a62);
                }
                i++;
            }
        }
        if (!this.c.equals("")) {
            codedOutputByteBufferNano.writeString(3, this.c);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final R5 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.a == null) {
                    this.a = new C0104a6();
                }
                codedInputByteBufferNano.readMessage(this.a);
            } else if (tag == 18) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                C0104a6[] c0104a6Arr = this.b;
                int length = c0104a6Arr == null ? 0 : c0104a6Arr.length;
                int i = repeatedFieldArrayLength + length;
                C0104a6[] c0104a6Arr2 = new C0104a6[i];
                if (length != 0) {
                    System.arraycopy(c0104a6Arr, 0, c0104a6Arr2, 0, length);
                }
                while (length < i - 1) {
                    C0104a6 c0104a6 = new C0104a6();
                    c0104a6Arr2[length] = c0104a6;
                    codedInputByteBufferNano.readMessage(c0104a6);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0104a6 c0104a62 = new C0104a6();
                c0104a6Arr2[length] = c0104a62;
                codedInputByteBufferNano.readMessage(c0104a62);
                this.b = c0104a6Arr2;
            } else if (tag != 26) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                this.c = codedInputByteBufferNano.readString();
            }
        }
    }

    public static R5 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new R5().mergeFrom(codedInputByteBufferNano);
    }

    public static R5 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (R5) MessageNano.mergeFrom(new R5(), bArr);
    }
}

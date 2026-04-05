package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.g9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0262g9 extends MessageNano {
    public static final int d = 0;
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = 3;
    public static final int h = 4;
    public static final int i = 5;
    public static final int j = 6;
    public static final int k = 7;
    public static final int l = 8;
    public static final int m = 9;
    public static final int n = 10;
    public static final int o = 11;
    public static final int p = 12;
    public static volatile C0262g9[] q;
    public long a;
    public C0236f9 b;
    public C0210e9[] c;

    public C0262g9() {
        a();
    }

    public static C0262g9[] b() {
        if (q == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (q == null) {
                        q = new C0262g9[0];
                    }
                } finally {
                }
            }
        }
        return q;
    }

    public final C0262g9 a() {
        this.a = 0L;
        this.b = null;
        this.c = C0210e9.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeUInt64Size = CodedOutputByteBufferNano.computeUInt64Size(1, this.a) + super.computeSerializedSize();
        C0236f9 c0236f9 = this.b;
        if (c0236f9 != null) {
            iComputeUInt64Size += CodedOutputByteBufferNano.computeMessageSize(2, c0236f9);
        }
        C0210e9[] c0210e9Arr = this.c;
        if (c0210e9Arr != null && c0210e9Arr.length > 0) {
            int i2 = 0;
            while (true) {
                C0210e9[] c0210e9Arr2 = this.c;
                if (i2 >= c0210e9Arr2.length) {
                    break;
                }
                C0210e9 c0210e9 = c0210e9Arr2[i2];
                if (c0210e9 != null) {
                    iComputeUInt64Size = CodedOutputByteBufferNano.computeMessageSize(3, c0210e9) + iComputeUInt64Size;
                }
                i2++;
            }
        }
        return iComputeUInt64Size;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeUInt64(1, this.a);
        C0236f9 c0236f9 = this.b;
        if (c0236f9 != null) {
            codedOutputByteBufferNano.writeMessage(2, c0236f9);
        }
        C0210e9[] c0210e9Arr = this.c;
        if (c0210e9Arr != null && c0210e9Arr.length > 0) {
            int i2 = 0;
            while (true) {
                C0210e9[] c0210e9Arr2 = this.c;
                if (i2 >= c0210e9Arr2.length) {
                    break;
                }
                C0210e9 c0210e9 = c0210e9Arr2[i2];
                if (c0210e9 != null) {
                    codedOutputByteBufferNano.writeMessage(3, c0210e9);
                }
                i2++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0262g9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.a = codedInputByteBufferNano.readUInt64();
            } else if (tag == 18) {
                if (this.b == null) {
                    this.b = new C0236f9();
                }
                codedInputByteBufferNano.readMessage(this.b);
            } else if (tag != 26) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 26);
                C0210e9[] c0210e9Arr = this.c;
                int length = c0210e9Arr == null ? 0 : c0210e9Arr.length;
                int i2 = repeatedFieldArrayLength + length;
                C0210e9[] c0210e9Arr2 = new C0210e9[i2];
                if (length != 0) {
                    System.arraycopy(c0210e9Arr, 0, c0210e9Arr2, 0, length);
                }
                while (length < i2 - 1) {
                    C0210e9 c0210e9 = new C0210e9();
                    c0210e9Arr2[length] = c0210e9;
                    codedInputByteBufferNano.readMessage(c0210e9);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0210e9 c0210e92 = new C0210e9();
                c0210e9Arr2[length] = c0210e92;
                codedInputByteBufferNano.readMessage(c0210e92);
                this.c = c0210e9Arr2;
            }
        }
    }

    public static C0262g9 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0262g9().mergeFrom(codedInputByteBufferNano);
    }

    public static C0262g9 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0262g9) MessageNano.mergeFrom(new C0262g9(), bArr);
    }
}

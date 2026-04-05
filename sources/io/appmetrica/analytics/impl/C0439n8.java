package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.n8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0439n8 extends MessageNano {
    public static volatile C0439n8[] h;
    public byte[] a;
    public byte[] b;
    public C0235f8 c;
    public C0389l8 d;
    public C0414m8 e;
    public C0414m8 f;
    public C0464o8[] g;

    public C0439n8() {
        a();
    }

    public static C0439n8[] b() {
        if (h == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (h == null) {
                        h = new C0439n8[0];
                    }
                } finally {
                }
            }
        }
        return h;
    }

    public final C0439n8 a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.a = bArr;
        this.b = bArr;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = C0464o8.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.a);
        }
        if (!Arrays.equals(this.b, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(2, this.b);
        }
        C0235f8 c0235f8 = this.c;
        if (c0235f8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, c0235f8);
        }
        C0389l8 c0389l8 = this.d;
        if (c0389l8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, c0389l8);
        }
        C0414m8 c0414m8 = this.e;
        if (c0414m8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, c0414m8);
        }
        C0414m8 c0414m82 = this.f;
        if (c0414m82 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(6, c0414m82);
        }
        C0464o8[] c0464o8Arr = this.g;
        if (c0464o8Arr != null && c0464o8Arr.length > 0) {
            int i = 0;
            while (true) {
                C0464o8[] c0464o8Arr2 = this.g;
                if (i >= c0464o8Arr2.length) {
                    break;
                }
                C0464o8 c0464o8 = c0464o8Arr2[i];
                if (c0464o8 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(7, c0464o8) + iComputeSerializedSize;
                }
                i++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        byte[] bArr = this.a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.a);
        }
        if (!Arrays.equals(this.b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.b);
        }
        C0235f8 c0235f8 = this.c;
        if (c0235f8 != null) {
            codedOutputByteBufferNano.writeMessage(3, c0235f8);
        }
        C0389l8 c0389l8 = this.d;
        if (c0389l8 != null) {
            codedOutputByteBufferNano.writeMessage(4, c0389l8);
        }
        C0414m8 c0414m8 = this.e;
        if (c0414m8 != null) {
            codedOutputByteBufferNano.writeMessage(5, c0414m8);
        }
        C0414m8 c0414m82 = this.f;
        if (c0414m82 != null) {
            codedOutputByteBufferNano.writeMessage(6, c0414m82);
        }
        C0464o8[] c0464o8Arr = this.g;
        if (c0464o8Arr != null && c0464o8Arr.length > 0) {
            int i = 0;
            while (true) {
                C0464o8[] c0464o8Arr2 = this.g;
                if (i >= c0464o8Arr2.length) {
                    break;
                }
                C0464o8 c0464o8 = c0464o8Arr2[i];
                if (c0464o8 != null) {
                    codedOutputByteBufferNano.writeMessage(7, c0464o8);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0439n8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.a = codedInputByteBufferNano.readBytes();
            } else if (tag == 18) {
                this.b = codedInputByteBufferNano.readBytes();
            } else if (tag == 26) {
                if (this.c == null) {
                    this.c = new C0235f8();
                }
                codedInputByteBufferNano.readMessage(this.c);
            } else if (tag == 34) {
                if (this.d == null) {
                    this.d = new C0389l8();
                }
                codedInputByteBufferNano.readMessage(this.d);
            } else if (tag == 42) {
                if (this.e == null) {
                    this.e = new C0414m8();
                }
                codedInputByteBufferNano.readMessage(this.e);
            } else if (tag == 50) {
                if (this.f == null) {
                    this.f = new C0414m8();
                }
                codedInputByteBufferNano.readMessage(this.f);
            } else if (tag != 58) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 58);
                C0464o8[] c0464o8Arr = this.g;
                int length = c0464o8Arr == null ? 0 : c0464o8Arr.length;
                int i = repeatedFieldArrayLength + length;
                C0464o8[] c0464o8Arr2 = new C0464o8[i];
                if (length != 0) {
                    System.arraycopy(c0464o8Arr, 0, c0464o8Arr2, 0, length);
                }
                while (length < i - 1) {
                    C0464o8 c0464o8 = new C0464o8();
                    c0464o8Arr2[length] = c0464o8;
                    codedInputByteBufferNano.readMessage(c0464o8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0464o8 c0464o82 = new C0464o8();
                c0464o8Arr2[length] = c0464o82;
                codedInputByteBufferNano.readMessage(c0464o82);
                this.g = c0464o8Arr2;
            }
        }
    }

    public static C0439n8 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0439n8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0439n8 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0439n8) MessageNano.mergeFrom(new C0439n8(), bArr);
    }
}

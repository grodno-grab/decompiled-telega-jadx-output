package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.h8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0287h8 extends MessageNano {
    public static volatile C0287h8[] f;
    public byte[] a;
    public byte[] b;
    public C0389l8 c;
    public C0313i8[] d;
    public int e;

    public C0287h8() {
        a();
    }

    public static C0287h8[] b() {
        if (f == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f == null) {
                        f = new C0287h8[0];
                    }
                } finally {
                }
            }
        }
        return f;
    }

    public final C0287h8 a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.a = bArr;
        this.b = bArr;
        this.c = null;
        this.d = C0313i8.b();
        this.e = 0;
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
        C0389l8 c0389l8 = this.c;
        if (c0389l8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, c0389l8);
        }
        C0313i8[] c0313i8Arr = this.d;
        if (c0313i8Arr != null && c0313i8Arr.length > 0) {
            int i = 0;
            while (true) {
                C0313i8[] c0313i8Arr2 = this.d;
                if (i >= c0313i8Arr2.length) {
                    break;
                }
                C0313i8 c0313i8 = c0313i8Arr2[i];
                if (c0313i8 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(4, c0313i8) + iComputeSerializedSize;
                }
                i++;
            }
        }
        int i2 = this.e;
        return i2 != 0 ? iComputeSerializedSize + CodedOutputByteBufferNano.computeUInt32Size(5, i2) : iComputeSerializedSize;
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
        C0389l8 c0389l8 = this.c;
        if (c0389l8 != null) {
            codedOutputByteBufferNano.writeMessage(3, c0389l8);
        }
        C0313i8[] c0313i8Arr = this.d;
        if (c0313i8Arr != null && c0313i8Arr.length > 0) {
            int i = 0;
            while (true) {
                C0313i8[] c0313i8Arr2 = this.d;
                if (i >= c0313i8Arr2.length) {
                    break;
                }
                C0313i8 c0313i8 = c0313i8Arr2[i];
                if (c0313i8 != null) {
                    codedOutputByteBufferNano.writeMessage(4, c0313i8);
                }
                i++;
            }
        }
        int i2 = this.e;
        if (i2 != 0) {
            codedOutputByteBufferNano.writeUInt32(5, i2);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0287h8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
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
                    this.c = new C0389l8();
                }
                codedInputByteBufferNano.readMessage(this.c);
            } else if (tag == 34) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 34);
                C0313i8[] c0313i8Arr = this.d;
                int length = c0313i8Arr == null ? 0 : c0313i8Arr.length;
                int i = repeatedFieldArrayLength + length;
                C0313i8[] c0313i8Arr2 = new C0313i8[i];
                if (length != 0) {
                    System.arraycopy(c0313i8Arr, 0, c0313i8Arr2, 0, length);
                }
                while (length < i - 1) {
                    C0313i8 c0313i8 = new C0313i8();
                    c0313i8Arr2[length] = c0313i8;
                    codedInputByteBufferNano.readMessage(c0313i8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0313i8 c0313i82 = new C0313i8();
                c0313i8Arr2[length] = c0313i82;
                codedInputByteBufferNano.readMessage(c0313i82);
                this.d = c0313i8Arr2;
            } else if (tag != 40) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                this.e = codedInputByteBufferNano.readUInt32();
            }
        }
    }

    public static C0287h8 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0287h8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0287h8 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0287h8) MessageNano.mergeFrom(new C0287h8(), bArr);
    }
}

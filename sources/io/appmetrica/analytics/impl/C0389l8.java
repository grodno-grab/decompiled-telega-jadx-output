package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.l8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0389l8 extends MessageNano {
    public static volatile C0389l8[] c;
    public C0364k8[] a;
    public int b;

    public C0389l8() {
        a();
    }

    public static C0389l8[] b() {
        if (c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (c == null) {
                        c = new C0389l8[0];
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public final C0389l8 a() {
        this.a = C0364k8.b();
        this.b = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C0364k8[] c0364k8Arr = this.a;
        if (c0364k8Arr != null && c0364k8Arr.length > 0) {
            int i = 0;
            while (true) {
                C0364k8[] c0364k8Arr2 = this.a;
                if (i >= c0364k8Arr2.length) {
                    break;
                }
                C0364k8 c0364k8 = c0364k8Arr2[i];
                if (c0364k8 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c0364k8) + iComputeSerializedSize;
                }
                i++;
            }
        }
        int i2 = this.b;
        return i2 != 0 ? iComputeSerializedSize + CodedOutputByteBufferNano.computeUInt32Size(2, i2) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C0364k8[] c0364k8Arr = this.a;
        if (c0364k8Arr != null && c0364k8Arr.length > 0) {
            int i = 0;
            while (true) {
                C0364k8[] c0364k8Arr2 = this.a;
                if (i >= c0364k8Arr2.length) {
                    break;
                }
                C0364k8 c0364k8 = c0364k8Arr2[i];
                if (c0364k8 != null) {
                    codedOutputByteBufferNano.writeMessage(1, c0364k8);
                }
                i++;
            }
        }
        int i2 = this.b;
        if (i2 != 0) {
            codedOutputByteBufferNano.writeUInt32(2, i2);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0389l8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                C0364k8[] c0364k8Arr = this.a;
                int length = c0364k8Arr == null ? 0 : c0364k8Arr.length;
                int i = repeatedFieldArrayLength + length;
                C0364k8[] c0364k8Arr2 = new C0364k8[i];
                if (length != 0) {
                    System.arraycopy(c0364k8Arr, 0, c0364k8Arr2, 0, length);
                }
                while (length < i - 1) {
                    C0364k8 c0364k8 = new C0364k8();
                    c0364k8Arr2[length] = c0364k8;
                    codedInputByteBufferNano.readMessage(c0364k8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0364k8 c0364k82 = new C0364k8();
                c0364k8Arr2[length] = c0364k82;
                codedInputByteBufferNano.readMessage(c0364k82);
                this.a = c0364k8Arr2;
            } else if (tag != 16) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                this.b = codedInputByteBufferNano.readUInt32();
            }
        }
    }

    public static C0389l8 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0389l8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0389l8 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0389l8) MessageNano.mergeFrom(new C0389l8(), bArr);
    }
}

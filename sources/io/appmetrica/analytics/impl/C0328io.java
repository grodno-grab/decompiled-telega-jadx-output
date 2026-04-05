package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.io, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0328io extends MessageNano {
    public static volatile C0328io[] b;
    public C0251fo[] a;

    public C0328io() {
        a();
    }

    public static C0328io[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (b == null) {
                        b = new C0328io[0];
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public final C0328io a() {
        this.a = C0251fo.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C0251fo[] c0251foArr = this.a;
        if (c0251foArr != null && c0251foArr.length > 0) {
            int i = 0;
            while (true) {
                C0251fo[] c0251foArr2 = this.a;
                if (i >= c0251foArr2.length) {
                    break;
                }
                C0251fo c0251fo = c0251foArr2[i];
                if (c0251fo != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c0251fo) + iComputeSerializedSize;
                }
                i++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C0251fo[] c0251foArr = this.a;
        if (c0251foArr != null && c0251foArr.length > 0) {
            int i = 0;
            while (true) {
                C0251fo[] c0251foArr2 = this.a;
                if (i >= c0251foArr2.length) {
                    break;
                }
                C0251fo c0251fo = c0251foArr2[i];
                if (c0251fo != null) {
                    codedOutputByteBufferNano.writeMessage(1, c0251fo);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0328io mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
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
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                C0251fo[] c0251foArr = this.a;
                int length = c0251foArr == null ? 0 : c0251foArr.length;
                int i = repeatedFieldArrayLength + length;
                C0251fo[] c0251foArr2 = new C0251fo[i];
                if (length != 0) {
                    System.arraycopy(c0251foArr, 0, c0251foArr2, 0, length);
                }
                while (length < i - 1) {
                    C0251fo c0251fo = new C0251fo();
                    c0251foArr2[length] = c0251fo;
                    codedInputByteBufferNano.readMessage(c0251fo);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0251fo c0251fo2 = new C0251fo();
                c0251foArr2[length] = c0251fo2;
                codedInputByteBufferNano.readMessage(c0251fo2);
                this.a = c0251foArr2;
            }
        }
    }

    public static C0328io b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0328io().mergeFrom(codedInputByteBufferNano);
    }

    public static C0328io a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0328io) MessageNano.mergeFrom(new C0328io(), bArr);
    }
}

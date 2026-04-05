package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.w3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0658w3 extends MessageNano {
    public static volatile C0658w3[] b;
    public C0633v3[] a;

    public C0658w3() {
        a();
    }

    public static C0658w3[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (b == null) {
                        b = new C0658w3[0];
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public final C0658w3 a() {
        this.a = C0633v3.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C0633v3[] c0633v3Arr = this.a;
        if (c0633v3Arr != null && c0633v3Arr.length > 0) {
            int i = 0;
            while (true) {
                C0633v3[] c0633v3Arr2 = this.a;
                if (i >= c0633v3Arr2.length) {
                    break;
                }
                C0633v3 c0633v3 = c0633v3Arr2[i];
                if (c0633v3 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c0633v3) + iComputeSerializedSize;
                }
                i++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C0633v3[] c0633v3Arr = this.a;
        if (c0633v3Arr != null && c0633v3Arr.length > 0) {
            int i = 0;
            while (true) {
                C0633v3[] c0633v3Arr2 = this.a;
                if (i >= c0633v3Arr2.length) {
                    break;
                }
                C0633v3 c0633v3 = c0633v3Arr2[i];
                if (c0633v3 != null) {
                    codedOutputByteBufferNano.writeMessage(1, c0633v3);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0658w3 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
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
                C0633v3[] c0633v3Arr = this.a;
                int length = c0633v3Arr == null ? 0 : c0633v3Arr.length;
                int i = repeatedFieldArrayLength + length;
                C0633v3[] c0633v3Arr2 = new C0633v3[i];
                if (length != 0) {
                    System.arraycopy(c0633v3Arr, 0, c0633v3Arr2, 0, length);
                }
                while (length < i - 1) {
                    C0633v3 c0633v3 = new C0633v3();
                    c0633v3Arr2[length] = c0633v3;
                    codedInputByteBufferNano.readMessage(c0633v3);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0633v3 c0633v32 = new C0633v3();
                c0633v3Arr2[length] = c0633v32;
                codedInputByteBufferNano.readMessage(c0633v32);
                this.a = c0633v3Arr2;
            }
        }
    }

    public static C0658w3 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0658w3().mergeFrom(codedInputByteBufferNano);
    }

    public static C0658w3 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0658w3) MessageNano.mergeFrom(new C0658w3(), bArr);
    }
}

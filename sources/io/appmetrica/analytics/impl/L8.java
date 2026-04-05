package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class L8 extends MessageNano {
    public static volatile L8[] b;
    public K8[] a;

    public L8() {
        a();
    }

    public static L8[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (b == null) {
                        b = new L8[0];
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public final L8 a() {
        this.a = K8.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        K8[] k8Arr = this.a;
        if (k8Arr != null && k8Arr.length > 0) {
            int i = 0;
            while (true) {
                K8[] k8Arr2 = this.a;
                if (i >= k8Arr2.length) {
                    break;
                }
                K8 k8 = k8Arr2[i];
                if (k8 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, k8) + iComputeSerializedSize;
                }
                i++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        K8[] k8Arr = this.a;
        if (k8Arr != null && k8Arr.length > 0) {
            int i = 0;
            while (true) {
                K8[] k8Arr2 = this.a;
                if (i >= k8Arr2.length) {
                    break;
                }
                K8 k8 = k8Arr2[i];
                if (k8 != null) {
                    codedOutputByteBufferNano.writeMessage(1, k8);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final L8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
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
                K8[] k8Arr = this.a;
                int length = k8Arr == null ? 0 : k8Arr.length;
                int i = repeatedFieldArrayLength + length;
                K8[] k8Arr2 = new K8[i];
                if (length != 0) {
                    System.arraycopy(k8Arr, 0, k8Arr2, 0, length);
                }
                while (length < i - 1) {
                    K8 k8 = new K8();
                    k8Arr2[length] = k8;
                    codedInputByteBufferNano.readMessage(k8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                K8 k82 = new K8();
                k8Arr2[length] = k82;
                codedInputByteBufferNano.readMessage(k82);
                this.a = k8Arr2;
            }
        }
    }

    public static L8 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new L8().mergeFrom(codedInputByteBufferNano);
    }

    public static L8 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (L8) MessageNano.mergeFrom(new L8(), bArr);
    }
}

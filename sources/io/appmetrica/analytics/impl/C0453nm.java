package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.nm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0453nm extends MessageNano {
    public static volatile C0453nm[] b;
    public C0428mm[] a;

    public C0453nm() {
        a();
    }

    public static C0453nm[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (b == null) {
                        b = new C0453nm[0];
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public final C0453nm a() {
        this.a = C0428mm.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C0428mm[] c0428mmArr = this.a;
        if (c0428mmArr != null && c0428mmArr.length > 0) {
            int i = 0;
            while (true) {
                C0428mm[] c0428mmArr2 = this.a;
                if (i >= c0428mmArr2.length) {
                    break;
                }
                C0428mm c0428mm = c0428mmArr2[i];
                if (c0428mm != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c0428mm) + iComputeSerializedSize;
                }
                i++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C0428mm[] c0428mmArr = this.a;
        if (c0428mmArr != null && c0428mmArr.length > 0) {
            int i = 0;
            while (true) {
                C0428mm[] c0428mmArr2 = this.a;
                if (i >= c0428mmArr2.length) {
                    break;
                }
                C0428mm c0428mm = c0428mmArr2[i];
                if (c0428mm != null) {
                    codedOutputByteBufferNano.writeMessage(1, c0428mm);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0453nm mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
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
                C0428mm[] c0428mmArr = this.a;
                int length = c0428mmArr == null ? 0 : c0428mmArr.length;
                int i = repeatedFieldArrayLength + length;
                C0428mm[] c0428mmArr2 = new C0428mm[i];
                if (length != 0) {
                    System.arraycopy(c0428mmArr, 0, c0428mmArr2, 0, length);
                }
                while (length < i - 1) {
                    C0428mm c0428mm = new C0428mm();
                    c0428mmArr2[length] = c0428mm;
                    codedInputByteBufferNano.readMessage(c0428mm);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0428mm c0428mm2 = new C0428mm();
                c0428mmArr2[length] = c0428mm2;
                codedInputByteBufferNano.readMessage(c0428mm2);
                this.a = c0428mmArr2;
            }
        }
    }

    public static C0453nm b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0453nm().mergeFrom(codedInputByteBufferNano);
    }

    public static C0453nm a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0453nm) MessageNano.mergeFrom(new C0453nm(), bArr);
    }
}

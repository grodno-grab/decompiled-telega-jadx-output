package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class Kk extends MessageNano {
    public static volatile Kk[] b;
    public Lk[] a;

    public Kk() {
        a();
    }

    public static Kk[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (b == null) {
                        b = new Kk[0];
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public final Kk a() {
        this.a = Lk.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        Lk[] lkArr = this.a;
        if (lkArr != null && lkArr.length > 0) {
            int i = 0;
            while (true) {
                Lk[] lkArr2 = this.a;
                if (i >= lkArr2.length) {
                    break;
                }
                Lk lk = lkArr2[i];
                if (lk != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, lk) + iComputeSerializedSize;
                }
                i++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        Lk[] lkArr = this.a;
        if (lkArr != null && lkArr.length > 0) {
            int i = 0;
            while (true) {
                Lk[] lkArr2 = this.a;
                if (i >= lkArr2.length) {
                    break;
                }
                Lk lk = lkArr2[i];
                if (lk != null) {
                    codedOutputByteBufferNano.writeMessage(1, lk);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Kk mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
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
                Lk[] lkArr = this.a;
                int length = lkArr == null ? 0 : lkArr.length;
                int i = repeatedFieldArrayLength + length;
                Lk[] lkArr2 = new Lk[i];
                if (length != 0) {
                    System.arraycopy(lkArr, 0, lkArr2, 0, length);
                }
                while (length < i - 1) {
                    Lk lk = new Lk();
                    lkArr2[length] = lk;
                    codedInputByteBufferNano.readMessage(lk);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                Lk lk2 = new Lk();
                lkArr2[length] = lk2;
                codedInputByteBufferNano.readMessage(lk2);
                this.a = lkArr2;
            }
        }
    }

    public static Kk b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new Kk().mergeFrom(codedInputByteBufferNano);
    }

    public static Kk a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (Kk) MessageNano.mergeFrom(new Kk(), bArr);
    }
}

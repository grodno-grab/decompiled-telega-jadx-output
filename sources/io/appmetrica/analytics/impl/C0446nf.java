package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.nf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0446nf extends MessageNano {
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 3;
    public static volatile C0446nf[] g;
    public C0396lf a;
    public C0421mf[] b;

    public C0446nf() {
        a();
    }

    public static C0446nf[] b() {
        if (g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (g == null) {
                        g = new C0446nf[0];
                    }
                } finally {
                }
            }
        }
        return g;
    }

    public final C0446nf a() {
        this.a = null;
        this.b = C0421mf.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C0396lf c0396lf = this.a;
        if (c0396lf != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c0396lf);
        }
        C0421mf[] c0421mfArr = this.b;
        if (c0421mfArr != null && c0421mfArr.length > 0) {
            int i = 0;
            while (true) {
                C0421mf[] c0421mfArr2 = this.b;
                if (i >= c0421mfArr2.length) {
                    break;
                }
                C0421mf c0421mf = c0421mfArr2[i];
                if (c0421mf != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(2, c0421mf) + iComputeSerializedSize;
                }
                i++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C0396lf c0396lf = this.a;
        if (c0396lf != null) {
            codedOutputByteBufferNano.writeMessage(1, c0396lf);
        }
        C0421mf[] c0421mfArr = this.b;
        if (c0421mfArr != null && c0421mfArr.length > 0) {
            int i = 0;
            while (true) {
                C0421mf[] c0421mfArr2 = this.b;
                if (i >= c0421mfArr2.length) {
                    break;
                }
                C0421mf c0421mf = c0421mfArr2[i];
                if (c0421mf != null) {
                    codedOutputByteBufferNano.writeMessage(2, c0421mf);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0446nf mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.a == null) {
                    this.a = new C0396lf();
                }
                codedInputByteBufferNano.readMessage(this.a);
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                C0421mf[] c0421mfArr = this.b;
                int length = c0421mfArr == null ? 0 : c0421mfArr.length;
                int i = repeatedFieldArrayLength + length;
                C0421mf[] c0421mfArr2 = new C0421mf[i];
                if (length != 0) {
                    System.arraycopy(c0421mfArr, 0, c0421mfArr2, 0, length);
                }
                while (length < i - 1) {
                    C0421mf c0421mf = new C0421mf();
                    c0421mfArr2[length] = c0421mf;
                    codedInputByteBufferNano.readMessage(c0421mf);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0421mf c0421mf2 = new C0421mf();
                c0421mfArr2[length] = c0421mf2;
                codedInputByteBufferNano.readMessage(c0421mf2);
                this.b = c0421mfArr2;
            }
        }
    }

    public static C0446nf b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0446nf().mergeFrom(codedInputByteBufferNano);
    }

    public static C0446nf a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0446nf) MessageNano.mergeFrom(new C0446nf(), bArr);
    }
}

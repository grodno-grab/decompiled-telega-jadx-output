package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.x3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0683x3 extends MessageNano {
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 3;
    public static volatile C0683x3[] g;
    public C0608u3 a;
    public C0608u3[] b;

    public C0683x3() {
        a();
    }

    public static C0683x3[] b() {
        if (g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (g == null) {
                        g = new C0683x3[0];
                    }
                } finally {
                }
            }
        }
        return g;
    }

    public final C0683x3 a() {
        this.a = null;
        this.b = C0608u3.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C0608u3 c0608u3 = this.a;
        if (c0608u3 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c0608u3);
        }
        C0608u3[] c0608u3Arr = this.b;
        if (c0608u3Arr != null && c0608u3Arr.length > 0) {
            int i = 0;
            while (true) {
                C0608u3[] c0608u3Arr2 = this.b;
                if (i >= c0608u3Arr2.length) {
                    break;
                }
                C0608u3 c0608u32 = c0608u3Arr2[i];
                if (c0608u32 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(2, c0608u32) + iComputeSerializedSize;
                }
                i++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C0608u3 c0608u3 = this.a;
        if (c0608u3 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0608u3);
        }
        C0608u3[] c0608u3Arr = this.b;
        if (c0608u3Arr != null && c0608u3Arr.length > 0) {
            int i = 0;
            while (true) {
                C0608u3[] c0608u3Arr2 = this.b;
                if (i >= c0608u3Arr2.length) {
                    break;
                }
                C0608u3 c0608u32 = c0608u3Arr2[i];
                if (c0608u32 != null) {
                    codedOutputByteBufferNano.writeMessage(2, c0608u32);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0683x3 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.a == null) {
                    this.a = new C0608u3();
                }
                codedInputByteBufferNano.readMessage(this.a);
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                C0608u3[] c0608u3Arr = this.b;
                int length = c0608u3Arr == null ? 0 : c0608u3Arr.length;
                int i = repeatedFieldArrayLength + length;
                C0608u3[] c0608u3Arr2 = new C0608u3[i];
                if (length != 0) {
                    System.arraycopy(c0608u3Arr, 0, c0608u3Arr2, 0, length);
                }
                while (length < i - 1) {
                    C0608u3 c0608u3 = new C0608u3();
                    c0608u3Arr2[length] = c0608u3;
                    codedInputByteBufferNano.readMessage(c0608u3);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0608u3 c0608u32 = new C0608u3();
                c0608u3Arr2[length] = c0608u32;
                codedInputByteBufferNano.readMessage(c0608u32);
                this.b = c0608u3Arr2;
            }
        }
    }

    public static C0683x3 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0683x3().mergeFrom(codedInputByteBufferNano);
    }

    public static C0683x3 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0683x3) MessageNano.mergeFrom(new C0683x3(), bArr);
    }
}

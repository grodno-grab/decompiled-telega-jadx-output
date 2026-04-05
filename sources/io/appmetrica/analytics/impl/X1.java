package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class X1 extends MessageNano {
    public static volatile X1[] d;
    public W1[] a;
    public V1 b;
    public String[] c;

    public X1() {
        a();
    }

    public static X1[] b() {
        if (d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (d == null) {
                        d = new X1[0];
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public final X1 a() {
        this.a = W1.b();
        this.b = null;
        this.c = WireFormatNano.EMPTY_STRING_ARRAY;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        W1[] w1Arr = this.a;
        int i = 0;
        if (w1Arr != null && w1Arr.length > 0) {
            int i2 = 0;
            while (true) {
                W1[] w1Arr2 = this.a;
                if (i2 >= w1Arr2.length) {
                    break;
                }
                W1 w1 = w1Arr2[i2];
                if (w1 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, w1) + iComputeSerializedSize;
                }
                i2++;
            }
        }
        V1 v1 = this.b;
        if (v1 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, v1);
        }
        String[] strArr = this.c;
        if (strArr == null || strArr.length <= 0) {
            return iComputeSerializedSize;
        }
        int iComputeStringSizeNoTag = 0;
        int i3 = 0;
        while (true) {
            String[] strArr2 = this.c;
            if (i >= strArr2.length) {
                return iComputeSerializedSize + iComputeStringSizeNoTag + i3;
            }
            String str = strArr2[i];
            if (str != null) {
                i3++;
                iComputeStringSizeNoTag = CodedOutputByteBufferNano.computeStringSizeNoTag(str) + iComputeStringSizeNoTag;
            }
            i++;
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        W1[] w1Arr = this.a;
        int i = 0;
        if (w1Arr != null && w1Arr.length > 0) {
            int i2 = 0;
            while (true) {
                W1[] w1Arr2 = this.a;
                if (i2 >= w1Arr2.length) {
                    break;
                }
                W1 w1 = w1Arr2[i2];
                if (w1 != null) {
                    codedOutputByteBufferNano.writeMessage(1, w1);
                }
                i2++;
            }
        }
        V1 v1 = this.b;
        if (v1 != null) {
            codedOutputByteBufferNano.writeMessage(2, v1);
        }
        String[] strArr = this.c;
        if (strArr != null && strArr.length > 0) {
            while (true) {
                String[] strArr2 = this.c;
                if (i >= strArr2.length) {
                    break;
                }
                String str = strArr2[i];
                if (str != null) {
                    codedOutputByteBufferNano.writeString(3, str);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final X1 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                W1[] w1Arr = this.a;
                int length = w1Arr == null ? 0 : w1Arr.length;
                int i = repeatedFieldArrayLength + length;
                W1[] w1Arr2 = new W1[i];
                if (length != 0) {
                    System.arraycopy(w1Arr, 0, w1Arr2, 0, length);
                }
                while (length < i - 1) {
                    W1 w1 = new W1();
                    w1Arr2[length] = w1;
                    codedInputByteBufferNano.readMessage(w1);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                W1 w12 = new W1();
                w1Arr2[length] = w12;
                codedInputByteBufferNano.readMessage(w12);
                this.a = w1Arr2;
            } else if (tag == 18) {
                if (this.b == null) {
                    this.b = new V1();
                }
                codedInputByteBufferNano.readMessage(this.b);
            } else if (tag != 26) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 26);
                String[] strArr = this.c;
                int length2 = strArr == null ? 0 : strArr.length;
                int i2 = repeatedFieldArrayLength2 + length2;
                String[] strArr2 = new String[i2];
                if (length2 != 0) {
                    System.arraycopy(strArr, 0, strArr2, 0, length2);
                }
                while (length2 < i2 - 1) {
                    strArr2[length2] = codedInputByteBufferNano.readString();
                    codedInputByteBufferNano.readTag();
                    length2++;
                }
                strArr2[length2] = codedInputByteBufferNano.readString();
                this.c = strArr2;
            }
        }
    }

    public static X1 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new X1().mergeFrom(codedInputByteBufferNano);
    }

    public static X1 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (X1) MessageNano.mergeFrom(new X1(), bArr);
    }
}

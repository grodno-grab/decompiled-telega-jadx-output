package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.m8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0414m8 extends MessageNano {
    public static volatile C0414m8[] c;
    public C0158c8 a;
    public C0158c8[] b;

    public C0414m8() {
        a();
    }

    public static C0414m8[] b() {
        if (c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (c == null) {
                        c = new C0414m8[0];
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public final C0414m8 a() {
        this.a = null;
        this.b = C0158c8.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C0158c8 c0158c8 = this.a;
        if (c0158c8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c0158c8);
        }
        C0158c8[] c0158c8Arr = this.b;
        if (c0158c8Arr != null && c0158c8Arr.length > 0) {
            int i = 0;
            while (true) {
                C0158c8[] c0158c8Arr2 = this.b;
                if (i >= c0158c8Arr2.length) {
                    break;
                }
                C0158c8 c0158c82 = c0158c8Arr2[i];
                if (c0158c82 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(2, c0158c82) + iComputeSerializedSize;
                }
                i++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C0158c8 c0158c8 = this.a;
        if (c0158c8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0158c8);
        }
        C0158c8[] c0158c8Arr = this.b;
        if (c0158c8Arr != null && c0158c8Arr.length > 0) {
            int i = 0;
            while (true) {
                C0158c8[] c0158c8Arr2 = this.b;
                if (i >= c0158c8Arr2.length) {
                    break;
                }
                C0158c8 c0158c82 = c0158c8Arr2[i];
                if (c0158c82 != null) {
                    codedOutputByteBufferNano.writeMessage(2, c0158c82);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0414m8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.a == null) {
                    this.a = new C0158c8();
                }
                codedInputByteBufferNano.readMessage(this.a);
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                C0158c8[] c0158c8Arr = this.b;
                int length = c0158c8Arr == null ? 0 : c0158c8Arr.length;
                int i = repeatedFieldArrayLength + length;
                C0158c8[] c0158c8Arr2 = new C0158c8[i];
                if (length != 0) {
                    System.arraycopy(c0158c8Arr, 0, c0158c8Arr2, 0, length);
                }
                while (length < i - 1) {
                    C0158c8 c0158c8 = new C0158c8();
                    c0158c8Arr2[length] = c0158c8;
                    codedInputByteBufferNano.readMessage(c0158c8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0158c8 c0158c82 = new C0158c8();
                c0158c8Arr2[length] = c0158c82;
                codedInputByteBufferNano.readMessage(c0158c82);
                this.b = c0158c8Arr2;
            }
        }
    }

    public static C0414m8 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0414m8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0414m8 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0414m8) MessageNano.mergeFrom(new C0414m8(), bArr);
    }
}

package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.mm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0428mm extends MessageNano {
    public static volatile C0428mm[] c;
    public String a;
    public C0403lm b;

    public C0428mm() {
        a();
    }

    public static C0428mm[] b() {
        if (c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (c == null) {
                        c = new C0428mm[0];
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public final C0428mm a() {
        this.a = "";
        this.b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.a);
        }
        C0403lm c0403lm = this.b;
        return c0403lm != null ? iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, c0403lm) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.a);
        }
        C0403lm c0403lm = this.b;
        if (c0403lm != null) {
            codedOutputByteBufferNano.writeMessage(2, c0403lm);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0428mm mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.a = codedInputByteBufferNano.readString();
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                if (this.b == null) {
                    this.b = new C0403lm();
                }
                codedInputByteBufferNano.readMessage(this.b);
            }
        }
    }

    public static C0428mm b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0428mm().mergeFrom(codedInputByteBufferNano);
    }

    public static C0428mm a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0428mm) MessageNano.mergeFrom(new C0428mm(), bArr);
    }
}

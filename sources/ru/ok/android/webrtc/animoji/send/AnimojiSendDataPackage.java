package ru.ok.android.webrtc.animoji.send;

import android.graphics.Color;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.animoji.util.AnimojiDataPackagePayload;
import ru.ok.android.webrtc.animoji.util.DataChannelSendablePackage;

/* JADX INFO: loaded from: classes5.dex */
public final class AnimojiSendDataPackage implements DataChannelSendablePackage {
    public static final Companion Companion = new Companion(null);
    public final int a;
    public final int b;
    public final AnimojiDataPackagePayload.AnimojiSendPackagePayload c;

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final AnimojiSendDataPackage create(int i, int i2, AnimojiDataPackagePayload.AnimojiSendPackagePayload payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            if (i == 1 && (payload instanceof AnimojiDataPackagePayload.BgColor)) {
                return null;
            }
            return new AnimojiSendDataPackage(i, i2, payload, null);
        }
    }

    public AnimojiSendDataPackage(int i, int i2, AnimojiDataPackagePayload.AnimojiSendPackagePayload animojiSendPackagePayload, DefaultConstructorMarker defaultConstructorMarker) {
        this.a = i;
        this.b = i2;
        this.c = animojiSendPackagePayload;
    }

    @Override // ru.ok.android.webrtc.animoji.util.DataChannelSendablePackage
    public byte[] toByteArray(int i) {
        int length;
        float[] data;
        int i2 = 0;
        int i3 = 1;
        if (this.a == 1) {
            AnimojiDataPackagePayload.AnimojiSendPackagePayload animojiSendPackagePayload = this.c;
            boolean z = animojiSendPackagePayload instanceof AnimojiDataPackagePayload.EOS;
            if (animojiSendPackagePayload instanceof AnimojiDataPackagePayload.AnimojiData) {
                data = ((AnimojiDataPackagePayload.AnimojiData) animojiSendPackagePayload).getData();
            } else {
                if (!z) {
                    if (animojiSendPackagePayload instanceof AnimojiDataPackagePayload.BgColor) {
                        throw new IllegalStateException("Internal error AnimojiSendDataPackage");
                    }
                    throw new NoWhenBranchMatchedException();
                }
                data = new float[0];
            }
            byte[] bArr = new byte[(data.length * 4) + 10];
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byte b = z ? (byte) 1 : (byte) 0;
            byteBufferWrap.put((byte) 1);
            byteBufferWrap.putShort((short) i);
            byteBufferWrap.putInt(this.b);
            byteBufferWrap.putShort((short) 0);
            byteBufferWrap.put(b);
            byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
            int length2 = data.length;
            while (i2 < length2) {
                byteBufferWrap.putFloat(data[i2]);
                i2++;
            }
            return bArr;
        }
        AnimojiDataPackagePayload.AnimojiSendPackagePayload animojiSendPackagePayload2 = this.c;
        if (animojiSendPackagePayload2 instanceof AnimojiDataPackagePayload.AnimojiData) {
            length = ((AnimojiDataPackagePayload.AnimojiData) animojiSendPackagePayload2).getData().length;
        } else if (animojiSendPackagePayload2 instanceof AnimojiDataPackagePayload.BgColor) {
            length = 3;
        } else {
            if (!(animojiSendPackagePayload2 instanceof AnimojiDataPackagePayload.EOS)) {
                throw new NoWhenBranchMatchedException();
            }
            length = 0;
        }
        byte[] bArr2 = new byte[length + 12];
        ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr2);
        AnimojiDataPackagePayload.AnimojiSendPackagePayload animojiSendPackagePayload3 = this.c;
        if (animojiSendPackagePayload3 instanceof AnimojiDataPackagePayload.AnimojiData) {
            i3 = 0;
        } else if (animojiSendPackagePayload3 instanceof AnimojiDataPackagePayload.BgColor) {
            i3 = 2;
        } else if (!(animojiSendPackagePayload3 instanceof AnimojiDataPackagePayload.EOS)) {
            throw new NoWhenBranchMatchedException();
        }
        byteBufferWrap2.put((byte) 2);
        byteBufferWrap2.putShort((short) i);
        byteBufferWrap2.putInt(this.b);
        byteBufferWrap2.putInt(0);
        byteBufferWrap2.put((byte) i3);
        byteBufferWrap2.order(ByteOrder.LITTLE_ENDIAN);
        AnimojiDataPackagePayload.AnimojiSendPackagePayload animojiSendPackagePayload4 = this.c;
        if (animojiSendPackagePayload4 instanceof AnimojiDataPackagePayload.AnimojiData) {
            int length3 = ((AnimojiDataPackagePayload.AnimojiData) animojiSendPackagePayload4).getData().length;
            while (i2 < length3) {
                byteBufferWrap2.put((byte) (r8[i2] * 255.0f));
                i2++;
            }
            return bArr2;
        }
        if (!(animojiSendPackagePayload4 instanceof AnimojiDataPackagePayload.BgColor)) {
            Intrinsics.areEqual(animojiSendPackagePayload4, AnimojiDataPackagePayload.EOS.INSTANCE);
            return bArr2;
        }
        byte bRed = (byte) Color.red(((AnimojiDataPackagePayload.BgColor) animojiSendPackagePayload4).getColor());
        byte bGreen = (byte) Color.green(((AnimojiDataPackagePayload.BgColor) this.c).getColor());
        byte bBlue = (byte) Color.blue(((AnimojiDataPackagePayload.BgColor) this.c).getColor());
        byteBufferWrap2.put(bRed);
        byteBufferWrap2.put(bGreen);
        byteBufferWrap2.put(bBlue);
        return bArr2;
    }
}

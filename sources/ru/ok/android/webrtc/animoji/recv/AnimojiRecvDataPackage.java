package ru.ok.android.webrtc.animoji.recv;

import android.graphics.Color;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.animoji.util.AnimojiDataPackagePayload;

/* JADX INFO: loaded from: classes5.dex */
public final class AnimojiRecvDataPackage {
    public static final Companion Companion = new Companion(null);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final byte e;
    public final AnimojiDataPackagePayload f;

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final AnimojiRecvDataPackage fromByteArray(byte[] source) {
            AnimojiDataPackagePayload animojiData;
            AnimojiDataPackagePayload bgColor;
            Intrinsics.checkNotNullParameter(source, "source");
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(source);
            byte b = byteBufferWrap.get();
            Intrinsics.checkNotNull(byteBufferWrap);
            int i = byteBufferWrap.getShort() & 65535;
            int i2 = byteBufferWrap.getInt();
            int i3 = b == 1 ? 65535 & byteBufferWrap.getShort() : byteBufferWrap.getInt();
            byte b2 = byteBufferWrap.get();
            ByteBuffer byteBufferSlice = byteBufferWrap.slice();
            byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
            int i4 = 0;
            if (b == 1) {
                int iRemaining = byteBufferSlice.remaining() / 4;
                float[] fArr = new float[iRemaining];
                while (i4 < iRemaining) {
                    fArr[i4] = byteBufferSlice.getFloat();
                    i4++;
                }
                animojiData = new AnimojiDataPackagePayload.AnimojiData(fArr);
            } else if (b2 == 0) {
                int iRemaining2 = byteBufferSlice.remaining();
                float[] fArr2 = new float[iRemaining2];
                while (i4 < iRemaining2) {
                    Companion companion = AnimojiRecvDataPackage.Companion;
                    Intrinsics.checkNotNull(byteBufferSlice);
                    companion.getClass();
                    fArr2[i4] = (byteBufferSlice.get() & 255) * 0.003921569f;
                    i4++;
                }
                animojiData = new AnimojiDataPackagePayload.AnimojiData(fArr2);
            } else if (b2 != 1) {
                if (b2 != 2) {
                    Intrinsics.checkNotNull(byteBufferSlice);
                    bgColor = new AnimojiDataPackagePayload.Unknown(byteBufferSlice);
                } else {
                    Intrinsics.checkNotNull(byteBufferSlice);
                    bgColor = new AnimojiDataPackagePayload.BgColor(Color.rgb(byteBufferSlice.get() & 255, byteBufferSlice.get() & 255, byteBufferSlice.get() & 255));
                }
                animojiData = bgColor;
            } else {
                animojiData = AnimojiDataPackagePayload.EOS.INSTANCE;
            }
            return new AnimojiRecvDataPackage(b, i, i2, i3, b2, animojiData);
        }
    }

    public AnimojiRecvDataPackage(int i, int i2, int i3, int i4, byte b, AnimojiDataPackagePayload payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = b;
        this.f = payload;
    }

    public final AnimojiDataPackagePayload getPayload() {
        return this.f;
    }

    public final int getSsrc() {
        return this.d;
    }
}

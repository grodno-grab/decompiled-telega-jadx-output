package ru.ok.android.webrtc.animoji.util;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AnimojiDataPackagePayload {
    public static final Companion Companion = new Companion(null);

    public static final class AnimojiData extends AnimojiSendPackagePayload {
        public final float[] a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnimojiData(float[] data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.a = data;
        }

        public final float[] getData() {
            return this.a;
        }
    }

    public static abstract class AnimojiSendPackagePayload extends AnimojiDataPackagePayload {
        public AnimojiSendPackagePayload(DefaultConstructorMarker defaultConstructorMarker) {
            super(null);
        }
    }

    public static final class BgColor extends AnimojiSendPackagePayload {
        public final int a;

        public BgColor(int i) {
            super(null);
            this.a = i;
        }

        public final int getColor() {
            return this.a;
        }
    }

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public static final class EOS extends AnimojiSendPackagePayload {
        public static final EOS INSTANCE = new EOS();

        public EOS() {
            super(null);
        }
    }

    public static final class Unknown extends AnimojiDataPackagePayload {
        public final ByteBuffer a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Unknown(ByteBuffer raw) {
            super(null);
            Intrinsics.checkNotNullParameter(raw, "raw");
            this.a = raw;
        }
    }

    public AnimojiDataPackagePayload(DefaultConstructorMarker defaultConstructorMarker) {
    }
}

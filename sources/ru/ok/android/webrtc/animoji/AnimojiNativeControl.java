package ru.ok.android.webrtc.animoji;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.NativeDoubleArrayConsumer;
import ru.ok.android.webrtc.SharedPeerConnectionFactory;
import ru.ok.android.webrtc.animoji.render.api.AnimojiDataSupplierInterface;
import ru.ok.android.webrtc.animoji.stats.AnimojiStatHandle;

/* JADX INFO: loaded from: classes5.dex */
public final class AnimojiNativeControl {
    public static final Companion Companion = new Companion(null);
    public static final NativeDoubleArrayConsumer.Consumer h = new NativeDoubleArrayConsumer.Consumer() { // from class: ru.ok.android.webrtc.animoji.AnimojiNativeControl$$ExternalSyntheticLambda0
        @Override // org.webrtc.NativeDoubleArrayConsumer.Consumer
        public final void consume(Double[] dArr) {
            AnimojiNativeControl.a(dArr);
        }
    };
    public final AnimojiCore a;
    public final SharedPeerConnectionFactory b;
    public final AnimojiDataSupplierInterface c;
    public final AnimojiStatHandle d;
    public Boolean e;
    public String f;
    public NativeDoubleArrayConsumer.Consumer g;

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public AnimojiNativeControl(AnimojiCore core, SharedPeerConnectionFactory peerConnectionFactory, AnimojiDataSupplierInterface dataSupplier, AnimojiStatHandle statHandle) {
        Intrinsics.checkNotNullParameter(core, "core");
        Intrinsics.checkNotNullParameter(peerConnectionFactory, "peerConnectionFactory");
        Intrinsics.checkNotNullParameter(dataSupplier, "dataSupplier");
        Intrinsics.checkNotNullParameter(statHandle, "statHandle");
        this.a = core;
        this.b = peerConnectionFactory;
        this.c = dataSupplier;
        this.d = statHandle;
        this.f = "";
        this.g = h;
    }

    public static final void a(Double[] dArr) {
    }

    public final void setConsumer(NativeDoubleArrayConsumer.Consumer consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        setConsumerProp(consumer);
    }

    public final void setConsumerProp(NativeDoubleArrayConsumer.Consumer value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.g, value)) {
            return;
        }
        this.g = value;
        a();
    }

    public final void setEnabled(boolean z) {
        if (this.c.enabled()) {
            String modelPath = this.c.getModelPath();
            if (Intrinsics.areEqual(this.e, Boolean.valueOf(z)) && Intrinsics.areEqual(this.f, modelPath)) {
                return;
            }
            this.e = Boolean.valueOf(z);
            this.f = modelPath;
            a();
        }
    }

    public final void a() {
        this.d.onMlParams(this.e, this.f);
        Boolean bool = this.e;
        if (bool != null) {
            final boolean zBooleanValue = bool.booleanValue();
            this.b.getExecutor().submit(new Runnable() { // from class: ru.ok.android.webrtc.animoji.AnimojiNativeControl$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AnimojiNativeControl.a(this.f$0, zBooleanValue);
                }
            });
            this.a.onMyAnimojiSettingsChanged(zBooleanValue);
        }
    }

    public static final void a(AnimojiNativeControl this$0, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.b.getFactory().setAnimojiParams(z, this$0.f, this$0.g);
    }
}

package ru.ok.android.webrtc.di.factory;

import kotlin.jvm.internal.Intrinsics;
import org.webrtc.EglBase;
import ru.ok.android.webrtc.Call;
import ru.ok.android.webrtc.MutableMediaSettings;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.SharedPeerConnectionFactory;
import ru.ok.android.webrtc.animoji.AnimojiCore;
import ru.ok.android.webrtc.animoji.render.api.AnimojiDataSupplierInterface;
import ru.ok.android.webrtc.protocol.mappings.MappingProcessor;

/* JADX INFO: loaded from: classes5.dex */
public final class AnimojiCoreFactory {
    public final SharedPeerConnectionFactory a;
    public final RTCLog b;
    public final MappingProcessor c;
    public final AnimojiDataSupplierInterface d;
    public final MutableMediaSettings e;
    public final EglBase f;

    public AnimojiCoreFactory(SharedPeerConnectionFactory peerConnectionFactory, RTCLog logger, MappingProcessor mappingProcessor, AnimojiDataSupplierInterface animojiDataSupplier, MutableMediaSettings mutableMediaSettings, EglBase rootEglBase) {
        Intrinsics.checkNotNullParameter(peerConnectionFactory, "peerConnectionFactory");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(mappingProcessor, "mappingProcessor");
        Intrinsics.checkNotNullParameter(animojiDataSupplier, "animojiDataSupplier");
        Intrinsics.checkNotNullParameter(rootEglBase, "rootEglBase");
        this.a = peerConnectionFactory;
        this.b = logger;
        this.c = mappingProcessor;
        this.d = animojiDataSupplier;
        this.e = mutableMediaSettings;
        this.f = rootEglBase;
    }

    public final AnimojiCore createAnimojiCore(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        return new AnimojiCore(call, this.a, this.b, this.c, this.d, this.e, this.f);
    }
}

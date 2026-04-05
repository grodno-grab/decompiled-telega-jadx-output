package ru.ok.android.webrtc.stat.codec;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.stat.codec.ActiveEncodersStats;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a extends FunctionReferenceImpl implements Function1 {
    public a(ActiveEncodersStats activeEncodersStats) {
        super(1, activeEncodersStats, ActiveEncodersStats.class, "onAudioCodec", "onAudioCodec(Lru/ok/android/webrtc/stat/codec/ActiveEncodersStats$NamedCodecInfo;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ActiveEncodersStats.NamedCodecInfo p0 = (ActiveEncodersStats.NamedCodecInfo) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ActiveEncodersStats.access$onAudioCodec((ActiveEncodersStats) this.receiver, p0);
        return Unit.INSTANCE;
    }
}

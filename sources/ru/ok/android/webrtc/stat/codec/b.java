package ru.ok.android.webrtc.stat.codec;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.stat.codec.ActiveEncodersStats;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b extends FunctionReferenceImpl implements Function2 {
    public b(ActiveEncodersStats activeEncodersStats) {
        super(2, activeEncodersStats, ActiveEncodersStats.class, "onVideoCodec", "onVideoCodec(Lru/ok/android/webrtc/stat/codec/ActiveEncodersStats$NamedCodecInfo;J)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ActiveEncodersStats.NamedCodecInfo p0 = (ActiveEncodersStats.NamedCodecInfo) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(p0, "p0");
        ActiveEncodersStats.access$onVideoCodec((ActiveEncodersStats) this.receiver, p0, jLongValue);
        return Unit.INSTANCE;
    }
}

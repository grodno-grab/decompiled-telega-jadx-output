package ru.ok.android.webrtc.stat.call.methods.call_stat;

import java.math.BigInteger;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import okcalls.s1;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.webrtc.stat.rtc.Ssrc;
import ru.ok.android.webrtc.stat.scheme.CallStatMetric;
import ru.ok.android.webrtc.stat.utils.LongDeltaStatExt;

/* JADX INFO: loaded from: classes5.dex */
public final class IncomingAudioStatistics {
    public final LongDeltaStatExt a = new LongDeltaStatExt();
    public final LongDeltaStatExt b = new LongDeltaStatExt();
    public final LongDeltaStatExt c = new LongDeltaStatExt();
    public final LongDeltaStatExt d = new LongDeltaStatExt();
    public final LongDeltaStatExt e = new LongDeltaStatExt();
    public final LongDeltaStatExt f = new LongDeltaStatExt();
    public final LongDeltaStatExt g = new LongDeltaStatExt();
    public final LongDeltaStatExt h = new LongDeltaStatExt();
    public final SsrcsReset i = new SsrcsReset();

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void addIncomingAudioStatsForCallStat(List incomingAudios, EventItemsMap map) {
        Intrinsics.checkNotNullParameter(incomingAudios, "incomingAudios");
        Intrinsics.checkNotNullParameter(map, "map");
        s1 s1Var = null;
        s1Var = null;
        s1Var = null;
        if (incomingAudios.isEmpty()) {
            reset();
        } else {
            if (this.i.shouldReset(incomingAudios)) {
                reset();
            }
            Ssrc.AudioRecv audioRecv = (Ssrc.AudioRecv) CollectionsKt.first(incomingAudios);
            Long lUpdate = this.a.update(Long.valueOf(audioRecv.totalSamplesReceived));
            if ((lUpdate == null || lUpdate.longValue() != 0) && lUpdate != null) {
                s1 s1Var2 = new s1();
                long jLongValue = lUpdate.longValue();
                if (this.b.update(Long.valueOf(audioRecv.insertedSamplesForDeceleration)) != null) {
                    s1Var2.a = Float.valueOf((r7.longValue() / jLongValue) * 1000);
                }
                long jLongValue2 = lUpdate.longValue();
                if (this.c.update(Long.valueOf(audioRecv.removedSamplesForAcceleration)) != null) {
                    s1Var2.b = Float.valueOf((r7.longValue() / jLongValue2) * 1000);
                }
                Long lUpdate2 = this.d.update(Long.valueOf(audioRecv.concealedSamples));
                long jLongValue3 = lUpdate.longValue();
                if (lUpdate2 != null) {
                    s1Var2.c = Float.valueOf((lUpdate2.longValue() / jLongValue3) * 1000);
                }
                long jLongValue4 = lUpdate.longValue();
                if (this.e.update(Long.valueOf(audioRecv.silentConcealedSamples)) != null) {
                    s1Var2.e = Float.valueOf((r0.longValue() / jLongValue4) * 1000);
                }
                Long lUpdate3 = this.f.update(Long.valueOf(audioRecv.concealmentEvents));
                if (lUpdate3 != null && lUpdate3.longValue() != 0 && lUpdate2 != null) {
                    s1Var2.f = Float.valueOf(lUpdate2.longValue() / lUpdate3.longValue());
                }
                long j = audioRecv.jitterBufferMs;
                if (j != -1) {
                    s1Var2.d = Long.valueOf(j);
                }
                double d = audioRecv.audioLevel;
                if (d != -1.0d) {
                    s1Var2.g = Long.valueOf((long) (d * ((double) 100)));
                }
                double d2 = audioRecv.totalAudioEnergy;
                if (d2 != -1.0d) {
                    s1Var2.h = Long.valueOf((long) (d2 * ((double) 1000)));
                }
                LongDeltaStatExt longDeltaStatExt = this.g;
                BigInteger bigInteger = audioRecv.packetsLost;
                Long lUpdate4 = longDeltaStatExt.update(bigInteger != null ? Long.valueOf(bigInteger.longValue()) : null);
                LongDeltaStatExt longDeltaStatExt2 = this.h;
                BigInteger bigInteger2 = audioRecv.packetsReceived;
                Long lUpdate5 = longDeltaStatExt2.update(bigInteger2 != null ? Long.valueOf(bigInteger2.longValue()) : null);
                if (lUpdate4 != null && lUpdate5 != null) {
                    if (lUpdate5.longValue() + lUpdate4.longValue() != 0) {
                        s1Var2.i = Integer.valueOf(RangesKt.coerceIn((int) ((lUpdate4.longValue() * 100) / (lUpdate5.longValue() + lUpdate4.longValue())), new IntRange(0, 100)));
                    }
                }
                s1Var = s1Var2;
            }
        }
        if (s1Var == null) {
            return;
        }
        map.set(CallStatMetric.InsertedAudioSamplesForDeceleration.getKey(), s1Var.a);
        map.set(CallStatMetric.RemovedAudioSamplesForAcceleration.getKey(), s1Var.b);
        map.set(CallStatMetric.ConcealedAudioSamples.getKey(), s1Var.c);
        map.set(CallStatMetric.JitterAudio.getKey(), s1Var.d);
        map.set(CallStatMetric.ConcealedSilentAudioSamples.getKey(), s1Var.e);
        map.set(CallStatMetric.ConcealmentAudioAverageSize.getKey(), s1Var.f);
        map.set(CallStatMetric.AudioLevel.getKey(), s1Var.g);
        map.set(CallStatMetric.TotalAudioEnergy.getKey(), s1Var.h);
        map.set(CallStatMetric.AudioLossIn.getKey(), s1Var.i);
    }

    public final void reset() {
        this.a.reset();
        this.b.reset();
        this.c.reset();
        this.d.reset();
        this.e.reset();
        this.f.reset();
        this.g.reset();
        this.h.reset();
    }
}

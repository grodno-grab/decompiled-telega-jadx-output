package ru.ok.android.externcalls.sdk.id.peer;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.random.Random;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PeerIdGenerator.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class PeerIdGenerator {
    private static final Companion Companion = new Companion(null);
    private static final LongRange PEER_ID_RANGE = new LongRange(-9007199254740991L, 9007199254740991L);

    public final long generatePeerId() {
        return RangesKt.random(PEER_ID_RANGE, Random.Default);
    }

    /* JADX INFO: compiled from: PeerIdGenerator.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

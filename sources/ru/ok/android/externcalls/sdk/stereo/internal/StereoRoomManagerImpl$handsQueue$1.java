package ru.ok.android.externcalls.sdk.stereo.internal;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StereoRoomManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
/* synthetic */ class StereoRoomManagerImpl$handsQueue$1 extends FunctionReferenceImpl implements Function2 {
    StereoRoomManagerImpl$handsQueue$1(Object obj) {
        super(2, obj, StereoRoomManagerImpl.class, "resolveIdsAndThen", "resolveIdsAndThen(Ljava/util/List;Lkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((List) obj, (Function0) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(List p0, Function0 p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((StereoRoomManagerImpl) this.receiver).resolveIdsAndThen(p0, p1);
    }
}

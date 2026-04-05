package okcalls;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.sessionroom.CallSessionRoomsManager;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c1 extends FunctionReferenceImpl implements Function1 {
    public c1(CallSessionRoomsManager callSessionRoomsManager) {
        super(1, callSessionRoomsManager, CallSessionRoomsManager.class, "onAllRoomsLoadError", "onAllRoomsLoadError(Ljava/lang/Throwable;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Throwable p0 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((CallSessionRoomsManager) this.receiver).a.logException("CallSessionRoomsManager", "All rooms load error", p0);
        return Unit.INSTANCE;
    }
}

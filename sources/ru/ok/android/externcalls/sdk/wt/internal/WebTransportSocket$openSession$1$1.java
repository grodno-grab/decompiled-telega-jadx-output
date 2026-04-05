package ru.ok.android.externcalls.sdk.wt.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.wt.internal.WebTransportSocket;
import tech.kwik.flupke.webtransport.WebTransportStream;

/* JADX INFO: compiled from: WebTransportSocket.kt */
/* JADX INFO: loaded from: classes5.dex */
/* synthetic */ class WebTransportSocket$openSession$1$1 extends FunctionReferenceImpl implements Function2 {
    WebTransportSocket$openSession$1$1(Object obj) {
        super(2, obj, WebTransportSocket.class, "sendStreamData", "sendStreamData(Ltech/kwik/flupke/webtransport/WebTransportStream;Lru/ok/android/externcalls/sdk/wt/internal/WebTransportSocket$Listener;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((WebTransportStream) obj, (WebTransportSocket.Listener) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(WebTransportStream p0, WebTransportSocket.Listener p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((WebTransportSocket) this.receiver).sendStreamData(p0, p1);
    }
}

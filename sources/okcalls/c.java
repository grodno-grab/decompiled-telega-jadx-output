package okcalls;

import android.graphics.Point;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.ok.android.webrtc.layout.CallDisplayLayoutItem;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends Lambda implements Function1 {
    public final /* synthetic */ Point a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Point point) {
        super(1);
        this.a = point;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CallDisplayLayoutItem it = (CallDisplayLayoutItem) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Point point = this.a;
        point.x = Integer.max(point.x, it.getLayout().getWidth());
        Point point2 = this.a;
        point2.y = Integer.max(point2.y, it.getLayout().getHeight());
        return it;
    }
}

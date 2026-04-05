package okcalls;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import ru.ok.android.webrtc.animoji.render.AnimojiRenderDispatch;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends Lambda implements Function1 {
    public final /* synthetic */ AnimojiRenderDispatch a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AnimojiRenderDispatch animojiRenderDispatch) {
        super(1);
        this.a = animojiRenderDispatch;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0051  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r3) {
        /*
            r2 = this;
            ru.ok.android.webrtc.layout.CallDisplayLayoutItem r3 = (ru.ok.android.webrtc.layout.CallDisplayLayoutItem) r3
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            ru.ok.android.webrtc.videotracks.CallVideoTrackParticipantKey r0 = r3.getVideoTrackParticipantKey()
            ru.ok.android.webrtc.layout.VideoDisplayLayout r3 = r3.getLayout()
            kotlin.Pair r3 = kotlin.TuplesKt.to(r0, r3)
            java.lang.Object r0 = r3.component1()
            ru.ok.android.webrtc.videotracks.CallVideoTrackParticipantKey r0 = (ru.ok.android.webrtc.videotracks.CallVideoTrackParticipantKey) r0
            java.lang.Object r3 = r3.component2()
            ru.ok.android.webrtc.layout.VideoDisplayLayout r3 = (ru.ok.android.webrtc.layout.VideoDisplayLayout) r3
            int r1 = r3.getWidth()
            if (r1 == 0) goto L51
            int r3 = r3.getHeight()
            if (r3 == 0) goto L51
            ru.ok.android.webrtc.videotracks.VideoTrackType r3 = r0.getType()
            ru.ok.android.webrtc.videotracks.VideoTrackType r1 = ru.ok.android.webrtc.videotracks.VideoTrackType.ANIMOJI
            if (r3 != r1) goto L51
            ru.ok.android.webrtc.animoji.render.AnimojiRenderDispatch r3 = r2.a
            kotlin.jvm.functions.Function1 r3 = ru.ok.android.webrtc.animoji.render.AnimojiRenderDispatch.access$getParticipantRenderFilter$p(r3)
            ru.ok.android.webrtc.participant.CallParticipant$ParticipantId r0 = r0.getParticipantId()
            java.lang.String r1 = "getParticipantId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.Object r3 = r3.invoke(r0)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L51
            r3 = 1
            goto L52
        L51:
            r3 = 0
        L52:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okcalls.b.invoke(java.lang.Object):java.lang.Object");
    }
}

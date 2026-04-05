package org.webrtc.tg;

import android.view.Choreographer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class RenderSynchronizer$$ExternalSyntheticLambda0 implements Choreographer.FrameCallback {
    public final /* synthetic */ RenderSynchronizer f$0;

    public /* synthetic */ RenderSynchronizer$$ExternalSyntheticLambda0(RenderSynchronizer renderSynchronizer) {
        this.f$0 = renderSynchronizer;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.f$0.onDisplayRefreshCycleBegin(j);
    }
}

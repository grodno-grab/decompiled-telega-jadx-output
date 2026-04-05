package okcalls;

import io.reactivex.rxjava3.functions.Consumer;
import ru.ok.android.webrtc.participant.talking.OwnTalkingReporter;

/* JADX INFO: loaded from: classes4.dex */
public final class k2 implements Consumer {
    public final /* synthetic */ OwnTalkingReporter a;

    public k2(OwnTalkingReporter ownTalkingReporter) {
        this.a = ownTalkingReporter;
    }

    @Override // io.reactivex.rxjava3.functions.Consumer
    public final void accept(Object obj) {
        OwnTalkingReporter.access$onVoiceStopped(this.a);
    }
}

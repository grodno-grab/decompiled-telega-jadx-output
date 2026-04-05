package ru.ok.android.webrtc.listeners.proxy;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.listeners.CallFeedbackListener;
import ru.ok.android.webrtc.listeners.collection.FeedbackListenersCollection;

/* JADX INFO: loaded from: classes5.dex */
public final class FeedbackListenerProxyImpl implements FeedbackListenersCollection, FeedbackListenerProxy {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // ru.ok.android.webrtc.listeners.collection.FeedbackListenersCollection
    public void addFeedbackListener(CallFeedbackListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.CallFeedbackListener
    public void onFeedback(CallFeedbackListener.Feedback feedback) {
        Intrinsics.checkNotNullParameter(feedback, "feedback");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallFeedbackListener) it.next()).onFeedback(feedback);
        }
    }
}

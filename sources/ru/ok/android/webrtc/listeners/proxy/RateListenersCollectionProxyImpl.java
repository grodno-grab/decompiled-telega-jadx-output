package ru.ok.android.webrtc.listeners.proxy;

import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ru.ok.android.webrtc.listeners.ShouldRateCallListener;
import ru.ok.android.webrtc.listeners.collection.CallShouldRateListenerCollection;

/* JADX INFO: loaded from: classes5.dex */
public final class RateListenersCollectionProxyImpl implements CallShouldRateListenerCollection, RateCallListenerProxy {
    public final HashSet a = new HashSet();

    @Override // ru.ok.android.webrtc.listeners.collection.CallShouldRateListenerCollection
    public void addCallShouldRateListener(ShouldRateCallListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.ShouldRateCallListener
    public void onRateCall(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((ShouldRateCallListener) it.next()).onRateCall(notification);
        }
    }
}

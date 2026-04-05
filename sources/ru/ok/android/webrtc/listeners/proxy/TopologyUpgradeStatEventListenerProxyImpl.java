package ru.ok.android.webrtc.listeners.proxy;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.listeners.TopologyUpgradeStatEventListener;
import ru.ok.android.webrtc.listeners.collection.TopologyUpgradeListenerCollection;
import ru.ok.android.webrtc.topology.TopologyChangedEvent;

/* JADX INFO: loaded from: classes5.dex */
public final class TopologyUpgradeStatEventListenerProxyImpl implements TopologyUpgradeStatEventListenerProxy, TopologyUpgradeListenerCollection {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // ru.ok.android.webrtc.listeners.collection.TopologyUpgradeListenerCollection
    public void addTopologyUpgradeStatEventListener(TopologyUpgradeStatEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.TopologyUpgradeStatEventListener
    public void onTopologyUpgradeEvent(TopologyChangedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((TopologyUpgradeStatEventListener) it.next()).onTopologyUpgradeEvent(event);
        }
    }
}

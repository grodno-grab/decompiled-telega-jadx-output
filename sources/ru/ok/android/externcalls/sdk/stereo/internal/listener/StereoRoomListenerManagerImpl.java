package ru.ok.android.externcalls.sdk.stereo.internal.listener;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.stereo.listener.StereoRoomManagerListener;

/* JADX INFO: compiled from: StereoRoomListenerManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class StereoRoomListenerManagerImpl implements StereoRoomManagerListener {
    private final CopyOnWriteArrayList listeners = new CopyOnWriteArrayList();

    @Override // ru.ok.android.externcalls.sdk.stereo.listener.StereoRoomManagerListener
    public void onListenersChanged(StereoRoomManagerListener.ListenersUpdated event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator it = this.listeners.iterator();
        while (it.hasNext()) {
            ((StereoRoomManagerListener) it.next()).onListenersChanged(event);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.stereo.listener.StereoRoomManagerListener
    public void onHandStatusChange(StereoRoomManagerListener.HandStatusUpdated event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator it = this.listeners.iterator();
        while (it.hasNext()) {
            ((StereoRoomManagerListener) it.next()).onHandStatusChange(event);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.stereo.listener.StereoRoomManagerListener
    public void onPromotionRequestUpdated(StereoRoomManagerListener.PromotionRequestUpdated event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator it = this.listeners.iterator();
        while (it.hasNext()) {
            ((StereoRoomManagerListener) it.next()).onPromotionRequestUpdated(event);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.stereo.listener.StereoRoomManagerListener
    public void onOwnPromotionChanged(boolean z) {
        Iterator it = this.listeners.iterator();
        while (it.hasNext()) {
            ((StereoRoomManagerListener) it.next()).onOwnPromotionChanged(z);
        }
    }
}

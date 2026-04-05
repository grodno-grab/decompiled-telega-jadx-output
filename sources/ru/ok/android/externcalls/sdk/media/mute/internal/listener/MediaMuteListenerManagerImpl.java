package ru.ok.android.externcalls.sdk.media.mute.internal.listener;

import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.listeners.CallMediaMuteListener;
import ru.ok.android.webrtc.participant.media.MuteEvent;

/* JADX INFO: compiled from: MediaMuteListenerManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MediaMuteListenerManagerImpl implements MediaMuteListenerManager, CallMediaMuteListener {
    private final CopyOnWriteArraySet listeners = new CopyOnWriteArraySet();

    public void onMuteStateInitialized(MuteEvent muteEvent) {
        Intrinsics.checkNotNullParameter(muteEvent, "muteEvent");
        Iterator it = this.listeners.iterator();
        if (it.hasNext()) {
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            throw null;
        }
    }

    public void onMuteChanged(MuteEvent muteEvent) {
        Intrinsics.checkNotNullParameter(muteEvent, "muteEvent");
        Iterator it = this.listeners.iterator();
        if (it.hasNext()) {
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            throw null;
        }
    }
}

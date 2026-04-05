package ru.ok.android.externcalls.sdk.asr_online.internal.listeners;

import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.asr_online.AsrOnlineChunk;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.webrtc.asr_online.data_channels.AsrRecvDataPackage;
import ru.ok.android.webrtc.listeners.CallAsrOnlineListener;

/* JADX INFO: compiled from: AsrOnlineListenerManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AsrOnlineListenerManagerImpl implements CallAsrOnlineListener {
    private volatile boolean lastIsAvailable;
    private final CopyOnWriteArraySet listeners;
    private final ParticipantStore store;

    public AsrOnlineListenerManagerImpl(ParticipantStore store) {
        Intrinsics.checkNotNullParameter(store, "store");
        this.store = store;
        this.listeners = new CopyOnWriteArraySet();
    }

    public void onAsrAvailableChanged(boolean z) {
        this.lastIsAvailable = z;
        Iterator it = this.listeners.iterator();
        if (it.hasNext()) {
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            throw null;
        }
    }

    @Override // ru.ok.android.webrtc.listeners.CallAsrOnlineListener
    public void onAsrDataPackage(AsrRecvDataPackage asrRecvDataPackage) {
        Intrinsics.checkNotNullParameter(asrRecvDataPackage, "asrRecvDataPackage");
        Iterator it = this.listeners.iterator();
        if (it.hasNext()) {
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            AsrOnlineChunk.Companion.chunkFromPackage$calls_sdk_release(this.store, asrRecvDataPackage);
            throw null;
        }
    }
}

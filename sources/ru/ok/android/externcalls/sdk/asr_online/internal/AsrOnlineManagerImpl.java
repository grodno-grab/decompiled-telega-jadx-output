package ru.ok.android.externcalls.sdk.asr_online.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.asr_online.internal.commands.AsrOnlineCommandsExecutor;
import ru.ok.android.externcalls.sdk.asr_online.internal.listeners.AsrOnlineListenerManagerImpl;
import ru.ok.android.webrtc.asr_online.data_channels.AsrRecvDataPackage;
import ru.ok.android.webrtc.listeners.CallAsrOnlineListener;

/* JADX INFO: compiled from: AsrOnlineManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AsrOnlineManagerImpl implements CallAsrOnlineListener, AsrOnlineCommandsExecutor {
    private final AsrOnlineCommandsExecutor commandExecutor;
    private final Function0 getCall;
    private final AsrOnlineListenerManagerImpl listenerManager;

    public void onAsrAvailableChanged(boolean z) {
        this.listenerManager.onAsrAvailableChanged(z);
    }

    @Override // ru.ok.android.webrtc.listeners.CallAsrOnlineListener
    public void onAsrDataPackage(AsrRecvDataPackage asrRecvDataPackage) {
        Intrinsics.checkNotNullParameter(asrRecvDataPackage, "asrRecvDataPackage");
        this.listenerManager.onAsrDataPackage(asrRecvDataPackage);
    }

    @Override // ru.ok.android.externcalls.sdk.asr_online.internal.commands.AsrOnlineCommandsExecutor
    public void onMigratedToServerCallTopology() {
        this.commandExecutor.onMigratedToServerCallTopology();
    }

    public AsrOnlineManagerImpl(AsrOnlineCommandsExecutor commandExecutor, AsrOnlineListenerManagerImpl listenerManager, Function0 getCall) {
        Intrinsics.checkNotNullParameter(commandExecutor, "commandExecutor");
        Intrinsics.checkNotNullParameter(listenerManager, "listenerManager");
        Intrinsics.checkNotNullParameter(getCall, "getCall");
        this.commandExecutor = commandExecutor;
        this.listenerManager = listenerManager;
        this.getCall = getCall;
    }
}

package ru.ok.android.webrtc.protocol;

import ru.ok.android.webrtc.protocol.RtcCommandConfig;

/* JADX INFO: loaded from: classes5.dex */
public interface RtcCommandExecutor {

    public interface Listener {
        void onRtcCommandError(Throwable th);

        void onRtcCommandError(RtcCommand rtcCommand, Throwable th);

        void onRtcCommandRemoved(RtcCommand rtcCommand);

        void onRtcCommandSent(RtcCommand rtcCommand);

        void onRtcCommandSubmit(RtcCommand rtcCommand);

        void onRtcCommandSuccess(RtcCommand rtcCommand, RtcResponse rtcResponse);

        void onRtcDataReceived(byte[] bArr, RtcFormat rtcFormat);

        void onRtcDataSent(byte[] bArr, RtcFormat rtcFormat);
    }

    void addListener(Listener listener);

    default void execute(RtcCommand rtcCommand) {
        execute(new RtcCommandConfig.Builder(rtcCommand).build());
    }

    void execute(RtcCommandConfig rtcCommandConfig);

    void removeListener(Listener listener);

    default void execute(RtcCommand rtcCommand, RtcCommandOnSuccessListener rtcCommandOnSuccessListener) {
        execute(new RtcCommandConfig.Builder(rtcCommand).setSuccessListener(rtcCommandOnSuccessListener).build());
    }

    default void execute(RtcCommand rtcCommand, RtcCommandOnSuccessListener rtcCommandOnSuccessListener, RtcCommandOnErrorListener rtcCommandOnErrorListener) {
        execute(new RtcCommandConfig.Builder(rtcCommand).setSuccessListener(rtcCommandOnSuccessListener).setErrorListener(rtcCommandOnErrorListener).build());
    }
}

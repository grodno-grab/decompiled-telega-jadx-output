package ru.ok.android.webrtc.protocol;

/* JADX INFO: loaded from: classes5.dex */
public interface RtcNotificationReceiver {

    public interface Listener {
        default void onNotificationError(Throwable th) {
        }

        void onNotificationReceived(RtcNotification rtcNotification);

        default void onRtcDataReceived(byte[] bArr, RtcFormat rtcFormat) {
        }
    }

    void addListener(Listener listener);

    void removeListener(Listener listener);
}

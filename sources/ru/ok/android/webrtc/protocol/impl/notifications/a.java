package ru.ok.android.webrtc.protocol.impl.notifications;

import ru.ok.android.webrtc.protocol.RtcFormat;
import ru.ok.android.webrtc.protocol.RtcNotification;
import ru.ok.android.webrtc.protocol.RtcTransport;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements RtcTransport.DataListener {
    public final /* synthetic */ RtcNotificationReceiverImpl a;

    public a(RtcNotificationReceiverImpl rtcNotificationReceiverImpl) {
        this.a = rtcNotificationReceiverImpl;
    }

    public final void a(RtcTransport rtcTransport, byte[] bArr, RtcFormat rtcFormat) {
        RtcNotificationReceiverImpl rtcNotificationReceiverImpl = this.a;
        RtcTransport rtcTransport2 = (RtcTransport) rtcNotificationReceiverImpl.h.get();
        if (rtcNotificationReceiverImpl.g.get() || rtcTransport2 != rtcTransport) {
            return;
        }
        rtcNotificationReceiverImpl.a(bArr, rtcFormat);
        try {
            RtcNotification rtcNotificationDeserialize = rtcNotificationReceiverImpl.a.deserialize(bArr, rtcFormat);
            if (rtcNotificationDeserialize != null) {
                rtcNotificationReceiverImpl.a(rtcNotificationDeserialize);
            }
        } catch (Throwable th) {
            rtcNotificationReceiverImpl.a(th);
        }
    }

    @Override // ru.ok.android.webrtc.protocol.RtcTransport.DataListener
    public final void onReceive(final RtcTransport rtcTransport, final byte[] bArr, final RtcFormat rtcFormat) {
        RtcNotificationReceiverImpl rtcNotificationReceiverImpl = this.a;
        rtcNotificationReceiverImpl.e.post(new Runnable() { // from class: ru.ok.android.webrtc.protocol.impl.notifications.a$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(rtcTransport, bArr, rtcFormat);
            }
        });
    }
}

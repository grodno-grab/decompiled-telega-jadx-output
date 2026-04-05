package tech.kwik.agent15.engine;

import tech.kwik.agent15.handshake.CertificateMessage;
import tech.kwik.agent15.handshake.CertificateVerifyMessage;
import tech.kwik.agent15.handshake.ClientHello;
import tech.kwik.agent15.handshake.FinishedMessage;

/* JADX INFO: loaded from: classes5.dex */
public interface ClientMessageSender {
    void send(CertificateMessage certificateMessage);

    void send(CertificateVerifyMessage certificateVerifyMessage);

    void send(ClientHello clientHello);

    void send(FinishedMessage finishedMessage);
}

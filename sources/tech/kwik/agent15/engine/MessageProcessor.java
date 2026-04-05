package tech.kwik.agent15.engine;

import tech.kwik.agent15.ProtectionKeysType;
import tech.kwik.agent15.handshake.CertificateMessage;
import tech.kwik.agent15.handshake.CertificateRequestMessage;
import tech.kwik.agent15.handshake.CertificateVerifyMessage;
import tech.kwik.agent15.handshake.ClientHello;
import tech.kwik.agent15.handshake.EncryptedExtensions;
import tech.kwik.agent15.handshake.FinishedMessage;
import tech.kwik.agent15.handshake.NewSessionTicketMessage;
import tech.kwik.agent15.handshake.ServerHello;

/* JADX INFO: loaded from: classes5.dex */
public interface MessageProcessor {
    void received(CertificateMessage certificateMessage, ProtectionKeysType protectionKeysType);

    void received(CertificateRequestMessage certificateRequestMessage, ProtectionKeysType protectionKeysType);

    void received(CertificateVerifyMessage certificateVerifyMessage, ProtectionKeysType protectionKeysType);

    void received(ClientHello clientHello, ProtectionKeysType protectionKeysType);

    void received(EncryptedExtensions encryptedExtensions, ProtectionKeysType protectionKeysType);

    void received(FinishedMessage finishedMessage, ProtectionKeysType protectionKeysType);

    void received(NewSessionTicketMessage newSessionTicketMessage, ProtectionKeysType protectionKeysType);

    void received(ServerHello serverHello, ProtectionKeysType protectionKeysType);
}

package tech.kwik.agent15.engine;

import java.nio.ByteBuffer;
import tech.kwik.agent15.ProtectionKeysType;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.TlsProtocolException;
import tech.kwik.agent15.extension.ExtensionParser;
import tech.kwik.agent15.handshake.CertificateMessage;
import tech.kwik.agent15.handshake.CertificateRequestMessage;
import tech.kwik.agent15.handshake.CertificateVerifyMessage;
import tech.kwik.agent15.handshake.ClientHello;
import tech.kwik.agent15.handshake.EncryptedExtensions;
import tech.kwik.agent15.handshake.FinishedMessage;
import tech.kwik.agent15.handshake.HandshakeMessage;
import tech.kwik.agent15.handshake.NewSessionTicketMessage;
import tech.kwik.agent15.handshake.ServerHello;

/* JADX INFO: loaded from: classes5.dex */
public class TlsMessageParser {
    private final ExtensionParser customExtensionParser;

    public TlsMessageParser(ExtensionParser extensionParser) {
        this.customExtensionParser = extensionParser;
    }

    public HandshakeMessage parseAndProcessHandshakeMessage(ByteBuffer byteBuffer, MessageProcessor messageProcessor, ProtectionKeysType protectionKeysType) {
        ClientHello clientHello;
        byte b = byteBuffer.get();
        int i = ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 8) | (byteBuffer.get() & 255);
        if (b == TlsConstants.HandshakeType.client_hello.value) {
            ClientHello clientHello2 = new ClientHello(byteBuffer, this.customExtensionParser);
            clientHello = clientHello2;
            if (messageProcessor != null) {
                messageProcessor.received(clientHello2, protectionKeysType);
                clientHello = clientHello2;
            }
        } else if (b == TlsConstants.HandshakeType.server_hello.value) {
            ServerHello serverHello = new ServerHello().parse(byteBuffer, i + 4);
            clientHello = serverHello;
            if (messageProcessor != null) {
                messageProcessor.received(serverHello, protectionKeysType);
                clientHello = serverHello;
            }
        } else if (b == TlsConstants.HandshakeType.encrypted_extensions.value) {
            EncryptedExtensions encryptedExtensions = new EncryptedExtensions().parse(byteBuffer, i + 4, this.customExtensionParser);
            clientHello = encryptedExtensions;
            if (messageProcessor != null) {
                messageProcessor.received(encryptedExtensions, protectionKeysType);
                clientHello = encryptedExtensions;
            }
        } else if (b == TlsConstants.HandshakeType.certificate.value) {
            CertificateMessage certificateMessage = new CertificateMessage().parse(byteBuffer);
            clientHello = certificateMessage;
            if (messageProcessor != null) {
                messageProcessor.received(certificateMessage, protectionKeysType);
                clientHello = certificateMessage;
            }
        } else if (b == TlsConstants.HandshakeType.certificate_request.value) {
            CertificateRequestMessage certificateRequestMessage = new CertificateRequestMessage().parse(byteBuffer);
            clientHello = certificateRequestMessage;
            if (messageProcessor != null) {
                messageProcessor.received(certificateRequestMessage, protectionKeysType);
                clientHello = certificateRequestMessage;
            }
        } else if (b == TlsConstants.HandshakeType.certificate_verify.value) {
            CertificateVerifyMessage certificateVerifyMessage = new CertificateVerifyMessage().parse(byteBuffer, i + 4);
            clientHello = certificateVerifyMessage;
            if (messageProcessor != null) {
                messageProcessor.received(certificateVerifyMessage, protectionKeysType);
                clientHello = certificateVerifyMessage;
            }
        } else if (b == TlsConstants.HandshakeType.finished.value) {
            FinishedMessage finishedMessage = new FinishedMessage().parse(byteBuffer, i + 4);
            clientHello = finishedMessage;
            if (messageProcessor != null) {
                messageProcessor.received(finishedMessage, protectionKeysType);
                clientHello = finishedMessage;
            }
        } else if (b == TlsConstants.HandshakeType.new_session_ticket.value) {
            NewSessionTicketMessage newSessionTicketMessage = new NewSessionTicketMessage().parse(byteBuffer);
            clientHello = newSessionTicketMessage;
            if (messageProcessor != null) {
                messageProcessor.received(newSessionTicketMessage, protectionKeysType);
                clientHello = newSessionTicketMessage;
            }
        } else {
            throw new TlsProtocolException("Invalid/unsupported message type (" + ((int) b) + ")");
        }
        return clientHello;
    }
}

package tech.kwik.agent15.engine;

import tech.kwik.agent15.ProtectionKeysType;
import tech.kwik.agent15.alert.UnexpectedMessageAlert;
import tech.kwik.agent15.handshake.ClientHello;

/* JADX INFO: loaded from: classes5.dex */
public interface ClientMessageProcessor extends MessageProcessor {
    @Override // tech.kwik.agent15.engine.MessageProcessor
    default void received(ClientHello clientHello, ProtectionKeysType protectionKeysType) throws UnexpectedMessageAlert {
        throw new UnexpectedMessageAlert("no client hello expected");
    }
}

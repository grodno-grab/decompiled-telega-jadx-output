package tech.kwik.agent15.engine;

import java.util.List;
import tech.kwik.agent15.NewSessionTicket;

/* JADX INFO: loaded from: classes5.dex */
public interface TlsStatusEventHandler {
    void earlySecretsKnown();

    void extensionsReceived(List list);

    void handshakeFinished();

    void handshakeSecretsKnown();

    void newSessionTicketReceived(NewSessionTicket newSessionTicket);
}

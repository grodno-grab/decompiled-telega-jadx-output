package tech.kwik.agent15.engine;

import tech.kwik.agent15.engine.impl.TlsClientEngineImpl;

/* JADX INFO: loaded from: classes5.dex */
public abstract class TlsClientEngineFactory {
    public static TlsClientEngine createClientEngine(ClientMessageSender clientMessageSender, TlsStatusEventHandler tlsStatusEventHandler) {
        return new TlsClientEngineImpl(clientMessageSender, tlsStatusEventHandler);
    }
}

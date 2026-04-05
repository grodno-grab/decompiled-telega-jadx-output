package tech.kwik.core;

import tech.kwik.agent15.NewSessionTicket;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.core.impl.TransportParameters;

/* JADX INFO: loaded from: classes5.dex */
public interface QuicSessionTicket {
    void copyTo(TransportParameters transportParameters);

    TlsConstants.CipherSuite getCipher();

    long getInitialMaxData();

    NewSessionTicket getTlsSessionTicket();
}

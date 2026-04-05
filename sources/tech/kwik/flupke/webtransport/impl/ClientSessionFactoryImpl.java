package tech.kwik.flupke.webtransport.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import j$.time.Duration;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.function.Consumer;
import tech.kwik.flupke.Http3Client;
import tech.kwik.flupke.core.Http3ClientConnection;
import tech.kwik.flupke.core.HttpError;
import tech.kwik.flupke.core.HttpStream;
import tech.kwik.flupke.httpclient.HttpRequest;
import tech.kwik.flupke.impl.CapsuleProtocolStreamImpl;
import tech.kwik.flupke.webtransport.Session;
import tech.kwik.flupke.webtransport.WebTransportStream;

/* JADX INFO: loaded from: classes5.dex */
public class ClientSessionFactoryImpl extends AbstractSessionFactoryImpl {
    private final Http3ClientConnection httpClientConnection;
    private final long maxSessions;
    private final String server;
    private final int serverPort;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createSession$0(WebTransportStream webTransportStream) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createSession$1(WebTransportStream webTransportStream) {
    }

    public ClientSessionFactoryImpl(URI uri, Http3Client http3Client) throws IOException {
        String host = uri.getHost();
        this.server = host;
        int port = uri.getPort();
        this.serverPort = port;
        try {
            Http3ClientConnection http3ClientConnectionCreateConnection = http3Client.createConnection(HttpRequest.newBuilder(new URI("https://" + host + StringUtils.PROCESS_POSTFIX_DELIMITER + port)).build());
            this.httpClientConnection = http3ClientConnectionCreateConnection;
            http3ClientConnectionCreateConnection.addSettingsParameter(350866729L, 1L);
            http3ClientConnectionCreateConnection.connect();
            this.maxSessions = ((Long) http3ClientConnectionCreateConnection.getPeerSettingsParameter(350866729L).orElse(1L)).longValue();
            http3ClientConnectionCreateConnection.registerUnidirectionalStreamType(84L, new Consumer() { // from class: tech.kwik.flupke.webtransport.impl.ClientSessionFactoryImpl$$ExternalSyntheticLambda0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f$0.handleUnidirectionalStream((HttpStream) obj);
                }
            });
            http3ClientConnectionCreateConnection.registerBidirectionalStreamHandler(new Consumer() { // from class: tech.kwik.flupke.webtransport.impl.ClientSessionFactoryImpl$$ExternalSyntheticLambda1
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f$0.handleBidirectionalStream((HttpStream) obj);
                }
            });
        } catch (URISyntaxException unused) {
            throw new IOException("Invalid server URI: " + this.server);
        }
    }

    public Session createSession(URI uri) {
        return createSession(uri, new Consumer() { // from class: tech.kwik.flupke.webtransport.impl.ClientSessionFactoryImpl$$ExternalSyntheticLambda2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ClientSessionFactoryImpl.lambda$createSession$0((WebTransportStream) obj);
            }
        }, new Consumer() { // from class: tech.kwik.flupke.webtransport.impl.ClientSessionFactoryImpl$$ExternalSyntheticLambda3
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ClientSessionFactoryImpl.lambda$createSession$1((WebTransportStream) obj);
            }
        });
    }

    public Session createSession(URI uri, Consumer consumer, Consumer consumer2) throws HttpError {
        if (!this.server.equals(uri.getHost()) || this.serverPort != uri.getPort()) {
            throw new IllegalArgumentException("WebTransport URI must have the same host and port as the server URI used with the constructor");
        }
        if (this.sessionRegistry.size() >= this.maxSessions) {
            throw new IllegalStateException("Maximum number of sessions (" + this.maxSessions + ") reached");
        }
        try {
            SessionImpl sessionImpl = new SessionImpl(this.httpClientConnection, new WebTransportContext(uri), new CapsuleProtocolStreamImpl(this.httpClientConnection.sendExtendedConnect(HttpRequest.newBuilder(uri).build(), "webtransport", "https", Duration.ofSeconds(5L))), consumer, consumer2, this);
            registerSession(sessionImpl);
            return sessionImpl;
        } catch (InterruptedException unused) {
            throw new HttpError("HTTP CONNECT request was interrupted");
        }
    }
}

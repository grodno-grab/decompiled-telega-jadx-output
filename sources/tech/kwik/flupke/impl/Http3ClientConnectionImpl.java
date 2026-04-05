package tech.kwik.flupke.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import j$.time.Duration;
import java.io.IOException;
import java.io.InputStream;
import java.net.ProtocolException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.AbstractMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticBackport0;
import tech.kwik.agent15.extension.KeyShareExtension$$ExternalSyntheticBackport6;
import tech.kwik.core.DatagramSocketFactory;
import tech.kwik.core.QuicClientConnection;
import tech.kwik.core.QuicConnection;
import tech.kwik.core.QuicStream;
import tech.kwik.core.log.Logger;
import tech.kwik.core.log.NullLogger;
import tech.kwik.flupke.Http3ConnectionSettings;
import tech.kwik.flupke.core.Http3ClientConnection;
import tech.kwik.flupke.core.HttpError;
import tech.kwik.flupke.core.HttpStream;
import tech.kwik.flupke.httpclient.HttpHeaders;
import tech.kwik.flupke.httpclient.HttpRequest;
import tech.kwik.flupke.impl.Http3ConnectionImpl;

/* JADX INFO: loaded from: classes5.dex */
public class Http3ClientConnectionImpl extends Http3ConnectionImpl implements Http3ClientConnection {
    private Consumer bidirectionalStreamHandler;
    private boolean initialized;
    private InputStream serverPushStream;

    public Http3ClientConnectionImpl(String str, int i, Duration duration, Http3ConnectionSettings http3ConnectionSettings, DatagramSocketFactory datagramSocketFactory, Logger logger) {
        this(createQuicConnection(str, i, duration, http3ConnectionSettings, datagramSocketFactory, logger));
    }

    public Http3ClientConnectionImpl(QuicConnection quicConnection) {
        super(quicConnection);
        quicConnection.setPeerInitiatedStreamCallback(new Consumer() { // from class: tech.kwik.flupke.impl.Http3ClientConnectionImpl$$ExternalSyntheticLambda2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$new$1((QuicStream) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(QuicStream quicStream) {
        handleIncomingStream(quicStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(final QuicStream quicStream) {
        doAsync(new Runnable() { // from class: tech.kwik.flupke.impl.Http3ClientConnectionImpl$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$new$0(quicStream);
            }
        });
    }

    @Override // tech.kwik.flupke.core.Http3ClientConnection
    public void connect() {
        synchronized (this) {
            try {
                if (!((QuicClientConnection) this.quicConnection).isConnected()) {
                    ((QuicClientConnection) this.quicConnection).connect();
                }
                if (!this.initialized) {
                    startControlStream();
                    this.initialized = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static QuicConnection createQuicConnection(String str, int i, Duration duration, Http3ConnectionSettings http3ConnectionSettings, DatagramSocketFactory datagramSocketFactory, Logger logger) {
        QuicClientConnection.Builder builderNewBuilder = QuicClientConnection.newBuilder();
        try {
            builderNewBuilder.uri(new URI("//" + str + StringUtils.PROCESS_POSTFIX_DELIMITER + i));
            builderNewBuilder.version(determinePreferredQuicVersion());
            builderNewBuilder.connectTimeout(duration);
            builderNewBuilder.applicationProtocol("h3");
            builderNewBuilder.maxOpenPeerInitiatedUnidirectionalStreams(http3ConnectionSettings.maxAdditionalPeerInitiatedUnidirectionalStreams() + 3);
            builderNewBuilder.maxOpenPeerInitiatedBidirectionalStreams(http3ConnectionSettings.maxAdditionalPeerInitiatedBidirectionalStreams());
            if (http3ConnectionSettings.disableCertificateCheck()) {
                builderNewBuilder.noServerCertificateCheck();
            }
            if (http3ConnectionSettings.trustManager() != null) {
                builderNewBuilder.customTrustManager(http3ConnectionSettings.trustManager());
            }
            if (http3ConnectionSettings.keyManager() != null) {
                builderNewBuilder.clientKeyManager(http3ConnectionSettings.keyManager());
            }
            builderNewBuilder.socketFactory(datagramSocketFactory);
            if (logger == null) {
                logger = new NullLogger();
            }
            builderNewBuilder.logger(logger);
            return builderNewBuilder.build();
        } catch (URISyntaxException unused) {
            throw new RuntimeException();
        }
    }

    @Override // tech.kwik.flupke.core.Http3ClientConnection
    public void registerBidirectionalStreamHandler(Consumer consumer) {
        this.bidirectionalStreamHandler = consumer;
    }

    @Override // tech.kwik.flupke.impl.Http3ConnectionImpl
    protected void registerStandardStreamHandlers() {
        super.registerStandardStreamHandlers();
        this.unidirectionalStreamHandler.put(1L, new Consumer() { // from class: tech.kwik.flupke.impl.Http3ClientConnectionImpl$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$registerStandardStreamHandlers$2((HttpStream) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerStandardStreamHandlers$2(HttpStream httpStream) {
        setServerPushStream(httpStream.getInputStream());
    }

    private void setServerPushStream(InputStream inputStream) {
        this.serverPushStream = inputStream;
    }

    private void doAsync(Runnable runnable) {
        new Thread(runnable).start();
    }

    private static QuicConnection.QuicVersion determinePreferredQuicVersion() {
        String str = System.getenv("QUIC_VERSION");
        if (str != null) {
            String lowerCase = str.trim().toLowerCase();
            if (lowerCase.equals("1")) {
                return QuicConnection.QuicVersion.V1;
            }
            if (lowerCase.equals("2")) {
                return QuicConnection.QuicVersion.V2;
            }
            System.err.println("Unsupported QUIC version '" + lowerCase + "'; should be one of: 1, 2");
        }
        return QuicConnection.QuicVersion.V1;
    }

    @Override // tech.kwik.flupke.core.Http3ClientConnection
    public void setReceiveBufferSize(long j) {
        this.quicConnection.setDefaultBidirectionalStreamReceiveBufferSize(j);
    }

    @Override // tech.kwik.flupke.core.Http3ClientConnection
    public HttpStream sendExtendedConnect(HttpRequest httpRequest, String str, String str2, Duration duration) throws HttpError {
        if (!this.settingsFrameReceived.await(duration.toMillis(), TimeUnit.MILLISECONDS)) {
            throw new HttpError("No SETTINGS frame received in time.");
        }
        if (!isEnableConnectProtocol()) {
            throw new HttpError("Server does not support Extended Connect (RFC 9220).");
        }
        return new Http3ConnectionImpl.HttpStreamImpl(createHttpStream(new HeadersFrame(httpRequest.headers(), KeyShareExtension$$ExternalSyntheticBackport6.m(new Map.Entry[]{new AbstractMap.SimpleEntry(":authority", extractAuthority(httpRequest.uri())), new AbstractMap.SimpleEntry(":method", "CONNECT"), new AbstractMap.SimpleEntry(":protocol", str), new AbstractMap.SimpleEntry(":scheme", str2), new AbstractMap.SimpleEntry(":path", extractPath(httpRequest.uri()))}))));
    }

    private boolean isEnableConnectProtocol() {
        return ((Long) getPeerSettingsParameter(8L).orElse(0L)).longValue() == 1;
    }

    @Override // tech.kwik.flupke.impl.Http3ConnectionImpl
    protected void handleBidirectionalStream(QuicStream quicStream) {
        Consumer consumer = this.bidirectionalStreamHandler;
        if (consumer != null) {
            consumer.accept(wrap(quicStream));
        } else {
            connectionError(259L);
        }
    }

    private QuicStream createHttpStream(HeadersFrame headersFrame) throws IOException, HttpError {
        QuicStream quicStreamCreateStream = this.quicConnection.createStream(true);
        quicStreamCreateStream.getOutputStream().write(headersFrame.toBytes(this.qpackEncoder));
        Http3Frame frame = readFrame(quicStreamCreateStream.getInputStream());
        if (frame instanceof HeadersFrame) {
            try {
                int iStatusCode = new HttpResponseInfo((HeadersFrame) frame).statusCode();
                if (iStatusCode < 200 || iStatusCode >= 300) {
                    throw new HttpError("CONNECT request failed", iStatusCode);
                }
                return quicStreamCreateStream;
            } catch (MalformedResponseException unused) {
                throw new ProtocolException("Malformed response from server: missing status code");
            }
        }
        if (frame != null) {
            throw new ProtocolException("Expected headers frame, got " + frame.getClass().getSimpleName());
        }
        throw new ProtocolException("Got empty response from server");
    }

    static String extractPath(URI uri) {
        String path = uri.getPath();
        if (PeerConnectionClient$$ExternalSyntheticBackport0.m(path)) {
            path = "/";
        }
        if (uri.getQuery() == null || uri.getQuery().isEmpty()) {
            return path;
        }
        return path + "?" + uri.getQuery();
    }

    static String extractAuthority(URI uri) {
        int port = uri.getPort();
        if (port <= 0) {
            port = 443;
        }
        return uri.getHost() + StringUtils.PROCESS_POSTFIX_DELIMITER + port;
    }

    private static class HttpResponseInfo {
        private HttpHeaders headers;
        private final int statusCode;

        public HttpResponseInfo(HeadersFrame headersFrame) throws MalformedResponseException {
            this.headers = headersFrame.headers();
            String pseudoHeader = headersFrame.getPseudoHeader(":status");
            if (pseudoHeader != null && isNumeric(pseudoHeader)) {
                this.statusCode = Integer.parseInt(pseudoHeader);
                return;
            }
            throw new MalformedResponseException("missing or invalid status code");
        }

        public int statusCode() {
            return this.statusCode;
        }

        private boolean isNumeric(String str) {
            try {
                Integer.parseInt(str);
                return true;
            } catch (NumberFormatException unused) {
                return false;
            }
        }
    }
}

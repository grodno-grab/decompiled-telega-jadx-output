package ru.ok.android.externcalls.sdk.wt.internal;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import ru.dahl.messenger.utils.Tracker;
import ru.ok.android.webrtc.RTCLog;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.flupke.Http3Client;
import tech.kwik.flupke.webtransport.Session;
import tech.kwik.flupke.webtransport.WebTransportStream;
import tech.kwik.flupke.webtransport.impl.ClientSessionFactoryImpl;

/* JADX INFO: compiled from: WebTransportSocket.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class WebTransportSocket {
    private static final Companion Companion = new Companion(null);
    private static final AtomicInteger identityProvider = new AtomicInteger(0);
    private final Http3Client client;
    private final CompressorDecompressor compressorDecompressor;
    private final String endpoint;
    private final RTCLog log;
    private final LinkedList messageQueue;
    private final Condition messageQueueCondition;
    private final ReentrantLock messageQueueLock;
    private volatile boolean released;
    private Session session;

    /* JADX INFO: compiled from: WebTransportSocket.kt */
    public interface CompressorDecompressor {
        byte[] compress(byte[] bArr, int i, int i2);

        byte[] decompress(byte[] bArr, int i, int i2);

        void release();
    }

    /* JADX INFO: compiled from: WebTransportSocket.kt */
    public interface Listener {
        void onClosed(int i, String str);

        void onFailure(Throwable th);

        void onMessage(String str);

        void onOpen();
    }

    public WebTransportSocket(String endpoint, RTCLog log, Http3Client client, CompressorDecompressor compressorDecompressor, Listener listener) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(compressorDecompressor, "compressorDecompressor");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.endpoint = endpoint;
        this.log = log;
        this.client = client;
        this.compressorDecompressor = compressorDecompressor;
        this.messageQueue = new LinkedList();
        ReentrantLock reentrantLock = new ReentrantLock();
        this.messageQueueLock = reentrantLock;
        this.messageQueueCondition = reentrantLock.newCondition();
        handleAsync("connect-and-read", Unit.INSTANCE, listener, new Function2() { // from class: ru.ok.android.externcalls.sdk.wt.internal.WebTransportSocket.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Unit) obj, (Listener) obj2);
                return Unit.INSTANCE;
            }

            public final void invoke(Unit unit, Listener listener2) {
                Intrinsics.checkNotNullParameter(unit, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(listener2, "listener");
                WebTransportSocket.this.connect(listener2);
            }
        });
    }

    public final String getEndpoint$wtsignaling_release() {
        return this.endpoint;
    }

    public final void send(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ReentrantLock reentrantLock = this.messageQueueLock;
        reentrantLock.lock();
        try {
            this.messageQueue.add(message);
            this.messageQueueCondition.signalAll();
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void close(int i, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        try {
            if (this.released) {
                return;
            }
            this.released = true;
            ReentrantLock reentrantLock = this.messageQueueLock;
            reentrantLock.lock();
            try {
                this.messageQueueCondition.signalAll();
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
                Session session = this.session;
                if (session != null) {
                    session.close(i, reason);
                }
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void connect(Listener listener) {
        try {
            URI uriCreate = URI.create(this.endpoint);
            Session sessionCreateSession = new ClientSessionFactoryImpl(uriCreate, this.client).createSession(uriCreate);
            this.session = sessionCreateSession;
            Intrinsics.checkNotNull(sessionCreateSession);
            configureSession(sessionCreateSession, listener);
            openSession(sessionCreateSession, listener);
        } catch (Throwable th) {
            listener.onFailure(th);
        }
    }

    private final void configureSession(Session session, final Listener listener) {
        session.registerSessionTerminatedEventListener(new BiConsumer() { // from class: ru.ok.android.externcalls.sdk.wt.internal.WebTransportSocket$$ExternalSyntheticLambda1
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                WebTransportSocket.configureSession$lambda$3(this.f$0, listener, (Long) obj, (String) obj2);
            }
        });
        session.setBidirectionalStreamReceiveHandler(new Consumer() { // from class: ru.ok.android.externcalls.sdk.wt.internal.WebTransportSocket$$ExternalSyntheticLambda2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                WebTransportSocket.configureSession$lambda$4(this.f$0, (WebTransportStream) obj);
            }
        });
        session.setUnidirectionalStreamReceiveHandler(new Consumer() { // from class: ru.ok.android.externcalls.sdk.wt.internal.WebTransportSocket$$ExternalSyntheticLambda3
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                WebTransportSocket.configureSession$lambda$5(this.f$0, (WebTransportStream) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureSession$lambda$3(WebTransportSocket this$0, Listener listener, Long l, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(listener, "$listener");
        this$0.log.log("WebTransportSocket", "session has terminated with " + l + ", " + str);
        this$0.close(l != null ? (int) l.longValue() : 0, str == null ? "-" : str);
        int iLongValue = l != null ? (int) l.longValue() : 0;
        if (str == null) {
            str = "-";
        }
        listener.onClosed(iLongValue, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureSession$lambda$4(WebTransportSocket this$0, WebTransportStream webTransportStream) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.log.log("WebTransportSocket", "Got new BIDI stream");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureSession$lambda$5(WebTransportSocket this$0, WebTransportStream webTransportStream) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.log.log("WebTransportSocket", "Got new UNI stream");
    }

    private final void openSession(Session session, Listener listener) {
        session.open();
        listener.onOpen();
        WebTransportStream webTransportStreamCreateBidirectionalStream = session.createBidirectionalStream();
        if (webTransportStreamCreateBidirectionalStream != null) {
            handleAsync(Tracker.InviteAnalyticsConstants.ACTION_TYPE_SEND, webTransportStreamCreateBidirectionalStream, listener, new WebTransportSocket$openSession$1$1(this));
            readStreamData(session, webTransportStreamCreateBidirectionalStream, listener);
        }
    }

    private final void handleAsync(final String str, final Object obj, final Listener listener, final Function2 function2) {
        Thread thread = new Thread(new Runnable() { // from class: ru.ok.android.externcalls.sdk.wt.internal.WebTransportSocket$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                WebTransportSocket.handleAsync$lambda$7(this.f$0, str, function2, obj, listener);
            }
        });
        thread.setName("wt-" + str);
        thread.setDaemon(true);
        thread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleAsync$lambda$7(WebTransportSocket this$0, String action, Function2 handler, Object obj, Listener listener) {
        RTCLog rTCLog;
        StringBuilder sb;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(action, "$action");
        Intrinsics.checkNotNullParameter(handler, "$handler");
        Intrinsics.checkNotNullParameter(listener, "$listener");
        this$0.log.log("WebTransportSocket", action + " thread is about to start");
        try {
            handler.invoke(obj, listener);
            rTCLog = this$0.log;
            sb = new StringBuilder();
        } catch (Throwable th) {
            try {
                this$0.log.logException("WebTransportSocket", action + " thread raised an exception", th);
                listener.onFailure(th);
                rTCLog = this$0.log;
                sb = new StringBuilder();
            } catch (Throwable th2) {
                this$0.log.log("WebTransportSocket", action + " thread has finished");
                throw th2;
            }
        }
        sb.append(action);
        sb.append(" thread has finished");
        rTCLog.log("WebTransportSocket", sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendStreamData(WebTransportStream webTransportStream, Listener listener) {
        byte[] bArr = new byte[8];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        while (true) {
            try {
                ReentrantLock reentrantLock = this.messageQueueLock;
                reentrantLock.lock();
                try {
                    try {
                        this.messageQueueCondition.await();
                        if (this.released) {
                            break;
                        }
                        OutputStream outputStream = webTransportStream.getOutputStream();
                        if (outputStream == null) {
                            throw new IOException("wt stream has no output");
                        }
                        Intrinsics.checkNotNull(outputStream);
                        while (!this.messageQueue.isEmpty()) {
                            Object objRemove = this.messageQueue.remove(0);
                            Intrinsics.checkNotNullExpressionValue(objRemove, "removeAt(...)");
                            byte[] bytes = ((String) objRemove).getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            byte[] bArrCompress = this.compressorDecompressor.compress(bytes, 0, bytes.length);
                            try {
                                byteBufferWrap.position(0);
                                VariableLengthInteger.encode(bArrCompress.length, byteBufferWrap);
                                outputStream.write(bArr, 0, byteBufferWrap.position());
                                outputStream.write(bArrCompress);
                                outputStream.flush();
                            } catch (IOException e) {
                                this.log.logException("WebTransportSocket", "Error on write to wt stream", e);
                                throw e;
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (InterruptedException e2) {
                        this.log.logException("WebTransportSocket", "Send stream interrputed", e2);
                        reentrantLock.unlock();
                    }
                } finally {
                    reentrantLock.unlock();
                }
            } finally {
                this.log.log("WebTransportSocket", "Write thread has completed");
            }
        }
    }

    private final void readStreamData(Session session, WebTransportStream webTransportStream, Listener listener) {
        InputStream inputStream;
        try {
            try {
                inputStream = webTransportStream.getInputStream();
            } catch (IOException e) {
                if (!this.released) {
                    this.log.logException("WebTransportSocket", "Error on read from wt stream", e);
                    throw e;
                }
            }
            if (inputStream == null) {
                throw new IOException("wt stream has no input");
            }
            byte[] bArr = new byte[1024];
            loop0: while (true) {
                try {
                    int i = VariableLengthInteger.parse(inputStream);
                    if (i > bArr.length) {
                        bArr = new byte[i];
                    }
                    int i2 = 0;
                    while (i2 < i) {
                        int i3 = inputStream.read(bArr, i2, i - i2);
                        if (i3 < 0) {
                            break loop0;
                        } else {
                            i2 += i3;
                        }
                    }
                    byte[] bArrDecompress = this.compressorDecompressor.decompress(bArr, 0, i2);
                    listener.onMessage(new String(bArrDecompress, 0, bArrDecompress.length, Charsets.UTF_8));
                } catch (EOFException unused) {
                    this.log.log("WebTransportSocket", "Got EOF while trying to parse next packet length. Guess the stream is closed, exit silently");
                }
            }
            this.log.log("WebTransportSocket", "stream closed, leave recv loop");
            this.log.log("WebTransportSocket", "Read thread has completed");
        } catch (Throwable th) {
            this.log.log("WebTransportSocket", "Read thread has completed");
            throw th;
        }
    }

    /* JADX INFO: compiled from: WebTransportSocket.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

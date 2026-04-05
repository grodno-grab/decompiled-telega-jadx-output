package tech.kwik.flupke.webtransport.impl;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.util.Objects;
import java.util.Optional;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import tech.kwik.flupke.core.Capsule;
import tech.kwik.flupke.core.CapsuleProtocolStream;
import tech.kwik.flupke.core.Http3Connection;
import tech.kwik.flupke.core.HttpStream;
import tech.kwik.flupke.impl.VariableLengthIntegerUtil;
import tech.kwik.flupke.webtransport.Session;
import tech.kwik.flupke.webtransport.WebTransportStream;
import tech.kwik.flupke.webtransport.impl.SessionImpl;

/* JADX INFO: loaded from: classes5.dex */
public class SessionImpl implements Session {
    private Consumer bidirectionalStreamReceiveHandler;
    private final Thread capsuleProcessorThread;
    private final CapsuleProtocolStream connectStream;
    private final WebTransportContext context;
    private final Http3Connection http3Connection;
    private final SessionFactory sessionFactory;
    private final long sessionId;
    private BiConsumer sessionTerminatedEventListener;
    private volatile State state;
    private Consumer unidirectionalStreamReceiveHandler;
    private final ReentrantLock stateChangeLock = new ReentrantLock();
    private Queue sendingStreams = new ConcurrentLinkedQueue();
    private Queue receivingStreams = new ConcurrentLinkedQueue();

    /* JADX INFO: Access modifiers changed from: private */
    enum State {
        CREATED,
        OPEN,
        CLOSING,
        CLOSED
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$changeState$15(State state) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$changeState$16(State state) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$closedByPeer$11(State state) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$4(Long l, String str) {
    }

    SessionImpl(Http3Connection http3Connection, WebTransportContext webTransportContext, final CapsuleProtocolStream capsuleProtocolStream, Consumer consumer, Consumer consumer2, SessionFactory sessionFactory) {
        this.http3Connection = http3Connection;
        this.context = webTransportContext;
        this.connectStream = capsuleProtocolStream;
        long streamId = capsuleProtocolStream.getStreamId();
        this.sessionId = streamId;
        this.sessionFactory = sessionFactory;
        this.state = State.CREATED;
        this.unidirectionalStreamReceiveHandler = (Consumer) Optional.ofNullable(consumer).orElse(new Consumer() { // from class: tech.kwik.flupke.webtransport.impl.SessionImpl$$ExternalSyntheticLambda2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                SessionImpl.lambda$new$2((WebTransportStream) obj);
            }
        });
        this.bidirectionalStreamReceiveHandler = (Consumer) Optional.ofNullable(consumer2).orElse(new Consumer() { // from class: tech.kwik.flupke.webtransport.impl.SessionImpl$$ExternalSyntheticLambda3
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                SessionImpl.lambda$new$3((WebTransportStream) obj);
            }
        });
        this.sessionTerminatedEventListener = new BiConsumer() { // from class: tech.kwik.flupke.webtransport.impl.SessionImpl$$ExternalSyntheticLambda4
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                SessionImpl.lambda$new$4((Long) obj, (String) obj2);
            }
        };
        capsuleProtocolStream.registerCapsuleParser(10307L, new Function() { // from class: tech.kwik.flupke.webtransport.impl.SessionImpl$$ExternalSyntheticLambda5
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return SessionImpl.lambda$new$5((InputStream) obj);
            }
        });
        Thread thread = new Thread(new Runnable() { // from class: tech.kwik.flupke.webtransport.impl.SessionImpl$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$new$6(capsuleProtocolStream);
            }
        }, "webtransport-connectstream-" + streamId);
        this.capsuleProcessorThread = thread;
        thread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$2(WebTransportStream webTransportStream) {
        System.err.println("No handler set for incoming unidirectional stream.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$3(WebTransportStream webTransportStream) {
        System.err.println("No handler set for incoming bidirectional stream.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Capsule lambda$new$5(InputStream inputStream) {
        try {
            return new CloseWebtransportSessionCapsule(inputStream);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$open$7(State state) {
        return state == State.CREATED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$open$8(State state) {
        return state == State.OPEN;
    }

    @Override // tech.kwik.flupke.webtransport.Session
    public void open() {
        changeState(State.OPEN, new Predicate() { // from class: tech.kwik.flupke.webtransport.impl.SessionImpl$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return SessionImpl.lambda$open$7((SessionImpl.State) obj);
            }
        }, new Predicate() { // from class: tech.kwik.flupke.webtransport.impl.SessionImpl$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return SessionImpl.lambda$open$8((SessionImpl.State) obj);
            }
        });
        this.sessionFactory.startSession(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: receiveAndProcessCapsules, reason: merged with bridge method [inline-methods] */
    public void lambda$new$6(CapsuleProtocolStream capsuleProtocolStream) {
        boolean z = false;
        while (!z) {
            try {
                Capsule capsuleReceive = capsuleProtocolStream.receive();
                if (capsuleReceive.getType() == 10307) {
                    closedByPeer(r1.getApplicationErrorCode(), ((CloseWebtransportSessionCapsule) capsuleReceive).getApplicationErrorMessage());
                    z = true;
                }
            } catch (IOException unused) {
                closedByPeer(0L, "");
                return;
            }
        }
    }

    @Override // tech.kwik.flupke.webtransport.Session
    public WebTransportStream createBidirectionalStream() throws IOException {
        checkState();
        HttpStream httpStreamCreateBidirectionalStream = this.http3Connection.createBidirectionalStream();
        VariableLengthIntegerUtil.write(65L, httpStreamCreateBidirectionalStream.getOutputStream());
        VariableLengthIntegerUtil.write(this.sessionId, httpStreamCreateBidirectionalStream.getOutputStream());
        this.sendingStreams.add(httpStreamCreateBidirectionalStream);
        this.receivingStreams.add(httpStreamCreateBidirectionalStream);
        return wrap(httpStreamCreateBidirectionalStream);
    }

    private void checkState() throws IOException {
        if (this.state == State.CREATED) {
            throw new IllegalStateException("Session is not opened yet");
        }
        if (this.state != State.OPEN) {
            throw new IOException("Session is closed");
        }
    }

    @Override // tech.kwik.flupke.webtransport.Session
    public void setUnidirectionalStreamReceiveHandler(Consumer consumer) {
        Objects.requireNonNull(consumer);
        this.unidirectionalStreamReceiveHandler = consumer;
    }

    @Override // tech.kwik.flupke.webtransport.Session
    public void setBidirectionalStreamReceiveHandler(Consumer consumer) {
        Objects.requireNonNull(consumer);
        this.bidirectionalStreamReceiveHandler = consumer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$close$10(State state) {
        return state == State.CLOSING || state == State.CLOSED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$close$9(State state) {
        return state == State.OPEN;
    }

    @Override // tech.kwik.flupke.webtransport.Session
    public void close(long j, String str) {
        if (changeState(State.CLOSING, new Predicate() { // from class: tech.kwik.flupke.webtransport.impl.SessionImpl$$ExternalSyntheticLambda7
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return SessionImpl.lambda$close$9((SessionImpl.State) obj);
            }
        }, new Predicate() { // from class: tech.kwik.flupke.webtransport.impl.SessionImpl$$ExternalSyntheticLambda8
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return SessionImpl.lambda$close$10((SessionImpl.State) obj);
            }
        })) {
            if (j < 0 || j > 4294967295L) {
                throw new IllegalArgumentException("Application error code must be a 32-bit unsigned integer");
            }
            if (str.getBytes().length > 1024) {
                throw new IllegalArgumentException("Error message must not be longer than 1024 bytes");
            }
            this.connectStream.sendAndClose(new CloseWebtransportSessionCapsule((int) j, str));
            stopSending();
            resetSenders();
            abortReading();
            stopReceivingCapsules();
            this.sessionTerminatedEventListener.accept(Long.valueOf(j), str);
            this.sessionFactory.removeSession(this);
        }
    }

    private void stopReceivingCapsules() {
        this.capsuleProcessorThread.interrupt();
    }

    @Override // tech.kwik.flupke.webtransport.Session
    public void registerSessionTerminatedEventListener(BiConsumer biConsumer) {
        Objects.requireNonNull(biConsumer);
        this.sessionTerminatedEventListener = biConsumer;
    }

    void handleStream(HttpStream httpStream) {
        if (httpStream.isUnidirectional()) {
            handleUnidirectionalStream(httpStream);
        } else {
            handleBidirectionalStream(httpStream);
        }
    }

    void handleUnidirectionalStream(HttpStream httpStream) {
        if (this.state == State.OPEN) {
            this.receivingStreams.add(httpStream);
            this.unidirectionalStreamReceiveHandler.accept(wrapInputOnly(httpStream));
        } else {
            httpStream.abortReading(386759528L);
        }
    }

    void handleBidirectionalStream(HttpStream httpStream) {
        if (this.state == State.OPEN) {
            this.sendingStreams.add(httpStream);
            this.receivingStreams.add(httpStream);
            this.bidirectionalStreamReceiveHandler.accept(wrap(httpStream));
        } else {
            httpStream.abortReading(386759528L);
            httpStream.resetStream(386759528L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$closedByPeer$12(State state) {
        return state == State.CLOSING || state == State.CLOSED;
    }

    void closedByPeer(long j, String str) {
        if (changeState(State.CLOSING, new Predicate() { // from class: tech.kwik.flupke.webtransport.impl.SessionImpl$$ExternalSyntheticLambda12
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return SessionImpl.lambda$closedByPeer$11((SessionImpl.State) obj);
            }
        }, new Predicate() { // from class: tech.kwik.flupke.webtransport.impl.SessionImpl$$ExternalSyntheticLambda13
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return SessionImpl.lambda$closedByPeer$12((SessionImpl.State) obj);
            }
        })) {
            stopSending();
            resetSenders();
            abortReading();
            try {
                this.connectStream.close();
            } catch (IOException unused) {
            }
            this.sessionFactory.removeSession(this);
            this.sessionTerminatedEventListener.accept(Long.valueOf(j), str);
        }
    }

    private void stopSending() {
        changeState(State.CLOSED);
    }

    private void resetSenders() {
        this.sendingStreams.forEach(new Consumer() { // from class: tech.kwik.flupke.webtransport.impl.SessionImpl$$ExternalSyntheticLambda11
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((HttpStream) obj).resetStream(386759528L);
            }
        });
    }

    private void abortReading() {
        this.receivingStreams.forEach(new Consumer() { // from class: tech.kwik.flupke.webtransport.impl.SessionImpl$$ExternalSyntheticLambda14
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((HttpStream) obj).abortReading(386759528L);
            }
        });
    }

    private WebTransportStream wrap(final HttpStream httpStream) {
        return new WebTransportStream() { // from class: tech.kwik.flupke.webtransport.impl.SessionImpl.1
            @Override // tech.kwik.flupke.webtransport.WebTransportStream
            public OutputStream getOutputStream() {
                return httpStream.getOutputStream();
            }

            @Override // tech.kwik.flupke.webtransport.WebTransportStream
            public InputStream getInputStream() {
                return httpStream.getInputStream();
            }
        };
    }

    private WebTransportStream wrapInputOnly(final HttpStream httpStream) {
        return new WebTransportStream() { // from class: tech.kwik.flupke.webtransport.impl.SessionImpl.2
            @Override // tech.kwik.flupke.webtransport.WebTransportStream
            public OutputStream getOutputStream() {
                return null;
            }

            @Override // tech.kwik.flupke.webtransport.WebTransportStream
            public InputStream getInputStream() {
                return httpStream.getInputStream();
            }
        };
    }

    private void changeState(State state) {
        changeState(state, new Predicate() { // from class: tech.kwik.flupke.webtransport.impl.SessionImpl$$ExternalSyntheticLambda9
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return SessionImpl.lambda$changeState$15((SessionImpl.State) obj);
            }
        }, new Predicate() { // from class: tech.kwik.flupke.webtransport.impl.SessionImpl$$ExternalSyntheticLambda10
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return SessionImpl.lambda$changeState$16((SessionImpl.State) obj);
            }
        });
    }

    private boolean changeState(State state, Predicate predicate, Predicate predicate2) {
        this.stateChangeLock.lock();
        try {
            if (!predicate2.test(this.state)) {
                if (!predicate.test(this.state)) {
                    throw new IllegalStateException("Invalid state transition from " + this.state + " to " + state);
                }
                this.state = state;
                this.stateChangeLock.unlock();
                return true;
            }
            this.stateChangeLock.unlock();
            return false;
        } catch (Throwable th) {
            this.stateChangeLock.unlock();
            throw th;
        }
    }

    public long getSessionId() {
        return this.sessionId;
    }

    public boolean isOpen() {
        return this.state == State.OPEN;
    }
}

package tech.kwik.flupke.webtransport.impl;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;
import java.util.function.Function;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.flupke.core.HttpStream;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractSessionFactoryImpl implements SessionFactory {
    private volatile int streamsQueued;
    protected final Map sessionRegistry = new ConcurrentHashMap();
    private final ReentrantLock registrationLock = new ReentrantLock();
    private final Map streamQueue = new ConcurrentHashMap();
    private final int maxStreamsQueued = 3;
    private volatile long latestSessionId = -1;

    protected void handleUnidirectionalStream(HttpStream httpStream) {
        try {
            attachStreamToSessionOrQueue(VariableLengthInteger.parseLong(httpStream.getInputStream()), httpStream);
        } catch (IOException unused) {
        } catch (BufferedStreamsLimitExceededException unused2) {
            httpStream.abortReading(966049156L);
        }
    }

    protected void handleBidirectionalStream(HttpStream httpStream) {
        try {
            InputStream inputStream = httpStream.getInputStream();
            if (VariableLengthInteger.parseLong(inputStream) == 65) {
                attachStreamToSessionOrQueue(VariableLengthInteger.parseLong(inputStream), httpStream);
            }
        } catch (IOException unused) {
        } catch (BufferedStreamsLimitExceededException unused2) {
            httpStream.abortReading(966049156L);
            httpStream.resetStream(966049156L);
        }
    }

    private void attachStreamToSessionOrQueue(long j, HttpStream httpStream) {
        this.registrationLock.lock();
        try {
            SessionImpl sessionImpl = (SessionImpl) this.sessionRegistry.get(Long.valueOf(j));
            if (sessionImpl != null && sessionImpl.isOpen()) {
                sessionImpl.handleStream(httpStream);
            } else {
                if (sessionImpl == null && j <= this.latestSessionId) {
                    httpStream.abortReading(386759528L);
                    if (httpStream.isBidirectional()) {
                        httpStream.resetStream(386759528L);
                    }
                    this.registrationLock.unlock();
                    return;
                }
                if (this.streamsQueued >= 3) {
                    throw new BufferedStreamsLimitExceededException();
                }
                ((List) this.streamQueue.computeIfAbsent(Long.valueOf(j), new Function() { // from class: tech.kwik.flupke.webtransport.impl.AbstractSessionFactoryImpl$$ExternalSyntheticLambda0
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return AbstractSessionFactoryImpl.lambda$attachStreamToSessionOrQueue$0((Long) obj);
                    }
                })).add(httpStream);
                this.streamsQueued++;
            }
            this.registrationLock.unlock();
        } catch (Throwable th) {
            this.registrationLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$attachStreamToSessionOrQueue$0(Long l) {
        return new ArrayList();
    }

    protected void registerSession(SessionImpl sessionImpl) {
        this.registrationLock.lock();
        try {
            this.latestSessionId = sessionImpl.getSessionId();
            this.sessionRegistry.put(Long.valueOf(sessionImpl.getSessionId()), sessionImpl);
        } finally {
            this.registrationLock.unlock();
        }
    }

    @Override // tech.kwik.flupke.webtransport.impl.SessionFactory
    public void startSession(final SessionImpl sessionImpl) {
        this.registrationLock.lock();
        try {
            List list = (List) this.streamQueue.remove(Long.valueOf(sessionImpl.getSessionId()));
            if (list != null) {
                list.forEach(new Consumer() { // from class: tech.kwik.flupke.webtransport.impl.AbstractSessionFactoryImpl$$ExternalSyntheticLambda1
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        sessionImpl.handleStream((HttpStream) obj);
                    }
                });
                this.streamsQueued -= list.size();
            }
        } finally {
            this.registrationLock.unlock();
        }
    }

    @Override // tech.kwik.flupke.webtransport.impl.SessionFactory
    public void removeSession(SessionImpl sessionImpl) {
        this.registrationLock.lock();
        try {
            this.sessionRegistry.remove(Long.valueOf(sessionImpl.getSessionId()));
            this.streamQueue.remove(Long.valueOf(sessionImpl.getSessionId()));
        } finally {
            this.registrationLock.unlock();
        }
    }
}

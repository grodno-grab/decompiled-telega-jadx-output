package ru.ok.android.externcalls.analytics.internal.event;

import android.app.Application;
import android.content.Context;
import android.os.HandlerThread;
import android.os.Looper;
import com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$$ExternalSyntheticBackportWithForwarding0;
import java.io.File;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.inject.Provider;
import ru.ok.android.commons.app.ApplicationProvider;
import ru.ok.android.externcalls.analytics.config.CallAnalyticsConfig;
import ru.ok.android.externcalls.analytics.events.CallAnalyticsEvent;
import ru.ok.android.externcalls.analytics.internal.config.CallAnalyticsConfigStorage;
import ru.ok.android.externcalls.analytics.internal.upload.Uploader;
import ru.ok.android.externcalls.analytics.internal.upload.Worker;

/* JADX INFO: loaded from: classes5.dex */
public final class EventQueueCollector {
    private static volatile EventQueueCollector lastInstance;
    private final EventChannel channel;
    private final Context context;
    private static final ConcurrentHashMap INSTANCES = new ConcurrentHashMap();
    private static volatile Uploader.IdleStateProvider idleStateProvider = null;
    private static final LooperProvider looperProvider = new LooperProvider();
    private final AtomicReference compressionEnabled = new AtomicReference();
    private final AtomicReference worker = new AtomicReference();
    private final AtomicReference uploader = new AtomicReference();
    private final Lock uploadLock = new ReentrantLock();

    public interface IdleStateProvider {
        boolean isIdle();
    }

    private EventQueueCollector(Context context, EventChannel eventChannel) {
        this.context = context;
        this.channel = eventChannel;
    }

    public static EventQueueCollector getInstance(EventChannel eventChannel) {
        Application application = ApplicationProvider.getApplication();
        EventQueueCollector eventQueueCollector = lastInstance;
        if (eventQueueCollector != null && eventQueueCollector.channel.equals(eventChannel)) {
            return eventQueueCollector;
        }
        ConcurrentHashMap concurrentHashMap = INSTANCES;
        EventQueueCollector eventQueueCollector2 = (EventQueueCollector) concurrentHashMap.get(eventChannel);
        if (eventQueueCollector2 != null) {
            lastInstance = eventQueueCollector2;
            return eventQueueCollector2;
        }
        EventQueueCollector eventQueueCollector3 = new EventQueueCollector(application, eventChannel);
        EventQueueCollector eventQueueCollector4 = (EventQueueCollector) concurrentHashMap.putIfAbsent(eventChannel, eventQueueCollector3);
        if (eventQueueCollector4 != null) {
            lastInstance = eventQueueCollector4;
            return eventQueueCollector4;
        }
        eventQueueCollector3.getUploader().setIdleStateProvider(idleStateProvider);
        lastInstance = eventQueueCollector3;
        return eventQueueCollector3;
    }

    public void addEvent(CallAnalyticsEvent callAnalyticsEvent) {
        if (!this.channel.matches(callAnalyticsEvent)) {
            throw new IllegalArgumentException("Unexpected event " + callAnalyticsEvent.getApiMethodName() + ", collector=" + callAnalyticsEvent.getCollector());
        }
        getWorker().scheduleEventSend(callAnalyticsEvent);
    }

    public void grabAndUpload() {
        try {
            this.uploadLock.lock();
            Worker worker = getWorker();
            final Uploader uploader = getUploader();
            Objects.requireNonNull(uploader);
            worker.grab(new Provider() { // from class: ru.ok.android.externcalls.analytics.internal.event.EventQueueCollector$$ExternalSyntheticLambda0
                @Override // javax.inject.Provider
                public final Object get() {
                    return uploader.getSink();
                }
            });
            this.uploadLock.unlock();
            getUploader().upload();
        } catch (Throwable th) {
            this.uploadLock.unlock();
            throw th;
        }
    }

    public void uploadGrabbed() {
        getUploader().upload();
    }

    public static void setIdleStateProvider(final IdleStateProvider idleStateProvider2) {
        Uploader.IdleStateProvider idleStateProvider3 = idleStateProvider2 == null ? null : new Uploader.IdleStateProvider() { // from class: ru.ok.android.externcalls.analytics.internal.event.EventQueueCollector$$ExternalSyntheticLambda1
            @Override // ru.ok.android.externcalls.analytics.internal.upload.Uploader.IdleStateProvider
            public final boolean isIdle() {
                return idleStateProvider2.isIdle();
            }
        };
        idleStateProvider = idleStateProvider3;
        for (EventQueueCollector eventQueueCollector : INSTANCES.values()) {
            Uploader uploader = eventQueueCollector.getUploader();
            if (uploader != null) {
                uploader.setIdleStateProvider(idleStateProvider3);
            }
            Worker worker = eventQueueCollector.getWorker();
            if (worker != null) {
                worker.setIdleStateProvider(idleStateProvider3);
            }
        }
    }

    private Worker getWorker() {
        Worker worker = (Worker) this.worker.get();
        if (worker != null) {
            return worker;
        }
        Worker worker2 = new Worker(looperProvider, new OneLogFile("append"), new ReentrantLock(), this.channel, isContentCompressionEnabled());
        return ByteQuadsCanonicalizer$$ExternalSyntheticBackportWithForwarding0.m(this.worker, null, worker2) ? worker2 : (Worker) this.worker.get();
    }

    private Uploader getUploader() {
        Uploader uploader = (Uploader) this.uploader.get();
        if (uploader != null) {
            return uploader;
        }
        Uploader uploaderCreate = Uploader.create(looperProvider, new OneLogFile("upload"), this.uploadLock, this.channel, isContentCompressionEnabled());
        return ByteQuadsCanonicalizer$$ExternalSyntheticBackportWithForwarding0.m(this.uploader, null, uploaderCreate) ? uploaderCreate : (Uploader) this.uploader.get();
    }

    private boolean isContentCompressionEnabled() {
        Boolean bool = (Boolean) this.compressionEnabled.get();
        if (bool != null) {
            return bool.booleanValue();
        }
        CallAnalyticsConfig config = CallAnalyticsConfigStorage.INSTANCE.getConfig();
        boolean z = config != null && config.getUpload().getCompressContent();
        return ByteQuadsCanonicalizer$$ExternalSyntheticBackportWithForwarding0.m(this.compressionEnabled, null, Boolean.valueOf(z)) ? z : ((Boolean) this.compressionEnabled.get()).booleanValue();
    }

    private static final class LooperProvider implements Provider {
        private volatile Looper looper;

        private LooperProvider() {
        }

        @Override // javax.inject.Provider
        public Looper get() {
            if (this.looper == null) {
                synchronized (this) {
                    try {
                        if (this.looper == null) {
                            HandlerThread handlerThread = new HandlerThread("one-log");
                            handlerThread.start();
                            this.looper = handlerThread.getLooper();
                        }
                    } finally {
                    }
                }
            }
            return this.looper;
        }
    }

    private final class OneLogFile implements Provider {
        private File cachedFile;
        private final String name;

        public OneLogFile(String str) {
            this.name = str;
        }

        @Override // javax.inject.Provider
        public File get() {
            File file = this.cachedFile;
            if (file != null) {
                return file;
            }
            File file2 = new File(new File(new File(EventQueueCollector.this.context.getFilesDir(), "calls-sdk-analytics"), EventQueueCollector.this.channel.getApiMethod()), this.name);
            this.cachedFile = file2;
            return file2;
        }
    }
}

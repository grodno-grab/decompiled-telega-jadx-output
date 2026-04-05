package ru.ok.android.onelog;

import android.app.Application;
import android.content.Context;
import com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$$ExternalSyntheticBackportWithForwarding0;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.inject.Provider;
import ru.ok.android.commons.app.ApplicationProvider;

/* JADX INFO: loaded from: classes5.dex */
final class Collector implements OneLogAppender {
    private static final ConcurrentHashMap INSTANCES = new ConcurrentHashMap();
    private static Collector lastInstance;
    private final String collector;
    private final Context context;
    private final AtomicReference worker = new AtomicReference();
    private final AtomicReference uploader = new AtomicReference();
    private final Provider uploadFile = new OneLogFile("upload");
    private final Lock uploadLock = new ReentrantLock();

    private Collector(Context context, String str) {
        this.context = context;
        this.collector = str;
    }

    static Collector getInstance(String str) {
        Application application = ApplicationProvider.getApplication();
        Collector collector = lastInstance;
        if (collector != null && str.equals(collector.collector)) {
            return collector;
        }
        ConcurrentHashMap concurrentHashMap = INSTANCES;
        Collector collector2 = (Collector) concurrentHashMap.get(str);
        if (collector2 != null) {
            lastInstance = collector2;
            return collector2;
        }
        Collector collector3 = new Collector(application, str);
        Collector collector4 = (Collector) concurrentHashMap.putIfAbsent(str, collector3);
        if (collector4 != null) {
            lastInstance = collector4;
            return collector4;
        }
        lastInstance = collector3;
        return collector3;
    }

    @Override // ru.ok.android.onelog.OneLogAppender
    public void append(OneLogItem oneLogItem) {
        String strCollector = oneLogItem.collector();
        if (!strCollector.equals(this.collector)) {
            throw new IllegalArgumentException("Unexpected collector " + strCollector);
        }
        getWorker().append(oneLogItem);
    }

    @Override // java.io.Flushable
    public void flush() {
        getWorker().flush();
    }

    void upload() {
        try {
            this.uploadLock.lock();
            getWorker().grab((File) this.uploadFile.get());
            this.uploadLock.unlock();
            getUploader().upload();
        } catch (Throwable th) {
            this.uploadLock.unlock();
            throw th;
        }
    }

    private Worker getWorker() {
        Worker worker = (Worker) this.worker.get();
        if (worker != null) {
            return worker;
        }
        Worker worker2 = new Worker(new OneLogFile("append"), new ReentrantLock(), this.collector);
        return ByteQuadsCanonicalizer$$ExternalSyntheticBackportWithForwarding0.m(this.worker, null, worker2) ? worker2 : (Worker) this.worker.get();
    }

    private Uploader getUploader() {
        Uploader uploader = (Uploader) this.uploader.get();
        if (uploader != null) {
            return uploader;
        }
        Uploader uploader2 = new Uploader(this.uploadFile, this.uploadLock, this.collector);
        return ByteQuadsCanonicalizer$$ExternalSyntheticBackportWithForwarding0.m(this.uploader, null, uploader2) ? uploader2 : (Uploader) this.uploader.get();
    }

    public static void flushAll() {
        Iterator it = INSTANCES.values().iterator();
        while (it.hasNext()) {
            ((Collector) it.next()).flush();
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
            File file2 = new File(new File(new File(Collector.this.context.getFilesDir(), "onelog"), Collector.this.collector), this.name);
            this.cachedFile = file2;
            return file2;
        }
    }
}

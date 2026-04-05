package tech.kwik.core.concurrent;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class DaemonThreadFactory implements ThreadFactory {
    private final String threadBaseName;
    private final AtomicInteger threadNumber = new AtomicInteger(1);

    public DaemonThreadFactory(String str) {
        this.threadBaseName = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.threadBaseName + "-" + this.threadNumber.getAndIncrement());
        thread.setDaemon(true);
        return thread;
    }
}

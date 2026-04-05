package ru.ok.android.api.session;

import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiConfig;
import ru.ok.android.api.session.ApiConfigStore;

/* JADX INFO: compiled from: AtomicApiConfigStore.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AtomicApiConfigStore implements ApiConfigStore {
    public static final Companion Companion = new Companion(null);
    private final ApiConfigStore delegate;
    private final ReentrantReadWriteLock lock;

    public AtomicApiConfigStore(ApiConfigStore delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
        this.lock = new ReentrantReadWriteLock();
    }

    @Override // ru.ok.android.api.session.ApiConfigStore
    public ApiConfig getApiConfig() {
        ReentrantReadWriteLock.ReadLock lock = this.lock.readLock();
        lock.lock();
        try {
            return this.delegate.getApiConfig();
        } finally {
            lock.unlock();
        }
    }

    @Override // ru.ok.android.api.session.ApiConfigStore
    public void setApiConfig(ApiConfig value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ReentrantReadWriteLock reentrantReadWriteLock = this.lock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.delegate.setApiConfig(value);
            Unit unit = Unit.INSTANCE;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // ru.ok.android.api.session.ApiConfigStore
    public ApiConfig updateApiConfig(ApiConfigStore.Updater updater) {
        Intrinsics.checkNotNullParameter(updater, "updater");
        ReentrantReadWriteLock reentrantReadWriteLock = this.lock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            return this.delegate.updateApiConfig(updater);
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    /* JADX INFO: compiled from: AtomicApiConfigStore.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AtomicApiConfigStore create(ApiConfig initialConfig) {
            Intrinsics.checkNotNullParameter(initialConfig, "initialConfig");
            return new AtomicApiConfigStore(new SimpleApiConfigStore(initialConfig));
        }
    }
}

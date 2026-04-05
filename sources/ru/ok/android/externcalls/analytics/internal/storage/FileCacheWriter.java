package ru.ok.android.externcalls.analytics.internal.storage;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.locks.Lock;
import java.util.zip.GZIPOutputStream;
import javax.inject.Provider;
import ru.ok.android.api.json.PlainJsonWriter;
import ru.ok.android.commons.io.OutputStreamWriter;
import ru.ok.android.externcalls.analytics.events.CallAnalyticsEvent;
import ru.ok.android.externcalls.analytics.internal.config.CallAnalyticsConfigStorage;
import ru.ok.android.externcalls.analytics.internal.event.EventSerializer;
import ru.ok.android.externcalls.analytics.log.CallAnalyticsLogger;
import ru.ok.android.util.Files;

/* JADX INFO: loaded from: classes5.dex */
public final class FileCacheWriter {
    private final boolean compressContent;
    private final Provider file;
    private final Lock lock;
    private long length = -1;
    private final ByteArrayOutputStream proxyStream = new ByteArrayOutputStream();
    private final CallAnalyticsLogger logger = CallAnalyticsConfigStorage.INSTANCE.getLogger();

    public FileCacheWriter(Provider provider, boolean z, Lock lock) {
        this.file = provider;
        this.lock = lock;
        this.compressContent = z;
    }

    public long length() {
        long j = this.length;
        if (j >= 0) {
            return j;
        }
        File file = (File) this.file.get();
        try {
            this.lock.lock();
            long length = Files.length(file);
            this.length = length;
            if (length > 0) {
                verifyOutputFormat(file);
            }
            this.lock.unlock();
            return this.length;
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public void writeToCache(CallAnalyticsEvent callAnalyticsEvent) {
        FileOutputStream fileOutputStream;
        boolean z;
        File file = (File) this.file.get();
        if (length() > 10000000) {
            this.logger.w("CallAnalyticsFileCacheWriter", "append file too big, drop");
            try {
                drop();
            } catch (IOException e) {
                this.logger.e("CallAnalyticsFileCacheWriter", "drop failed", e);
            }
        }
        try {
            try {
                this.lock.lock();
                Files.mkfile(file);
                z = true;
                fileOutputStream = new FileOutputStream(file, true);
            } catch (IOException e2) {
                this.logger.e("CallAnalyticsFileCacheWriter", "Error while writing to disk" + callAnalyticsEvent, e2);
                try {
                    Files.delete(file);
                } catch (IOException unused) {
                    this.logger.e("CallAnalyticsFileCacheWriter", "Can not delete broken file " + file.getPath(), e2);
                }
            }
            try {
                if (Files.length(file) <= 0) {
                    z = false;
                }
                atomicWrite(z, callAnalyticsEvent, fileOutputStream);
                fileOutputStream.close();
                this.logger.v("CallAnalyticsFileCacheWriter", "append (c=" + this.compressContent + ") " + callAnalyticsEvent);
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } finally {
            this.length = Files.length(file);
            this.lock.unlock();
        }
    }

    public void drop() {
        File file = (File) this.file.get();
        try {
            this.lock.lock();
            if (!file.exists()) {
                this.logger.d("CallAnalyticsFileCacheWriter", "no drop " + file);
                return;
            }
            Files.delete(file);
            this.logger.d("CallAnalyticsFileCacheWriter", "drop " + file);
        } finally {
            this.length = Files.length(file);
            this.lock.unlock();
        }
    }

    public void grab(Provider provider) {
        File file = (File) this.file.get();
        try {
            this.lock.lock();
            if (this.length == 0) {
                this.logger.d("CallAnalyticsFileCacheWriter", "grab | input file is empty, cancel");
            } else if (!file.exists()) {
                this.logger.d("CallAnalyticsFileCacheWriter", "grab | file " + file + " doesn't exist, cancel");
            } else {
                File file2 = (File) provider.get();
                this.logger.d("CallAnalyticsFileCacheWriter", "grab | " + file + " >> " + file2);
                if (Files.length(file2) > 10000000) {
                    Files.delete(file2);
                }
                long length = Files.length(file2);
                Files.cat(file2, file, this.compressContent);
                long length2 = Files.length(file2);
                this.logger.d("CallAnalyticsFileCacheWriter", "grab | done, size changed: " + length + " -> " + length2);
            }
        } finally {
            this.length = Files.length(file);
            this.lock.unlock();
        }
    }

    private void atomicWrite(boolean z, CallAnalyticsEvent callAnalyticsEvent, OutputStream outputStream) throws IOException {
        try {
            this.proxyStream.reset();
            OutputStream gZIPOutputStream = this.compressContent ? new GZIPOutputStream(this.proxyStream, 1024, true) : this.proxyStream;
            try {
                write(z, callAnalyticsEvent, gZIPOutputStream);
                if (gZIPOutputStream != null) {
                    gZIPOutputStream.close();
                }
                this.proxyStream.writeTo(outputStream);
                outputStream.flush();
            } finally {
            }
        } catch (RuntimeException e) {
            this.logger.report("CallAnalyticsFileCacheWriter", "Error writing event to file cache", new FileCacheException(e));
        }
    }

    private void write(boolean z, CallAnalyticsEvent callAnalyticsEvent, OutputStream outputStream) throws IOException {
        if (z) {
            outputStream.write(Files.SEPARATOR);
        }
        PlainJsonWriter plainJsonWriter = new PlainJsonWriter(new OutputStreamWriter(outputStream));
        try {
            EventSerializer.INSTANCE.serialize(plainJsonWriter, callAnalyticsEvent);
            plainJsonWriter.close();
        } catch (Throwable th) {
            try {
                plainJsonWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private void verifyOutputFormat(File file) {
        this.logger.d("CallAnalyticsFileCacheWriter", "Existing file is not empty, check compression state");
        try {
            if (Files.isCompressed(file) != this.compressContent) {
                this.logger.d("CallAnalyticsFileCacheWriter", "Existing file compression doesn't match expected compression state (" + this.compressContent + "), drop");
                try {
                    drop();
                } catch (IOException e) {
                    this.logger.e("CallAnalyticsFileCacheWriter", "drop caused by compression conflict failed", e);
                }
            } else {
                this.logger.d("CallAnalyticsFileCacheWriter", "Existing file compression state matches expected one (" + this.compressContent + ")");
            }
        } catch (Throwable th) {
            this.logger.e("CallAnalyticsFileCacheWriter", "Can't check if file compressed or not, drop", th);
            try {
                drop();
            } catch (IOException e2) {
                this.logger.e("CallAnalyticsFileCacheWriter", "drop caused by compression conflict check fault failed", e2);
            }
        }
    }
}

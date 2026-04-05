package ru.ok.android.externcalls.analytics.internal.upload;

import android.os.ConditionVariable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import javax.inject.Provider;
import ru.ok.android.externcalls.analytics.events.CallAnalyticsEvent;
import ru.ok.android.externcalls.analytics.internal.config.CallAnalyticsConfigStorage;
import ru.ok.android.externcalls.analytics.internal.event.EventChannel;
import ru.ok.android.externcalls.analytics.internal.storage.FileCacheWriter;
import ru.ok.android.externcalls.analytics.internal.upload.Uploader;
import ru.ok.android.externcalls.analytics.log.CallAnalyticsLogger;

/* JADX INFO: loaded from: classes5.dex */
public final class Worker {
    private final EventChannel channel;
    private final FileCacheWriter fileCacheWriter;
    private final Handler handler;
    private volatile long millisToUploadAny = Long.MAX_VALUE;
    private final ConcurrentHashMap millisToUpload = new ConcurrentHashMap();
    private final CallAnalyticsLogger logger = CallAnalyticsConfigStorage.INSTANCE.getLogger();

    public Worker(Provider provider, Provider provider2, Lock lock, EventChannel eventChannel, boolean z) {
        this.channel = eventChannel;
        this.fileCacheWriter = new FileCacheWriter(provider2, z, lock);
        this.handler = new Handler((Looper) provider.get(), new Callback());
    }

    public void scheduleEventSend(CallAnalyticsEvent callAnalyticsEvent) {
        Handler handler = this.handler;
        handler.sendMessage(Message.obtain(handler, 0, callAnalyticsEvent));
        long silenceToUploadMillis = CallAnalyticsConfigStorage.INSTANCE.getUpload().getSilenceToUploadMillis();
        if (silenceToUploadMillis < Long.MAX_VALUE) {
            this.handler.removeMessages(2);
            this.handler.sendEmptyMessageDelayed(2, silenceToUploadMillis);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleAppend(CallAnalyticsEvent callAnalyticsEvent) {
        this.fileCacheWriter.writeToCache(callAnalyticsEvent);
        int fileLengthTriggerToUploadBytes = CallAnalyticsConfigStorage.INSTANCE.getUpload().getFileLengthTriggerToUploadBytes();
        if (this.fileCacheWriter.length() >= fileLengthTriggerToUploadBytes) {
            this.logger.d("CallAnalyticsWorker", "trigger | log file size exceeded " + (fileLengthTriggerToUploadBytes / 1000) + "Kb");
            startUpload("file size");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleFlush(ConditionVariable conditionVariable) {
        conditionVariable.open();
        this.logger.d("CallAnalyticsWorker", "trigger flush");
        startUpload("flush");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleUploadSilenceTimeout() {
        long silenceToUploadMillis = CallAnalyticsConfigStorage.INSTANCE.getUpload().getSilenceToUploadMillis();
        this.logger.d("CallAnalyticsWorker", "trigger | time since last log item exceeded " + silenceToUploadMillis + "ms");
        startUpload("silence timeout");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleUploadMaxTimeout() {
        this.logger.d("CallAnalyticsWorker", "trigger | max time since log item passed");
        startUpload("timeout");
    }

    private void startUpload(String str) {
        this.logger.d("CallAnalyticsWorker", "upload requested. reason=" + str + ", channel=" + this.channel.getKey());
        UploadStarter.INSTANCE.startUpload(this.channel);
    }

    public void grab(Provider provider) {
        if (provider == null) {
            return;
        }
        this.fileCacheWriter.grab(provider);
    }

    public void setIdleStateProvider(Uploader.IdleStateProvider idleStateProvider) {
        long silenceToUploadMillis = CallAnalyticsConfigStorage.INSTANCE.getUpload().getSilenceToUploadMillis();
        if (silenceToUploadMillis < Long.MAX_VALUE && idleStateProvider != null && idleStateProvider.isIdle() && !this.handler.hasMessages(2)) {
            this.handler.sendEmptyMessageDelayed(2, silenceToUploadMillis);
            this.logger.d("CallAnalyticsWorker", "Schedule upload by timeout by leaving idle state");
        }
    }

    private class Callback implements Handler.Callback {
        private Callback() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                Worker.this.handleAppend((CallAnalyticsEvent) message.obj);
                return true;
            }
            if (i == 1) {
                Worker.this.handleFlush((ConditionVariable) message.obj);
                return true;
            }
            if (i == 2) {
                Worker.this.handleUploadSilenceTimeout();
                return true;
            }
            if (i != 3) {
                return false;
            }
            Worker.this.handleUploadMaxTimeout();
            return true;
        }
    }
}

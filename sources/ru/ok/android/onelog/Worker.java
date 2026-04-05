package ru.ok.android.onelog;

import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import javax.inject.Provider;
import ru.ok.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
final class Worker implements OneLogAppender {
    private static volatile Looper looper;
    private final FileAppender appender;
    private final String collector;
    private volatile Handler handler;
    private volatile long millisToUploadAny = Long.MAX_VALUE;
    private final ConcurrentHashMap millisToUpload = new ConcurrentHashMap();
    private int count = 0;

    protected Worker(Provider provider, Lock lock, String str) {
        this.collector = str;
        this.appender = new FileAppender(provider, lock, str);
    }

    private static Looper obtainLooper() {
        if (looper == null) {
            synchronized (Worker.class) {
                try {
                    if (looper == null) {
                        HandlerThread handlerThread = new HandlerThread("one-log");
                        handlerThread.start();
                        looper = handlerThread.getLooper();
                    }
                } finally {
                }
            }
        }
        return looper;
    }

    private Handler obtainHandler() {
        if (this.handler == null) {
            synchronized (this) {
                try {
                    if (this.handler == null) {
                        this.handler = new Handler(obtainLooper(), new Callback());
                    }
                } finally {
                }
            }
        }
        return this.handler;
    }

    private long getMaxTimeToUpload(String str) {
        Long l = (Long) this.millisToUpload.get(str);
        if (l != null && l.longValue() < Long.MAX_VALUE) {
            return l.longValue();
        }
        if (this.millisToUploadAny < Long.MAX_VALUE) {
            return this.millisToUploadAny;
        }
        return OneLogImpl.getInstance().getDefMaxMillisToUpload();
    }

    @Override // ru.ok.android.onelog.OneLogAppender
    public void append(OneLogItem oneLogItem) {
        Handler handlerObtainHandler = obtainHandler();
        handlerObtainHandler.sendMessage(Message.obtain(handlerObtainHandler, 0, oneLogItem));
        long defSilenceMillisToUpload = OneLogImpl.getInstance().getDefSilenceMillisToUpload();
        if (defSilenceMillisToUpload < Long.MAX_VALUE) {
            handlerObtainHandler.removeMessages(16);
            handlerObtainHandler.sendEmptyMessageDelayed(16, defSilenceMillisToUpload);
        }
        long maxTimeToUpload = getMaxTimeToUpload(oneLogItem.operation());
        if (maxTimeToUpload < Long.MAX_VALUE) {
            handlerObtainHandler.sendEmptyMessageDelayed(17, maxTimeToUpload);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleAppend(OneLogItem oneLogItem) {
        if (this.appender.length() > 10000000) {
            Logger.w("append file too big");
            drop();
        }
        this.appender.append(oneLogItem);
        this.count++;
        int defFileLengthToUpload = OneLogImpl.getInstance().getDefFileLengthToUpload();
        int defCountToUpload = OneLogImpl.getInstance().getDefCountToUpload();
        if (this.appender.length() >= defFileLengthToUpload) {
            Logger.d("trigger | log file size exceeded %sB", Integer.valueOf(defFileLengthToUpload));
            startUpload();
        } else if (this.count >= defCountToUpload) {
            Logger.d("trigger | log items count exceeded %s", Integer.valueOf(defCountToUpload));
            startUpload();
        }
    }

    @Override // java.io.Flushable
    public void flush() {
        flush(new ConditionVariable());
    }

    private void flush(ConditionVariable conditionVariable) {
        Message.obtain(obtainHandler(), 1, conditionVariable).sendToTarget();
        conditionVariable.block();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleFlush(ConditionVariable conditionVariable) {
        conditionVariable.open();
        int defFileLengthToUpload = OneLogImpl.getInstance().getDefFileLengthToUpload();
        if (this.appender.length() >= defFileLengthToUpload) {
            Logger.d("trigger | log file size exceeded %sB", Integer.valueOf(defFileLengthToUpload));
            startUpload();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleUploadSilenceTimeout() {
        if (this.count == 0) {
            return;
        }
        Logger.d("trigger | time since last log item exceeded %sms", Long.valueOf(OneLogImpl.getInstance().getDefSilenceMillisToUpload()));
        startUpload();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleUploadMaxTimeout() {
        if (this.count == 0) {
            return;
        }
        Logger.d("trigger | max time since log item passed");
        startUpload();
    }

    private void startUpload() {
        if (this.count == 0) {
            return;
        }
        this.count = 0;
        OneLogImpl.getInstance().startUpload(this.collector);
    }

    protected void grab(File file) throws IOException {
        if (file.length() > 10000000) {
            Files.delete(file);
        }
        this.appender.grab(file);
    }

    public void drop() {
        try {
            this.appender.drop();
        } catch (IOException e) {
            Logger.e(e, "drop failed");
        }
    }

    private class Callback implements Handler.Callback {
        private Callback() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                Worker.this.handleAppend((OneLogItem) message.obj);
                return true;
            }
            if (i == 1) {
                Worker.this.handleFlush((ConditionVariable) message.obj);
                return true;
            }
            if (i == 16) {
                Worker.this.handleUploadSilenceTimeout();
                return true;
            }
            if (i != 17) {
                return false;
            }
            Worker.this.handleUploadMaxTimeout();
            return true;
        }
    }
}

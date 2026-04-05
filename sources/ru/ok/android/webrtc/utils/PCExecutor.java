package ru.ok.android.webrtc.utils;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import ru.ok.android.webrtc.RTCStatistics;
import ru.ok.android.webrtc.StatKeys;

/* JADX INFO: loaded from: classes5.dex */
public final class PCExecutor implements Handler.Callback {
    public static final ExecutorService c;
    public static final ThreadLocal d;
    public final ExecutorService a = c;
    public final RTCStatistics b;

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        c = executorServiceNewSingleThreadExecutor;
        d = new ThreadLocal();
        executorServiceNewSingleThreadExecutor.execute(new Runnable() { // from class: ru.ok.android.webrtc.utils.PCExecutor$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PCExecutor.d.set(PCExecutor.c);
            }
        });
    }

    public PCExecutor(RTCStatistics rTCStatistics) {
        this.b = rTCStatistics;
    }

    public void execute(String str, Runnable runnable) {
        this.a.execute(new i(this, str, runnable));
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        i iVar = (i) message.obj;
        if (iVar.c) {
            return true;
        }
        iVar.d++;
        this.b.log(StatKeys.app_event, "rtc.long.executor.task." + iVar.d, iVar.a);
        if (iVar.d >= 4) {
            return true;
        }
        throw new IllegalStateException("No task duration check thread");
    }

    public boolean isExecuterThread() {
        return d.get() == c;
    }
}

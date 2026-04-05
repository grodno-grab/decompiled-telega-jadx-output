package ru.ok.android.externcalls.sdk.log;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.ext.OneLogger;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: ItemToLogConverter.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface ItemToLogConverter {
    public static final Companion Companion = Companion.$$INSTANCE;

    static ItemToLogConverter create(Context context, boolean z, boolean z2, RTCLog rTCLog) {
        return Companion.create(context, z, z2, rTCLog);
    }

    void log(LogItem logItem);

    /* JADX INFO: compiled from: ItemToLogConverter.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final ItemToLogConverter create(Context context, boolean z, boolean z2, RTCLog log) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(log, "log");
            if (z && z2) {
                try {
                    OneLogger.ensureInitialized();
                    return new OneLogItemLogger(log);
                } catch (Throwable th) {
                    log.reportException("ItemToLogConverter", "Can't initialize OneLogger, fallback to native implementation", th);
                    return new ProductStatItemLogger(context, true, log);
                }
            }
            return new ProductStatItemLogger(context, z2, log);
        }
    }
}

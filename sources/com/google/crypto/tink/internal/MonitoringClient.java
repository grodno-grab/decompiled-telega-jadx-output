package com.google.crypto.tink.internal;

/* JADX INFO: loaded from: classes4.dex */
public interface MonitoringClient {

    public interface Logger {
        void log(int i, long j);

        void logFailure();
    }

    Logger createLogger(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, String str, String str2);
}

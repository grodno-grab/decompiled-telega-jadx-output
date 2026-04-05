package com.google.crypto.tink.internal;

import com.google.crypto.tink.internal.MonitoringClient;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MonitoringUtil {
    public static final MonitoringClient.Logger DO_NOTHING_LOGGER = new DoNothingLogger();

    private static class DoNothingLogger implements MonitoringClient.Logger {
        @Override // com.google.crypto.tink.internal.MonitoringClient.Logger
        public void log(int i, long j) {
        }

        @Override // com.google.crypto.tink.internal.MonitoringClient.Logger
        public void logFailure() {
        }

        private DoNothingLogger() {
        }
    }
}

package ru.dahl.messenger.remoteconfig;

/* JADX INFO: compiled from: RemoteConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface RemoteConfig {
    void fetchAndActivate(long j);

    boolean getBoolean(String str, boolean z);

    double getDouble(String str, double d);

    long getLong(String str, long j);

    String getString(String str, String str2);

    /* JADX INFO: compiled from: RemoteConfig.kt */
    public static final class DefaultImpls {
        public static /* synthetic */ void fetchAndActivate$default(RemoteConfig remoteConfig, long j, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchAndActivate");
            }
            if ((i & 1) != 0) {
                j = 43200;
            }
            remoteConfig.fetchAndActivate(j);
        }

        public static /* synthetic */ boolean getBoolean$default(RemoteConfig remoteConfig, String str, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getBoolean");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            return remoteConfig.getBoolean(str, z);
        }

        public static /* synthetic */ String getString$default(RemoteConfig remoteConfig, String str, String str2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getString");
            }
            if ((i & 2) != 0) {
                str2 = "";
            }
            return remoteConfig.getString(str, str2);
        }

        public static /* synthetic */ long getLong$default(RemoteConfig remoteConfig, String str, long j, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLong");
            }
            if ((i & 2) != 0) {
                j = 0;
            }
            return remoteConfig.getLong(str, j);
        }

        public static /* synthetic */ double getDouble$default(RemoteConfig remoteConfig, String str, double d, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDouble");
            }
            if ((i & 2) != 0) {
                d = 0.0d;
            }
            return remoteConfig.getDouble(str, d);
        }
    }
}

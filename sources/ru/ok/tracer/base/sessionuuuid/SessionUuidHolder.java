package ru.ok.tracer.base.sessionuuuid;

/* JADX INFO: compiled from: SessionUuidUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
final class SessionUuidHolder {
    public static final SessionUuidHolder INSTANCE = new SessionUuidHolder();
    private static String sessionUuid = SessionUuidUtils.createSessionUuid();

    private SessionUuidHolder() {
    }

    public final String getSessionUuid() {
        return sessionUuid;
    }
}

package ru.dahl.messenger.calls;

import io.github.aakira.napier.Napier;
import ru.ok.android.sdk.api.session.ApiSessionStore;

/* JADX INFO: compiled from: InMemoryApiSessionStore.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class InMemoryApiSessionStore implements ApiSessionStore {
    private ApiSessionStore.SessionInfo sessionInfo;

    @Override // ru.ok.android.sdk.api.session.ApiSessionStore
    public ApiSessionStore.SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // ru.ok.android.sdk.api.session.ApiSessionStore
    public void setSessionInfo(ApiSessionStore.SessionInfo sessionInfo) {
        Napier.d$default(Napier.INSTANCE, "InMemoryApiSessionStore, session info: " + sessionInfo, null, null, 6, null);
    }
}

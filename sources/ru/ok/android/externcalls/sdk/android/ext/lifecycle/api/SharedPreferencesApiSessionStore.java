package ru.ok.android.externcalls.sdk.android.ext.lifecycle.api;

import android.content.SharedPreferences;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.sdk.api.session.ApiSessionStore;

/* JADX INFO: compiled from: SharedPreferencesApiSessionStore.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SharedPreferencesApiSessionStore implements ApiSessionStore {
    private static final Companion Companion = new Companion(null);
    private final SharedPreferences sharedPreferences;

    public SharedPreferencesApiSessionStore(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.sharedPreferences = sharedPreferences;
    }

    @Override // ru.ok.android.sdk.api.session.ApiSessionStore
    public ApiSessionStore.SessionInfo getSessionInfo() {
        return getInfo();
    }

    @Override // ru.ok.android.sdk.api.session.ApiSessionStore
    public void setSessionInfo(ApiSessionStore.SessionInfo sessionInfo) {
        setInfo(sessionInfo);
    }

    private final void setInfo(ApiSessionStore.SessionInfo sessionInfo) {
        if (sessionInfo == null) {
            this.sharedPreferences.edit().remove("session_key").apply();
        } else {
            this.sharedPreferences.edit().putString("session_key", sessionInfo.getSessionKey()).putString("session_secret", sessionInfo.getSessionSecret()).putString("api_endpoint", sessionInfo.getApiEndpoint()).apply();
        }
    }

    private final ApiSessionStore.SessionInfo getInfo() {
        String string = this.sharedPreferences.getString("session_key", null);
        String string2 = this.sharedPreferences.getString("session_secret", null);
        String string3 = this.sharedPreferences.getString("api_endpoint", null);
        if (string == null && string2 == null && string3 == null) {
            return null;
        }
        return new ApiSessionStore.SessionInfo(string, string2, string3);
    }

    /* JADX INFO: compiled from: SharedPreferencesApiSessionStore.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

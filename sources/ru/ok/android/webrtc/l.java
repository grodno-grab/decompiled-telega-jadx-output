package ru.ok.android.webrtc;

import ru.ok.android.webrtc.media_settings.DiffMediaSettingsSender;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements DiffMediaSettingsSender.CallState {
    public final /* synthetic */ Call a;

    public l(Call call) {
        this.a = call;
    }

    @Override // ru.ok.android.webrtc.media_settings.DiffMediaSettingsSender.CallState
    public final boolean isAnswered() {
        return this.a.isAnswered();
    }

    @Override // ru.ok.android.webrtc.media_settings.DiffMediaSettingsSender.CallState
    public final boolean isCaller() {
        return this.a.r;
    }

    @Override // ru.ok.android.webrtc.media_settings.DiffMediaSettingsSender.CallState
    public final boolean isInitializationCompleted() {
        return this.a.C;
    }

    @Override // ru.ok.android.webrtc.media_settings.DiffMediaSettingsSender.CallState
    public final boolean isMeInWaitingRoom() {
        return this.a.y0;
    }
}

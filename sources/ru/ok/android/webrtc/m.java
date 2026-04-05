package ru.ok.android.webrtc;

import ru.ok.android.webrtc.media_settings.DiffMediaSettingsSender;
import ru.ok.android.webrtc.signaling.api.Signaling;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements DiffMediaSettingsSender.SignalingProvider {
    public final /* synthetic */ Call a;

    public m(Call call) {
        this.a = call;
    }

    @Override // ru.ok.android.webrtc.media_settings.DiffMediaSettingsSender.SignalingProvider
    public final Signaling getSignaling() {
        return this.a.k;
    }
}

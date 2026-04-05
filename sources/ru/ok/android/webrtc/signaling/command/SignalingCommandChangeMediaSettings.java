package ru.ok.android.webrtc.signaling.command;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.signaling.api.SignalingProtocol;
import ru.ok.android.webrtc.signaling.media_settings.SignalingMediaSettings;

/* JADX INFO: loaded from: classes5.dex */
public final class SignalingCommandChangeMediaSettings implements SignalingCommand {
    public final SignalingMediaSettings a;
    public final boolean b;
    public final boolean c;

    public SignalingCommandChangeMediaSettings(SignalingMediaSettings settings, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.a = settings;
        this.b = z;
        this.c = z2;
    }

    @Override // ru.ok.android.webrtc.signaling.command.SignalingCommand
    public JSONObject extractParams() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("command", "change-media-settings");
        JSONObject jSONObjectCreateMediaSettingsParams = SignalingProtocol.createMediaSettingsParams(this.a, this.b, this.c);
        Intrinsics.checkNotNullExpressionValue(jSONObjectCreateMediaSettingsParams, "createMediaSettingsParams(...)");
        jSONObject.put("mediaSettings", jSONObjectCreateMediaSettingsParams);
        return jSONObject;
    }
}

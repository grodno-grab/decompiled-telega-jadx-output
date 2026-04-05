package ru.ok.android.webrtc.mediamodifiers;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class MediaModifiers {
    public boolean a;
    public boolean b;

    public void readFromJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.a = jSONObject.optBoolean("denoise");
        this.b = jSONObject.optBoolean("denoiseAnn");
    }
}

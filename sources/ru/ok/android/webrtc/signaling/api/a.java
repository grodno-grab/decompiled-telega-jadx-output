package ru.ok.android.webrtc.signaling.api;

import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.signaling.api.Signaling;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements Signaling.Transport.Listener {
    public final /* synthetic */ Signaling a;

    public a(Signaling signaling) {
        this.a = signaling;
    }

    @Override // ru.ok.android.webrtc.signaling.api.Signaling.Transport.Listener
    public final void onConnected() {
        synchronized (this.a.f) {
            try {
                Signaling signaling = this.a;
                if (signaling.r) {
                    signaling.u = signaling.t;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a.a(true);
    }

    @Override // ru.ok.android.webrtc.signaling.api.Signaling.Transport.Listener
    public final void onDisconnected() {
        Signaling signaling;
        synchronized (this.a.f) {
            signaling = this.a;
            signaling.s = false;
        }
        signaling.a(false);
    }

    @Override // ru.ok.android.webrtc.signaling.api.Signaling.Transport.Listener
    public final void onMessage(JSONObject jSONObject) throws JSONException {
        this.a.c(jSONObject);
    }
}

package ru.ok.android.webrtc.signaling.command;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public interface SignalingCommand {
    JSONObject extractParams();

    default Long getPermittedEnqueueTime() {
        return null;
    }
}

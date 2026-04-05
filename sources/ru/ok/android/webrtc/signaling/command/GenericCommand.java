package ru.ok.android.webrtc.signaling.command;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class GenericCommand implements SignalingCommand {
    public final JSONObject a;

    public GenericCommand(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GenericCommand) && Intrinsics.areEqual(this.a, ((GenericCommand) obj).a);
    }

    @Override // ru.ok.android.webrtc.signaling.command.SignalingCommand
    public JSONObject extractParams() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public final GenericCommand put(String key, String value) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.a.put(key, value);
        return this;
    }

    public String toString() {
        return "GenericCommand(params=" + this.a + ")";
    }

    public final GenericCommand put(String key, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        this.a.put(key, i);
        return this;
    }

    public final GenericCommand put(String key, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        this.a.put(key, z);
        return this;
    }

    public final GenericCommand put(String key, JSONObject value) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.a.put(key, value);
        return this;
    }
}

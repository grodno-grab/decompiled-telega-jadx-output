package ru.ok.android.webrtc.sharedprefs;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public interface PersistentDataSource {
    void delete(String str);

    Serializable get(String str, Class cls);

    void put(String str, Serializable serializable);
}

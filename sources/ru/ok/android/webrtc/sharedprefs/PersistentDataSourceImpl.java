package ru.ok.android.webrtc.sharedprefs;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: loaded from: classes5.dex */
public abstract class PersistentDataSourceImpl implements PersistentDataSource {
    public final RTCLog a;
    public final SharedPreferences b;

    public PersistentDataSourceImpl(RTCLog logger, Context context, String name) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        this.a = logger;
        this.b = context.getSharedPreferences(name, 0);
    }

    public final String a(Serializable serializable) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream.writeObject(serializable);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(objectOutputStream, null);
                    String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                    CloseableKt.closeFinally(byteArrayOutputStream, null);
                    return strEncodeToString;
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            this.a.logException("PersistentDataSourceImpl", "Error during serializing object " + serializable, e);
            return null;
        }
    }

    @Override // ru.ok.android.webrtc.sharedprefs.PersistentDataSource
    public void delete(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.b.edit().remove(key).apply();
    }

    @Override // ru.ok.android.webrtc.sharedprefs.PersistentDataSource
    public Serializable get(String key, Class clazz) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        String string = this.b.getString(key, null);
        if (string != null) {
            return a(string);
        }
        return null;
    }

    @Override // ru.ok.android.webrtc.sharedprefs.PersistentDataSource
    public void put(String key, Serializable value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.b.edit().putString(key, a(value)).apply();
    }

    public final Serializable a(String str) {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64.decode(str, 0));
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    Object object = objectInputStream.readObject();
                    Intrinsics.checkNotNull(object, "null cannot be cast to non-null type T of ru.ok.android.webrtc.sharedprefs.PersistentDataSourceImpl.decodeFromString$lambda$4$lambda$3");
                    Serializable serializable = (Serializable) object;
                    CloseableKt.closeFinally(objectInputStream, null);
                    CloseableKt.closeFinally(byteArrayInputStream, null);
                    return serializable;
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            this.a.logException("PersistentDataSourceImpl", "Error during deserializing string " + str, e);
            return null;
        }
    }
}

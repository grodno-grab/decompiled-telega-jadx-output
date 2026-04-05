package ru.ok.android.api.json;

import java.io.Closeable;
import java.io.Flushable;
import java.io.Reader;

/* JADX INFO: loaded from: classes5.dex */
public interface JsonWriter extends Flushable, Closeable {
    void beginArray();

    void beginObject();

    void close();

    void comment(String str);

    void comment(String str, Object... objArr);

    void endArray();

    void endObject();

    void jsonValue(Reader reader);

    JsonWriter name(String str);

    void nullValue();

    void nullableValue(String str);

    void value(double d);

    void value(int i);

    void value(long j);

    void value(Number number);

    void value(String str);

    void value(boolean z);
}

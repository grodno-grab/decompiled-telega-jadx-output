package retrofit2;

import okhttp3.Request;

/* JADX INFO: loaded from: classes5.dex */
public interface Call<T> extends Cloneable {
    void cancel();

    /* JADX INFO: renamed from: clone */
    Call mo18014clone();

    void enqueue(Callback callback);

    Response execute();

    boolean isCanceled();

    Request request();
}

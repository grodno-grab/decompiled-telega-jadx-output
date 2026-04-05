package ru.ok.android.sdk.api;

/* JADX INFO: compiled from: OkApiInterceptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface OkApiInterceptor {

    /* JADX INFO: compiled from: OkApiInterceptor.kt */
    public interface Chain {
        OkApiResponse proceed(OkApiRequest okApiRequest);

        OkApiRequest request();
    }

    OkApiResponse intercept(Chain chain);
}

package tech.kwik.flupke.core;

/* JADX INFO: loaded from: classes5.dex */
public class HttpError extends Exception {
    private Integer statusCode;

    public HttpError(String str, int i) {
        super(str + " (" + i + ")");
        this.statusCode = Integer.valueOf(i);
    }

    public HttpError(String str) {
        super(str);
    }
}

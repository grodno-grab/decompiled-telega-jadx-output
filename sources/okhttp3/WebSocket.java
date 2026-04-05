package okhttp3;

/* JADX INFO: compiled from: WebSocket.kt */
/* JADX INFO: loaded from: classes4.dex */
public interface WebSocket {
    boolean close(int i, String str);

    Request request();

    boolean send(String str);
}

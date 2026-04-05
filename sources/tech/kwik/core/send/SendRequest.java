package tech.kwik.core.send;

import java.util.function.Consumer;
import tech.kwik.core.frame.QuicFrame;

/* JADX INFO: loaded from: classes5.dex */
public interface SendRequest {
    int getEstimatedSize();

    QuicFrame getFrame(int i);

    Consumer getLostCallback();
}

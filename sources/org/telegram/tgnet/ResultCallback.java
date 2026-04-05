package org.telegram.tgnet;

import org.telegram.tgnet.TLRPC;

/* JADX INFO: loaded from: classes3.dex */
public interface ResultCallback {
    void onComplete(Object obj);

    default void onError(Throwable th) {
    }

    default void onError(TLRPC.TL_error tL_error) {
    }
}

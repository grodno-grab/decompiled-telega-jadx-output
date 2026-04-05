package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class UnregisterListenerMethod {
    private final ListenerHolder.ListenerKey zaa;

    protected UnregisterListenerMethod(ListenerHolder.ListenerKey listenerKey) {
        this.zaa = listenerKey;
    }

    public ListenerHolder.ListenerKey getListenerKey() {
        return this.zaa;
    }

    protected abstract void unregisterListener(Api.AnyClient anyClient, TaskCompletionSource taskCompletionSource);
}

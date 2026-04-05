package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.5.0 */
/* JADX INFO: loaded from: classes.dex */
public interface LifecycleFragment {
    void addCallback(String str, LifecycleCallback lifecycleCallback);

    LifecycleCallback getCallbackOrNull(String str, Class cls);

    Activity getLifecycleActivity();

    void startActivityForResult(Intent intent, int i);
}

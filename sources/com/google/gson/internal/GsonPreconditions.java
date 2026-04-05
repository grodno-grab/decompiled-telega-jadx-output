package com.google.gson.internal;

/* JADX INFO: loaded from: classes4.dex */
public abstract class GsonPreconditions {
    public static void checkArgument(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }
}

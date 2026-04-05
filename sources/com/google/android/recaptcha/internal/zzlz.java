package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzlz extends IllegalArgumentException {
    zzlz(int i, int i2) {
        super("Unpaired surrogate at index " + i + " of " + i2);
    }
}

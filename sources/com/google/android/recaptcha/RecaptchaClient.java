package com.google.android.recaptcha;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface RecaptchaClient {
    /* JADX INFO: renamed from: execute-0E7RQCE, reason: not valid java name */
    Object mo710execute0E7RQCE(RecaptchaAction recaptchaAction, long j, Continuation<? super Result> continuation);

    /* JADX INFO: renamed from: execute-gIAlu-s, reason: not valid java name */
    Object mo711executegIAlus(RecaptchaAction recaptchaAction, Continuation<? super Result> continuation);
}

package com.google.android.play.core.review;

import android.app.Activity;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.2 */
/* JADX INFO: loaded from: classes4.dex */
public interface ReviewManager {
    Task launchReviewFlow(Activity activity, ReviewInfo reviewInfo);

    Task requestReviewFlow();
}

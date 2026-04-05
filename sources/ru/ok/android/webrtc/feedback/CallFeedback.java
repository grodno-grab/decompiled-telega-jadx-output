package ru.ok.android.webrtc.feedback;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class CallFeedback {
    public final int a;
    public final String b;
    public final List c;

    public CallFeedback(int i, String feedbackId, List participantIds) {
        Intrinsics.checkNotNullParameter(feedbackId, "feedbackId");
        Intrinsics.checkNotNullParameter(participantIds, "participantIds");
        this.a = i;
        this.b = feedbackId;
        this.c = participantIds;
    }

    public final String getFeedbackId() {
        return this.b;
    }

    public final List getParticipantIds() {
        return this.c;
    }
}

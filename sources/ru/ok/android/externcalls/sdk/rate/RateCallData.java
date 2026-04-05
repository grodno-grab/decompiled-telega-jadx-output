package ru.ok.android.externcalls.sdk.rate;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RateCallData.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class RateCallData {
    private final int maxRateForQuestion;
    private final List questions;

    public RateCallData(int i, List questions) {
        Intrinsics.checkNotNullParameter(questions, "questions");
        this.maxRateForQuestion = i;
        this.questions = questions;
    }
}

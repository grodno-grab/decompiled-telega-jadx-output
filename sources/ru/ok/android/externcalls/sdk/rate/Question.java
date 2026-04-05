package ru.ok.android.externcalls.sdk.rate;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Question.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class Question {
    private final int index;
    private final String title;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Question)) {
            return false;
        }
        Question question = (Question) obj;
        return this.index == question.index && Intrinsics.areEqual(this.title, question.title);
    }

    public int hashCode() {
        return (Integer.hashCode(this.index) * 31) + this.title.hashCode();
    }

    public String toString() {
        return "Question(index=" + this.index + ", title=" + this.title + ")";
    }

    public Question(int i, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.index = i;
        this.title = title;
    }
}

package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewObject.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ReviewObject {

    @SerializedName("comment")
    private final String comment;

    @SerializedName("rating")
    private final int rating;

    public static /* synthetic */ ReviewObject copy$default(ReviewObject reviewObject, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = reviewObject.rating;
        }
        if ((i2 & 2) != 0) {
            str = reviewObject.comment;
        }
        return reviewObject.copy(i, str);
    }

    public final int component1() {
        return this.rating;
    }

    public final String component2() {
        return this.comment;
    }

    public final ReviewObject copy(int i, String comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        return new ReviewObject(i, comment);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReviewObject)) {
            return false;
        }
        ReviewObject reviewObject = (ReviewObject) obj;
        return this.rating == reviewObject.rating && Intrinsics.areEqual(this.comment, reviewObject.comment);
    }

    public int hashCode() {
        return (Integer.hashCode(this.rating) * 31) + this.comment.hashCode();
    }

    public String toString() {
        return "ReviewObject(rating=" + this.rating + ", comment=" + this.comment + ")";
    }

    public ReviewObject(int i, String comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.rating = i;
        this.comment = comment;
    }

    public final int getRating() {
        return this.rating;
    }

    public final String getComment() {
        return this.comment;
    }
}

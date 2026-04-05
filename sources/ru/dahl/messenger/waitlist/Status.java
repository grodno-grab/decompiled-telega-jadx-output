package ru.dahl.messenger.waitlist;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
public final class Status {

    @SerializedName("waitlist")
    private final boolean waitlist;

    public Status() {
        this(false, 1, null);
    }

    public static /* synthetic */ Status copy$default(Status status, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = status.waitlist;
        }
        return status.copy(z);
    }

    public final boolean component1() {
        return this.waitlist;
    }

    public final Status copy(boolean z) {
        return new Status(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Status) && this.waitlist == ((Status) obj).waitlist;
    }

    public final boolean getWaitlist() {
        return this.waitlist;
    }

    public int hashCode() {
        return Boolean.hashCode(this.waitlist);
    }

    public String toString() {
        return "Status(waitlist=" + this.waitlist + ")";
    }

    public Status(boolean z) {
        this.waitlist = z;
    }

    public /* synthetic */ Status(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }
}

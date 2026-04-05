package ru.dahl.messenger.dc;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DCConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DcOptions {

    @SerializedName("transports")
    private final List<String> transports;

    @SerializedName("use_pfs")
    private final Boolean usePfs;

    /* JADX WARN: Multi-variable type inference failed */
    public DcOptions() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DcOptions copy$default(DcOptions dcOptions, Boolean bool, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = dcOptions.usePfs;
        }
        if ((i & 2) != 0) {
            list = dcOptions.transports;
        }
        return dcOptions.copy(bool, list);
    }

    public final Boolean component1() {
        return this.usePfs;
    }

    public final List<String> component2() {
        return this.transports;
    }

    public final DcOptions copy(Boolean bool, List<String> list) {
        return new DcOptions(bool, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DcOptions)) {
            return false;
        }
        DcOptions dcOptions = (DcOptions) obj;
        return Intrinsics.areEqual(this.usePfs, dcOptions.usePfs) && Intrinsics.areEqual(this.transports, dcOptions.transports);
    }

    public int hashCode() {
        Boolean bool = this.usePfs;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<String> list = this.transports;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "DcOptions(usePfs=" + this.usePfs + ", transports=" + this.transports + ")";
    }

    public DcOptions(Boolean bool, List<String> list) {
        this.usePfs = bool;
        this.transports = list;
    }

    public /* synthetic */ DcOptions(Boolean bool, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : list);
    }

    public final Boolean getUsePfs() {
        return this.usePfs;
    }

    public final List<String> getTransports() {
        return this.transports;
    }
}

package ru.dahl.messenger.dc;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DCConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DcConfig {

    @SerializedName("dcs")
    private final List<Datacenter> datacenters;

    @SerializedName("options")
    private final DcOptions options;

    @SerializedName("dc_version")
    private final int version;

    public DcConfig() {
        this(0, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DcConfig copy$default(DcConfig dcConfig, int i, List list, DcOptions dcOptions, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = dcConfig.version;
        }
        if ((i2 & 2) != 0) {
            list = dcConfig.datacenters;
        }
        if ((i2 & 4) != 0) {
            dcOptions = dcConfig.options;
        }
        return dcConfig.copy(i, list, dcOptions);
    }

    public final int component1() {
        return this.version;
    }

    public final List<Datacenter> component2() {
        return this.datacenters;
    }

    public final DcOptions component3() {
        return this.options;
    }

    public final DcConfig copy(int i, List<Datacenter> datacenters, DcOptions dcOptions) {
        Intrinsics.checkNotNullParameter(datacenters, "datacenters");
        return new DcConfig(i, datacenters, dcOptions);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DcConfig)) {
            return false;
        }
        DcConfig dcConfig = (DcConfig) obj;
        return this.version == dcConfig.version && Intrinsics.areEqual(this.datacenters, dcConfig.datacenters) && Intrinsics.areEqual(this.options, dcConfig.options);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.version) * 31) + this.datacenters.hashCode()) * 31;
        DcOptions dcOptions = this.options;
        return iHashCode + (dcOptions == null ? 0 : dcOptions.hashCode());
    }

    public String toString() {
        return "DcConfig(version=" + this.version + ", datacenters=" + this.datacenters + ", options=" + this.options + ")";
    }

    public DcConfig(int i, List<Datacenter> datacenters, DcOptions dcOptions) {
        Intrinsics.checkNotNullParameter(datacenters, "datacenters");
        this.version = i;
        this.datacenters = datacenters;
        this.options = dcOptions;
    }

    public final int getVersion() {
        return this.version;
    }

    public /* synthetic */ DcConfig(int i, List list, DcOptions dcOptions, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 1 : i, (i2 & 2) != 0 ? CollectionsKt.emptyList() : list, (i2 & 4) != 0 ? null : dcOptions);
    }

    public final List<Datacenter> getDatacenters() {
        return this.datacenters;
    }

    public final DcOptions getOptions() {
        return this.options;
    }
}

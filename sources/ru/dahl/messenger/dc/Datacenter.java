package ru.dahl.messenger.dc;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DCConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class Datacenter {

    @SerializedName("addresses")
    private final List<DCAddress> addresses;

    @SerializedName("id")
    private final int id;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Datacenter copy$default(Datacenter datacenter, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = datacenter.id;
        }
        if ((i2 & 2) != 0) {
            list = datacenter.addresses;
        }
        return datacenter.copy(i, list);
    }

    public final int component1() {
        return this.id;
    }

    public final List<DCAddress> component2() {
        return this.addresses;
    }

    public final Datacenter copy(int i, List<DCAddress> addresses) {
        Intrinsics.checkNotNullParameter(addresses, "addresses");
        return new Datacenter(i, addresses);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Datacenter)) {
            return false;
        }
        Datacenter datacenter = (Datacenter) obj;
        return this.id == datacenter.id && Intrinsics.areEqual(this.addresses, datacenter.addresses);
    }

    public int hashCode() {
        return (Integer.hashCode(this.id) * 31) + this.addresses.hashCode();
    }

    public String toString() {
        return "Datacenter(id=" + this.id + ", addresses=" + this.addresses + ")";
    }

    public Datacenter(int i, List<DCAddress> addresses) {
        Intrinsics.checkNotNullParameter(addresses, "addresses");
        this.id = i;
        this.addresses = addresses;
    }

    public final int getId() {
        return this.id;
    }

    public final List<DCAddress> getAddresses() {
        return this.addresses;
    }
}

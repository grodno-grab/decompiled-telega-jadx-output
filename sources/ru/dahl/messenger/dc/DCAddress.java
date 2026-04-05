package ru.dahl.messenger.dc;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DCConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DCAddress {

    @SerializedName("host")
    private final String host;

    @SerializedName("port")
    private final int port;

    public static /* synthetic */ DCAddress copy$default(DCAddress dCAddress, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dCAddress.host;
        }
        if ((i2 & 2) != 0) {
            i = dCAddress.port;
        }
        return dCAddress.copy(str, i);
    }

    public final String component1() {
        return this.host;
    }

    public final int component2() {
        return this.port;
    }

    public final DCAddress copy(String host, int i) {
        Intrinsics.checkNotNullParameter(host, "host");
        return new DCAddress(host, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DCAddress)) {
            return false;
        }
        DCAddress dCAddress = (DCAddress) obj;
        return Intrinsics.areEqual(this.host, dCAddress.host) && this.port == dCAddress.port;
    }

    public int hashCode() {
        return (this.host.hashCode() * 31) + Integer.hashCode(this.port);
    }

    public String toString() {
        return "DCAddress(host=" + this.host + ", port=" + this.port + ")";
    }

    public DCAddress(String host, int i) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.host = host;
        this.port = i;
    }

    public final String getHost() {
        return this.host;
    }

    public final int getPort() {
        return this.port;
    }
}

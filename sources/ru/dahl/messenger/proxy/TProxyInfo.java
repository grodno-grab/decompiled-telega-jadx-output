package ru.dahl.messenger.proxy;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TProxyInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TProxyInfo {
    private final String address;
    private boolean available;
    private long availableCheckTime;
    private boolean checking;
    private long ping;
    private final int port;
    private long proxyCheckPingId;
    private final String secret;

    public final String component1() {
        return this.address;
    }

    public final int component2() {
        return this.port;
    }

    public final String component3() {
        return this.secret;
    }

    public final long component4() {
        return this.proxyCheckPingId;
    }

    public final long component5() {
        return this.ping;
    }

    public final boolean component6() {
        return this.checking;
    }

    public final boolean component7() {
        return this.available;
    }

    public final long component8() {
        return this.availableCheckTime;
    }

    public final TProxyInfo copy(String address, int i, String secret, long j, long j2, boolean z, boolean z2, long j3) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(secret, "secret");
        return new TProxyInfo(address, i, secret, j, j2, z, z2, j3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TProxyInfo)) {
            return false;
        }
        TProxyInfo tProxyInfo = (TProxyInfo) obj;
        return Intrinsics.areEqual(this.address, tProxyInfo.address) && this.port == tProxyInfo.port && Intrinsics.areEqual(this.secret, tProxyInfo.secret) && this.proxyCheckPingId == tProxyInfo.proxyCheckPingId && this.ping == tProxyInfo.ping && this.checking == tProxyInfo.checking && this.available == tProxyInfo.available && this.availableCheckTime == tProxyInfo.availableCheckTime;
    }

    public int hashCode() {
        return (((((((((((((this.address.hashCode() * 31) + Integer.hashCode(this.port)) * 31) + this.secret.hashCode()) * 31) + Long.hashCode(this.proxyCheckPingId)) * 31) + Long.hashCode(this.ping)) * 31) + Boolean.hashCode(this.checking)) * 31) + Boolean.hashCode(this.available)) * 31) + Long.hashCode(this.availableCheckTime);
    }

    public String toString() {
        return "TProxyInfo(address=" + this.address + ", port=" + this.port + ", secret=" + this.secret + ", proxyCheckPingId=" + this.proxyCheckPingId + ", ping=" + this.ping + ", checking=" + this.checking + ", available=" + this.available + ", availableCheckTime=" + this.availableCheckTime + ")";
    }

    public TProxyInfo(String address, int i, String secret, long j, long j2, boolean z, boolean z2, long j3) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(secret, "secret");
        this.address = address;
        this.port = i;
        this.secret = secret;
        this.proxyCheckPingId = j;
        this.ping = j2;
        this.checking = z;
        this.available = z2;
        this.availableCheckTime = j3;
    }

    public /* synthetic */ TProxyInfo(String str, int i, String str2, long j, long j2, boolean z, boolean z2, long j3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, (i2 & 8) != 0 ? 0L : j, (i2 & 16) != 0 ? 0L : j2, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? false : z2, (i2 & 128) != 0 ? 0L : j3);
    }

    public final String getAddress() {
        return this.address;
    }

    public final int getPort() {
        return this.port;
    }

    public final String getSecret() {
        return this.secret;
    }

    public final long getProxyCheckPingId() {
        return this.proxyCheckPingId;
    }

    public final void setProxyCheckPingId(long j) {
        this.proxyCheckPingId = j;
    }

    public final long getPing() {
        return this.ping;
    }

    public final void setPing(long j) {
        this.ping = j;
    }

    public final boolean getChecking() {
        return this.checking;
    }

    public final void setChecking(boolean z) {
        this.checking = z;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final void setAvailable(boolean z) {
        this.available = z;
    }

    public final long getAvailableCheckTime() {
        return this.availableCheckTime;
    }

    public final void setAvailableCheckTime(long j) {
        this.availableCheckTime = j;
    }

    public final boolean isTheSame(TProxyInfo tProxyInfo) {
        return tProxyInfo != null && Intrinsics.areEqual(this.address, tProxyInfo.address) && this.port == tProxyInfo.port;
    }
}

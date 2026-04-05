package ru.dahl.messenger.proxy;

import kotlin.KotlinVersion;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TURNCreds.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TURNCreds {
    private final String ipv6;
    private final String password;
    private final int port;
    private final String server;
    private final boolean stun;
    private final boolean tcp;
    private final boolean turn;
    private final String username;

    public TURNCreds() {
        this(null, null, 0, null, null, false, false, false, KotlinVersion.MAX_COMPONENT_VALUE, null);
    }

    public final String component1() {
        return this.server;
    }

    public final String component2() {
        return this.ipv6;
    }

    public final int component3() {
        return this.port;
    }

    public final String component4() {
        return this.username;
    }

    public final String component5() {
        return this.password;
    }

    public final boolean component6() {
        return this.turn;
    }

    public final boolean component7() {
        return this.stun;
    }

    public final boolean component8() {
        return this.tcp;
    }

    public final TURNCreds copy(String server, String ipv6, int i, String username, String password, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(server, "server");
        Intrinsics.checkNotNullParameter(ipv6, "ipv6");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        return new TURNCreds(server, ipv6, i, username, password, z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TURNCreds)) {
            return false;
        }
        TURNCreds tURNCreds = (TURNCreds) obj;
        return Intrinsics.areEqual(this.server, tURNCreds.server) && Intrinsics.areEqual(this.ipv6, tURNCreds.ipv6) && this.port == tURNCreds.port && Intrinsics.areEqual(this.username, tURNCreds.username) && Intrinsics.areEqual(this.password, tURNCreds.password) && this.turn == tURNCreds.turn && this.stun == tURNCreds.stun && this.tcp == tURNCreds.tcp;
    }

    public int hashCode() {
        return (((((((((((((this.server.hashCode() * 31) + this.ipv6.hashCode()) * 31) + Integer.hashCode(this.port)) * 31) + this.username.hashCode()) * 31) + this.password.hashCode()) * 31) + Boolean.hashCode(this.turn)) * 31) + Boolean.hashCode(this.stun)) * 31) + Boolean.hashCode(this.tcp);
    }

    public String toString() {
        return "TURNCreds(server=" + this.server + ", ipv6=" + this.ipv6 + ", port=" + this.port + ", username=" + this.username + ", password=" + this.password + ", turn=" + this.turn + ", stun=" + this.stun + ", tcp=" + this.tcp + ")";
    }

    public TURNCreds(String server, String ipv6, int i, String username, String password, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(server, "server");
        Intrinsics.checkNotNullParameter(ipv6, "ipv6");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        this.server = server;
        this.ipv6 = ipv6;
        this.port = i;
        this.username = username;
        this.password = password;
        this.turn = z;
        this.stun = z2;
        this.tcp = z3;
    }

    public /* synthetic */ TURNCreds(String str, String str2, int i, String str3, String str4, boolean z, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? "" : str3, (i2 & 16) == 0 ? str4 : "", (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? false : z2, (i2 & 128) == 0 ? z3 : false);
    }

    public final String getServer() {
        return this.server;
    }

    public final String getIpv6() {
        return this.ipv6;
    }

    public final int getPort() {
        return this.port;
    }

    public final String getUsername() {
        return this.username;
    }

    public final String getPassword() {
        return this.password;
    }

    public final boolean getTurn() {
        return this.turn;
    }

    public final boolean getStun() {
        return this.stun;
    }

    public final boolean getTcp() {
        return this.tcp;
    }
}

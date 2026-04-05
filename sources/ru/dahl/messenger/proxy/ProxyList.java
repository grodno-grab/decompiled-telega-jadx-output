package ru.dahl.messenger.proxy;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProxyList.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ProxyList {

    @SerializedName("proxies")
    private final List<String> proxies;

    /* JADX WARN: Multi-variable type inference failed */
    public ProxyList() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProxyList copy$default(ProxyList proxyList, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = proxyList.proxies;
        }
        return proxyList.copy(list);
    }

    public final List<String> component1() {
        return this.proxies;
    }

    public final ProxyList copy(List<String> proxies) {
        Intrinsics.checkNotNullParameter(proxies, "proxies");
        return new ProxyList(proxies);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ProxyList) && Intrinsics.areEqual(this.proxies, ((ProxyList) obj).proxies);
    }

    public int hashCode() {
        return this.proxies.hashCode();
    }

    public String toString() {
        return "ProxyList(proxies=" + this.proxies + ")";
    }

    public ProxyList(List<String> proxies) {
        Intrinsics.checkNotNullParameter(proxies, "proxies");
        this.proxies = proxies;
    }

    public final List<String> getProxies() {
        return this.proxies;
    }

    public /* synthetic */ ProxyList(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
    }
}

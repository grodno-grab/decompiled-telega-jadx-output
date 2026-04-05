package ru.dahl.messenger.bridge;

import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.SharedConfig;
import ru.dahl.messenger.proxy.TProxyInfo;

/* JADX INFO: compiled from: ProxyBridge.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ProxyBridgeKt {
    public static final SharedConfig.ProxyInfo toProxyInfo(TProxyInfo tProxyInfo) {
        Intrinsics.checkNotNullParameter(tProxyInfo, "<this>");
        SharedConfig.ProxyInfo proxyInfo = new SharedConfig.ProxyInfo(tProxyInfo.getAddress(), tProxyInfo.getPort(), null, null, tProxyInfo.getSecret());
        proxyInfo.ping = tProxyInfo.getPing();
        proxyInfo.available = tProxyInfo.getAvailable();
        proxyInfo.proxyCheckPingId = tProxyInfo.getProxyCheckPingId();
        proxyInfo.availableCheckTime = tProxyInfo.getAvailableCheckTime();
        proxyInfo.checking = tProxyInfo.getChecking();
        return proxyInfo;
    }

    public static final TProxyInfo toTProxyInfo(SharedConfig.ProxyInfo proxyInfo) {
        Intrinsics.checkNotNullParameter(proxyInfo, "<this>");
        String address = proxyInfo.address;
        Intrinsics.checkNotNullExpressionValue(address, "address");
        int i = proxyInfo.port;
        String secret = proxyInfo.secret;
        Intrinsics.checkNotNullExpressionValue(secret, "secret");
        TProxyInfo tProxyInfo = new TProxyInfo(address, i, secret, 0L, 0L, false, false, 0L, 248, null);
        tProxyInfo.setPing(proxyInfo.ping);
        tProxyInfo.setAvailable(proxyInfo.available);
        tProxyInfo.setProxyCheckPingId(proxyInfo.proxyCheckPingId);
        tProxyInfo.setAvailableCheckTime(proxyInfo.availableCheckTime);
        tProxyInfo.setChecking(proxyInfo.checking);
        return tProxyInfo;
    }
}

package ru.ok.android.webrtc.stat.call.methods.call_stat;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import io.appmetrica.analytics.coreutils.internal.services.telephony.CellularNetworkTypeExtractor;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: loaded from: classes5.dex */
public final class NetworkInfoStatistics {
    public final ConnectivityManager a;
    public final RTCLog b;

    public NetworkInfoStatistics(ConnectivityManager connectivityManager, RTCLog logger) {
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = connectivityManager;
        this.b = logger;
    }

    public final void addStats(EventItemsMap map) {
        String strA;
        Intrinsics.checkNotNullParameter(map, "map");
        try {
            strA = a();
        } catch (Throwable th) {
            this.b.reportException("NetworkInfoStatistics", "Can't get network state", new IllegalStateException("get.network.state.error", th));
            strA = CellularNetworkTypeExtractor.UNKNOWN_NETWORK_TYPE_VALUE;
        }
        map.set("network_type", strA);
    }

    public final String a() {
        NetworkCapabilities networkCapabilities;
        Network activeNetwork = this.a.getActiveNetwork();
        return (activeNetwork == null || (networkCapabilities = this.a.getNetworkCapabilities(activeNetwork)) == null) ? CellularNetworkTypeExtractor.UNKNOWN_NETWORK_TYPE_VALUE : networkCapabilities.hasTransport(4) ? "vpn" : networkCapabilities.hasTransport(1) ? "wifi" : networkCapabilities.hasTransport(0) ? "cellular" : CellularNetworkTypeExtractor.UNKNOWN_NETWORK_TYPE_VALUE;
    }
}

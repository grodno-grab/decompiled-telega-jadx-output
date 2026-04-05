package ru.ok.android.webrtc.stat.rtc;

import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class CandidatePair {
    public final boolean activeConnection;
    public final String channelId;
    public final String localAddress;
    public final String localAddressWithPort;
    public final String localCandidateType;
    public final String name;
    public final String remoteAddress;
    public final String remoteAddressWithPort;
    public final String remoteCandidateType;
    public final String rtt;
    public final String transport;
    public final HashMap unknown = new HashMap();

    public CandidatePair(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z) {
        this.name = str;
        this.localCandidateType = str2;
        this.localAddressWithPort = str3;
        this.localAddress = str4;
        this.remoteCandidateType = str5;
        this.remoteAddressWithPort = str6;
        this.remoteAddress = str7;
        this.rtt = str8;
        this.transport = str9;
        this.channelId = str10;
        this.activeConnection = z;
    }

    public String toString() {
        return "CandidatePair{name='" + this.name + "', localCandidateType='" + this.localCandidateType + "', localAddress='" + this.localAddressWithPort + "', remoteCandidateType='" + this.remoteCandidateType + "', remoteAddress='" + this.remoteAddressWithPort + "', rtt='" + this.rtt + "', transport='" + this.transport + "', channelId='" + this.channelId + "', activeConnection=" + this.activeConnection + ", unknown=" + this.unknown + '}';
    }
}

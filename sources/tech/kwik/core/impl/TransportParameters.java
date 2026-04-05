package tech.kwik.core.impl;

import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.util.List;
import tech.kwik.core.util.Bytes;

/* JADX INFO: loaded from: classes5.dex */
public class TransportParameters {
    private int ackDelayExponent;
    private int activeConnectionIdLimit;
    private boolean disableMigration;
    private long initialMaxData;
    private long initialMaxStreamDataBidiLocal;
    private long initialMaxStreamDataBidiRemote;
    private long initialMaxStreamDataUni;
    private long initialMaxStreamsBidi;
    private long initialMaxStreamsUni;
    private byte[] initialSourceConnectionId;
    private int maxAckDelay;
    private long maxDatagramFrameSize;
    private long maxIdleTimeout;
    private int maxUdpPayloadSize;
    private byte[] originalDestinationConnectionId;
    private PreferredAddress preferredAddress;
    private byte[] retrySourceConnectionId;
    private byte[] statelessResetToken;
    private VersionInformation versionInformation;

    public TransportParameters() {
        setDefaults();
        this.maxUdpPayloadSize = 1500;
    }

    private void setDefaults() {
        this.maxUdpPayloadSize = 65527;
        this.ackDelayExponent = 3;
        this.maxAckDelay = 25;
        this.activeConnectionIdLimit = 2;
        this.maxDatagramFrameSize = 0L;
    }

    public byte[] getOriginalDestinationConnectionId() {
        return this.originalDestinationConnectionId;
    }

    public void setOriginalDestinationConnectionId(byte[] bArr) {
        this.originalDestinationConnectionId = bArr;
    }

    public void setAckDelayExponent(int i) {
        this.ackDelayExponent = i;
    }

    public int getAckDelayExponent() {
        return this.ackDelayExponent;
    }

    public PreferredAddress getPreferredAddress() {
        return this.preferredAddress;
    }

    public void setPreferredAddress(PreferredAddress preferredAddress) {
        this.preferredAddress = preferredAddress;
    }

    public long getMaxIdleTimeout() {
        return this.maxIdleTimeout;
    }

    public void setMaxIdleTimeout(long j) {
        this.maxIdleTimeout = j;
    }

    public long getInitialMaxData() {
        return this.initialMaxData;
    }

    public void setInitialMaxData(long j) {
        this.initialMaxData = j;
    }

    public long getInitialMaxStreamDataBidiLocal() {
        return this.initialMaxStreamDataBidiLocal;
    }

    public void setInitialMaxStreamDataBidiLocal(long j) {
        this.initialMaxStreamDataBidiLocal = j;
    }

    public long getInitialMaxStreamDataBidiRemote() {
        return this.initialMaxStreamDataBidiRemote;
    }

    public void setInitialMaxStreamDataBidiRemote(long j) {
        this.initialMaxStreamDataBidiRemote = j;
    }

    public long getInitialMaxStreamDataUni() {
        return this.initialMaxStreamDataUni;
    }

    public void setInitialMaxStreamDataUni(long j) {
        this.initialMaxStreamDataUni = j;
    }

    public long getInitialMaxStreamsBidi() {
        return this.initialMaxStreamsBidi;
    }

    public void setInitialMaxStreamsBidi(long j) {
        this.initialMaxStreamsBidi = j;
    }

    public long getInitialMaxStreamsUni() {
        return this.initialMaxStreamsUni;
    }

    public void setInitialMaxStreamsUni(long j) {
        this.initialMaxStreamsUni = j;
    }

    public void setMaxAckDelay(int i) {
        this.maxAckDelay = i;
    }

    public int getMaxAckDelay() {
        return this.maxAckDelay;
    }

    public int getActiveConnectionIdLimit() {
        return this.activeConnectionIdLimit;
    }

    public void setActiveConnectionIdLimit(int i) {
        this.activeConnectionIdLimit = i;
    }

    public void setDisableMigration(boolean z) {
        this.disableMigration = z;
    }

    public boolean getDisableMigration() {
        return this.disableMigration;
    }

    public byte[] getInitialSourceConnectionId() {
        return this.initialSourceConnectionId;
    }

    public void setInitialSourceConnectionId(byte[] bArr) {
        this.initialSourceConnectionId = bArr;
    }

    public byte[] getRetrySourceConnectionId() {
        return this.retrySourceConnectionId;
    }

    public void setRetrySourceConnectionId(byte[] bArr) {
        this.retrySourceConnectionId = bArr;
    }

    public int getMaxUdpPayloadSize() {
        return this.maxUdpPayloadSize;
    }

    public void setMaxUdpPayloadSize(int i) {
        this.maxUdpPayloadSize = i;
    }

    public byte[] getStatelessResetToken() {
        return this.statelessResetToken;
    }

    public void setStatelessResetToken(byte[] bArr) {
        this.statelessResetToken = bArr;
    }

    public String toString() {
        return "\n- original destination connection id\t" + formatCid(this.originalDestinationConnectionId) + "\n- max idle timeout\t" + (this.maxIdleTimeout / 1000) + "\n- max udp payload size\t" + this.maxUdpPayloadSize + "\n- initial max data\t\t\t" + this.initialMaxData + "\n- initial max stream data bidi local\t" + this.initialMaxStreamDataBidiLocal + "\n- initial max stream data bidi remote\t" + this.initialMaxStreamDataBidiRemote + "\n- initial max stream data uni\t\t" + this.initialMaxStreamDataUni + "\n- initial max streams bidi\t\t" + this.initialMaxStreamsBidi + "\n- initial max streams uni\t\t" + this.initialMaxStreamsUni + "\n- ack delay exponent\t\t\t" + this.ackDelayExponent + "\n- max ack delay\t\t\t\t" + this.maxAckDelay + "\n- disable migration\t\t\t" + this.disableMigration + "\n- active connection id limit\t\t" + this.activeConnectionIdLimit + "\n- initial source connection id\t\t" + formatCid(this.initialSourceConnectionId) + "\n- retry source connection id\t\t" + formatCid(this.retrySourceConnectionId) + "\n- max datagram frame size\t\t" + this.maxDatagramFrameSize;
    }

    private String formatCid(byte[] bArr) {
        if (bArr != null) {
            return Bytes.bytesToHex(bArr);
        }
        return "null";
    }

    public VersionInformation getVersionInformation() {
        return this.versionInformation;
    }

    public void setVersionInformation(VersionInformation versionInformation) {
        this.versionInformation = versionInformation;
    }

    public long getMaxDatagramFrameSize() {
        return this.maxDatagramFrameSize;
    }

    public void setMaxDatagramFrameSize(long j) {
        this.maxDatagramFrameSize = j;
    }

    public static class PreferredAddress {
        byte[] connectionId;
        InetAddress ip4;
        int ip4Port;
        InetAddress ip6;
        int ip6Port;
        byte[] statelessResetToken;

        public InetAddress getIp4() {
            return this.ip4;
        }

        public void setIp4(InetAddress inetAddress) {
            this.ip4 = inetAddress;
        }

        public void setIp4Port(int i) {
            this.ip4Port = i;
        }

        public InetAddress getIp6() {
            return this.ip6;
        }

        public void setIp6(InetAddress inetAddress) {
            this.ip6 = inetAddress;
        }

        public void setIp6Port(int i) {
            this.ip6Port = i;
        }

        public byte[] getConnectionId() {
            return this.connectionId;
        }

        public void setConnectionId(ByteBuffer byteBuffer, int i) {
            byte[] bArr = new byte[i];
            this.connectionId = bArr;
            byteBuffer.get(bArr);
        }

        public void setStatelessResetToken(ByteBuffer byteBuffer, int i) {
            byte[] bArr = new byte[i];
            this.statelessResetToken = bArr;
            byteBuffer.get(bArr);
        }
    }

    public static class VersionInformation {
        private final Version chosenVersion;
        private final List otherVersions;

        public VersionInformation(Version version, List list) {
            this.chosenVersion = version;
            this.otherVersions = list;
        }

        public Version getChosenVersion() {
            return this.chosenVersion;
        }

        public List getOtherVersions() {
            return this.otherVersions;
        }

        public String toString() {
            return String.format("%s|%s", this.chosenVersion, this.otherVersions);
        }
    }
}

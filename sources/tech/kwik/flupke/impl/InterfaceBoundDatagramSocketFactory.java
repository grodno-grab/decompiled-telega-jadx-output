package tech.kwik.flupke.impl;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import tech.kwik.core.DatagramSocketFactory;

/* JADX INFO: loaded from: classes5.dex */
public class InterfaceBoundDatagramSocketFactory implements DatagramSocketFactory {
    private final InetAddress localAddress;

    public InterfaceBoundDatagramSocketFactory(InetAddress inetAddress) {
        this.localAddress = inetAddress;
    }

    private DatagramSocket bindToLocalAddress(InetAddress inetAddress) {
        return new DatagramSocket(new InetSocketAddress(inetAddress, 0));
    }

    @Override // tech.kwik.core.DatagramSocketFactory
    public DatagramSocket createSocket(InetAddress inetAddress) {
        return bindToLocalAddress(this.localAddress);
    }
}

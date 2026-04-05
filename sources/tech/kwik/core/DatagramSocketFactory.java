package tech.kwik.core;

import java.net.DatagramSocket;
import java.net.InetAddress;

/* JADX INFO: loaded from: classes5.dex */
public interface DatagramSocketFactory {
    DatagramSocket createSocket(InetAddress inetAddress);
}

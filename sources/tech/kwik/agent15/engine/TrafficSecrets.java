package tech.kwik.agent15.engine;

/* JADX INFO: loaded from: classes5.dex */
public interface TrafficSecrets {
    byte[] getClientApplicationTrafficSecret();

    byte[] getClientEarlyTrafficSecret();

    byte[] getClientHandshakeTrafficSecret();

    byte[] getServerApplicationTrafficSecret();

    byte[] getServerHandshakeTrafficSecret();
}

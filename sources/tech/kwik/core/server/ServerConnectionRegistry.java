package tech.kwik.core.server;

/* JADX INFO: loaded from: classes5.dex */
public interface ServerConnectionRegistry {
    void deregisterConnectionId(byte[] bArr);

    void registerAdditionalConnectionId(byte[] bArr, byte[] bArr2);
}

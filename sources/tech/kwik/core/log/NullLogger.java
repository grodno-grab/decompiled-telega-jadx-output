package tech.kwik.core.log;

import j$.time.Instant;
import java.nio.ByteBuffer;
import java.util.List;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class NullLogger implements Logger {
    @Override // tech.kwik.core.log.Logger
    public void cc(String str) {
    }

    @Override // tech.kwik.core.log.Logger
    public void debug(String str) {
    }

    @Override // tech.kwik.core.log.Logger
    public void debug(String str, Exception exc) {
    }

    @Override // tech.kwik.core.log.Logger
    public void debug(String str, byte[] bArr) {
    }

    @Override // tech.kwik.core.log.Logger
    public void decrypted(String str) {
    }

    @Override // tech.kwik.core.log.Logger
    public void decrypted(String str, byte[] bArr) {
    }

    @Override // tech.kwik.core.log.Logger
    public void encrypted(String str, byte[] bArr) {
    }

    @Override // tech.kwik.core.log.Logger
    public void error(String str) {
    }

    @Override // tech.kwik.core.log.Logger
    public void error(String str, Throwable th) {
    }

    @Override // tech.kwik.core.log.Logger
    public void info(String str) {
    }

    @Override // tech.kwik.core.log.Logger
    public boolean logRecovery() {
        return false;
    }

    @Override // tech.kwik.core.log.Logger
    public void raw(String str, ByteBuffer byteBuffer, int i, int i2) {
    }

    @Override // tech.kwik.core.log.Logger
    public void raw(String str, byte[] bArr) {
    }

    @Override // tech.kwik.core.log.Logger
    public void received(Instant instant, int i, QuicPacket quicPacket) {
    }

    @Override // tech.kwik.core.log.Logger
    public void receivedPacketInfo(String str) {
    }

    @Override // tech.kwik.core.log.Logger
    public void recovery(String str) {
    }

    @Override // tech.kwik.core.log.Logger
    public void recovery(String str, Instant instant) {
    }

    @Override // tech.kwik.core.log.Logger
    public void secret(String str, byte[] bArr) {
    }

    @Override // tech.kwik.core.log.Logger
    public void sent(Instant instant, List list) {
    }

    @Override // tech.kwik.core.log.Logger
    public void sentPacketInfo(String str) {
    }

    @Override // tech.kwik.core.log.Logger
    public void stream(String str) {
    }

    @Override // tech.kwik.core.log.Logger
    public void warn(String str) {
    }

    @Override // tech.kwik.core.log.Logger
    public QLog getQLog() {
        return new NullQLog();
    }
}

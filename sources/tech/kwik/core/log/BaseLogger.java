package tech.kwik.core.log;

import j$.time.Duration;
import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.format.DateTimeFormatter;
import java.nio.ByteBuffer;
import java.util.List;
import tech.kwik.agent15.engine.impl.TlsEngineImpl$$ExternalSyntheticBackport2;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseLogger implements Logger {
    private volatile boolean logStream;
    private Instant start;
    private volatile boolean logDebug = false;
    private volatile boolean logRawBytes = false;
    private volatile boolean logDecrypted = false;
    private volatile boolean logSecrets = false;
    private volatile boolean logPackets = false;
    private volatile boolean logInfo = false;
    private volatile boolean logWarning = false;
    private volatile boolean logStats = false;
    private volatile boolean logRecovery = false;
    private volatile boolean logCongestionControl = false;
    private volatile boolean logFlowControl = false;
    private volatile boolean useRelativeTime = false;
    private volatile DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("mm:ss.SSS");

    @Override // tech.kwik.core.log.Logger
    public void encrypted(String str, byte[] bArr) {
    }

    protected abstract void log(String str);

    protected abstract void log(String str, Throwable th);

    protected abstract void logWithHexDump(String str, ByteBuffer byteBuffer, int i, int i2);

    protected abstract void logWithHexDump(String str, byte[] bArr, int i);

    public void logDebug(boolean z) {
        this.logDebug = z;
    }

    public void logRaw(boolean z) {
        this.logRawBytes = z;
    }

    @Override // tech.kwik.core.log.Logger
    public boolean logRecovery() {
        return this.logRecovery;
    }

    public void logFlowControl(boolean z) {
        this.logFlowControl = z;
    }

    @Override // tech.kwik.core.log.Logger
    public void debug(String str) {
        if (this.logDebug) {
            log(str);
        }
    }

    @Override // tech.kwik.core.log.Logger
    public void debug(String str, Exception exc) {
        if (this.logDebug) {
            log(str, exc);
        }
    }

    @Override // tech.kwik.core.log.Logger
    public void debug(String str, byte[] bArr) {
        if (this.logDebug) {
            log(str + " (" + bArr.length + "): " + byteToHex(bArr));
        }
    }

    @Override // tech.kwik.core.log.Logger
    public void warn(String str) {
        if (this.logWarning) {
            log(formatTime() + " " + str);
        }
    }

    @Override // tech.kwik.core.log.Logger
    public void info(String str) {
        if (this.logInfo) {
            log(formatTime() + " " + str);
        }
    }

    @Override // tech.kwik.core.log.Logger
    public void received(Instant instant, int i, QuicPacket quicPacket) {
        if (this.logPackets) {
            log(formatTime(instant) + " <- (" + i + ") " + quicPacket);
        }
    }

    @Override // tech.kwik.core.log.Logger
    public void receivedPacketInfo(String str) {
        if (this.logPackets) {
            log(TlsEngineImpl$$ExternalSyntheticBackport2.m(" ", formatTime(Instant.now()).length()) + " -< " + str);
        }
    }

    @Override // tech.kwik.core.log.Logger
    public void sentPacketInfo(String str) {
        if (this.logPackets) {
            log(TlsEngineImpl$$ExternalSyntheticBackport2.m(" ", formatTime(Instant.now()).length()) + " >- " + str);
        }
    }

    @Override // tech.kwik.core.log.Logger
    public void sent(Instant instant, List list) {
        synchronized (this) {
            try {
                if (this.useRelativeTime && this.start == null) {
                    this.start = instant;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.logPackets) {
            if (list.size() == 1) {
                log(formatTime(instant) + " -> " + list.get(0));
                return;
            }
            log(formatTime(instant) + " -> " + list);
        }
    }

    @Override // tech.kwik.core.log.Logger
    public void secret(String str, byte[] bArr) {
        if (this.logSecrets) {
            log(str + ": " + byteToHex(bArr));
        }
    }

    @Override // tech.kwik.core.log.Logger
    public void raw(String str, byte[] bArr) {
        if (this.logRawBytes) {
            logWithHexDump(str + " (" + bArr.length + "): ", bArr, bArr.length);
        }
    }

    @Override // tech.kwik.core.log.Logger
    public void raw(String str, ByteBuffer byteBuffer, int i, int i2) {
        if (this.logRawBytes) {
            logWithHexDump(str + " (" + i2 + "): ", byteBuffer, i, i2);
        }
    }

    @Override // tech.kwik.core.log.Logger
    public void decrypted(String str, byte[] bArr) {
        if (this.logDecrypted) {
            logWithHexDump(str + " (" + bArr.length + "): ", bArr, bArr.length);
        }
    }

    @Override // tech.kwik.core.log.Logger
    public void decrypted(String str) {
        if (this.logDecrypted) {
            log(str);
        }
    }

    @Override // tech.kwik.core.log.Logger
    public void error(String str) {
        log(formatTime() + " Error: " + str);
    }

    @Override // tech.kwik.core.log.Logger
    public void error(String str, Throwable th) {
        log(formatTime() + " Error: " + str + ": " + th, th);
    }

    @Override // tech.kwik.core.log.Logger
    public void recovery(String str) {
        if (this.logRecovery) {
            log(formatTime() + " " + str);
        }
    }

    @Override // tech.kwik.core.log.Logger
    public void recovery(String str, Instant instant) {
        if (this.logRecovery) {
            log(String.format(str, formatTime(instant)));
        }
    }

    @Override // tech.kwik.core.log.Logger
    public void cc(String str) {
        if (this.logCongestionControl) {
            log(formatTime(Instant.now()) + " " + str);
        }
    }

    @Override // tech.kwik.core.log.Logger
    public void stream(String str) {
        if (this.logStream) {
            log(formatTime(Instant.now()) + " " + str);
        }
    }

    protected String byteToHex(byte[] bArr) {
        String str = "";
        for (byte b : bArr) {
            str = str + String.format("%02x ", Byte.valueOf(b));
        }
        return str;
    }

    protected String formatTime() {
        return formatTime(Instant.now());
    }

    protected String formatTime(Instant instant) {
        if (this.useRelativeTime) {
            if (this.start == null) {
                this.start = instant;
            }
            return String.format("%.3f", Double.valueOf(Duration.between(this.start, instant).toNanos() / 1.0E9d));
        }
        return this.timeFormatter.format(LocalDateTime.from(instant.atZone(ZoneId.systemDefault())));
    }

    @Override // tech.kwik.core.log.Logger
    public QLog getQLog() {
        return new NullQLog();
    }
}

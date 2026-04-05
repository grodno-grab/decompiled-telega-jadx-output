package tech.kwik.agent15.handshake;

import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import org.msgpack.core.MessagePack;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.alert.DecodeErrorException;
import tech.kwik.agent15.alert.IllegalParameterAlert;
import tech.kwik.agent15.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class ServerHello extends HandshakeMessage {
    static byte[] HelloRetryRequest_SHA256 = {MessagePack.Code.UINT64, 33, -83, 116, -27, -102, 97, 17, -66, 29, -116, 2, 30, 101, -72, -111, MessagePack.Code.FALSE, -94, 17, 22, 122, ByteSourceJsonBootstrapper.UTF8_BOM_2, -116, 94, 7, -98, 9, -30, MessagePack.Code.EXT16, -88, 51, -100};
    private static SecureRandom secureRandom = new SecureRandom();
    private TlsConstants.CipherSuite cipherSuite;
    private List extensions = Collections.emptyList();
    private byte[] random;
    private byte[] raw;

    @Override // tech.kwik.agent15.handshake.HandshakeMessage
    public TlsConstants.HandshakeType getType() {
        return TlsConstants.HandshakeType.server_hello;
    }

    public ServerHello parse(ByteBuffer byteBuffer, int i) throws DecodeErrorException, IllegalParameterAlert {
        if (byteBuffer.remaining() < 44) {
            throw new DecodeErrorException("Message too short");
        }
        byteBuffer.getInt();
        byte b = byteBuffer.get();
        byte b2 = byteBuffer.get();
        if (b != 3 || b2 != 3) {
            throw new IllegalParameterAlert("Invalid version number (should be 0x0303)");
        }
        byte[] bArr = new byte[32];
        this.random = bArr;
        byteBuffer.get(bArr);
        if (Arrays.equals(this.random, HelloRetryRequest_SHA256)) {
            Logger.debug("HelloRetryRequest!");
        }
        int i2 = byteBuffer.get() & 255;
        if (i2 > 32) {
            throw new DecodeErrorException("session id length exceeds 32");
        }
        byteBuffer.get(new byte[i2]);
        final short s = byteBuffer.getShort();
        Arrays.stream(TlsConstants.CipherSuite.values()).filter(new Predicate() { // from class: tech.kwik.agent15.handshake.ServerHello$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ServerHello.lambda$parse$2(s, (TlsConstants.CipherSuite) obj);
            }
        }).findFirst().ifPresent(new Consumer() { // from class: tech.kwik.agent15.handshake.ServerHello$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$parse$3((TlsConstants.CipherSuite) obj);
            }
        });
        if (byteBuffer.get() != 0) {
            throw new DecodeErrorException("Legacy compression method must have the value 0");
        }
        this.extensions = HandshakeMessage.parseExtensions(byteBuffer, TlsConstants.HandshakeType.server_hello);
        this.raw = new byte[i];
        byteBuffer.get(this.raw);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$parse$2(int i, TlsConstants.CipherSuite cipherSuite) {
        return cipherSuite.value == i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$parse$3(TlsConstants.CipherSuite cipherSuite) {
        this.cipherSuite = cipherSuite;
    }

    @Override // tech.kwik.agent15.handshake.HandshakeMessage
    public byte[] getBytes() {
        return this.raw;
    }

    public TlsConstants.CipherSuite getCipherSuite() {
        return this.cipherSuite;
    }

    public List getExtensions() {
        return this.extensions;
    }
}

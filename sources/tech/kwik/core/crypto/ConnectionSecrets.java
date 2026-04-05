package tech.kwik.core.crypto;

import at.favre.lib.hkdf.HKDF;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import org.msgpack.core.MessagePack;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.engine.TrafficSecrets;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.impl.Role;
import tech.kwik.core.impl.Version;
import tech.kwik.core.impl.VersionHolder;
import tech.kwik.core.log.Logger;
import tech.kwik.core.util.Bytes;

/* JADX INFO: loaded from: classes5.dex */
public class ConnectionSecrets {
    public static final byte[] STATIC_SALT_DRAFT_29 = {-81, ByteSourceJsonBootstrapper.UTF8_BOM_3, -20, 40, -103, -109, MessagePack.Code.INT32, 76, -98, -105, -122, -15, -100, 97, 17, MessagePack.Code.NEGFIXINT_PREFIX, 67, MessagePack.Code.FIXARRAY_PREFIX, -88, -103};
    public static final byte[] STATIC_SALT_V1 = {56, 118, 44, -9, -11, 89, 52, -77, 77, 23, -102, -26, -92, MessagePack.Code.EXT16, 12, -83, MessagePack.Code.UINT8, ByteSourceJsonBootstrapper.UTF8_BOM_2, 127, 10};
    public static final byte[] STATIC_SALT_V2 = {13, -19, -29, MessagePack.Code.MAP16, -9, 0, -90, MessagePack.Code.STR32, -127, -109, -127, -66, 110, 38, -99, MessagePack.Code.FLOAT64, -7, -67, 46, MessagePack.Code.STR8};
    private byte[] clientRandom;
    private Logger log;
    private byte[] originalDestinationConnectionId;
    private final Role ownRole;
    private final VersionHolder quicVersion;
    private TlsConstants.CipherSuite selectedCipherSuite;
    private Path wiresharkSecretsFile;
    private boolean writeSecretsToFile;
    private Aead[] clientSecrets = new Aead[EncryptionLevel.values().length];
    private Aead[] serverSecrets = new Aead[EncryptionLevel.values().length];
    private boolean[] discarded = new boolean[EncryptionLevel.values().length];

    public ConnectionSecrets(VersionHolder versionHolder, Role role, Path path, Logger logger) {
        this.quicVersion = versionHolder;
        this.ownRole = role;
        this.log = logger;
        if (path != null) {
            this.wiresharkSecretsFile = path;
            try {
                Files.deleteIfExists(path);
                Files.createFile(this.wiresharkSecretsFile, new FileAttribute[0]);
                this.writeSecretsToFile = true;
            } catch (IOException e) {
                logger.error("Initializing (creating/truncating) secrets file '" + this.wiresharkSecretsFile + "' failed", e);
            }
        }
    }

    public synchronized void computeInitialKeys(byte[] bArr) {
        this.originalDestinationConnectionId = bArr;
        Version version = this.quicVersion.getVersion();
        byte[] bArrComputeInitialSecret = computeInitialSecret(version);
        this.log.secret("Initial secret", bArrComputeInitialSecret);
        Aead[] aeadArr = this.clientSecrets;
        EncryptionLevel encryptionLevel = EncryptionLevel.Initial;
        aeadArr[encryptionLevel.ordinal()] = new Aes128Gcm(version, bArrComputeInitialSecret, Role.Client, this.log);
        this.serverSecrets[encryptionLevel.ordinal()] = new Aes128Gcm(version, bArrComputeInitialSecret, Role.Server, this.log);
    }

    private byte[] computeInitialSecret(Version version) {
        return HKDF.fromHmacSha256().extract(version.isV1() ? STATIC_SALT_V1 : version.isV2() ? STATIC_SALT_V2 : STATIC_SALT_DRAFT_29, this.originalDestinationConnectionId);
    }

    public void recomputeInitialKeys() {
        computeInitialKeys(this.originalDestinationConnectionId);
    }

    public synchronized void computeEarlySecrets(TrafficSecrets trafficSecrets, TlsConstants.CipherSuite cipherSuite, Version version) {
        EncryptionLevel encryptionLevel = EncryptionLevel.ZeroRTT;
        createKeys(encryptionLevel, cipherSuite, version);
        this.clientSecrets[encryptionLevel.ordinal()].computeKeys(trafficSecrets.getClientEarlyTrafficSecret());
    }

    private void createKeys(EncryptionLevel encryptionLevel, TlsConstants.CipherSuite cipherSuite, Version version) {
        Aead chaCha20;
        Aead chaCha202;
        if (cipherSuite == TlsConstants.CipherSuite.TLS_AES_128_GCM_SHA256) {
            chaCha20 = new Aes128Gcm(version, Role.Client, this.log);
            chaCha202 = new Aes128Gcm(version, Role.Server, this.log);
        } else if (cipherSuite == TlsConstants.CipherSuite.TLS_AES_256_GCM_SHA384) {
            chaCha20 = new Aes256Gcm(version, Role.Client, this.log);
            chaCha202 = new Aes256Gcm(version, Role.Server, this.log);
        } else if (cipherSuite == TlsConstants.CipherSuite.TLS_CHACHA20_POLY1305_SHA256) {
            chaCha20 = new ChaCha20(version, Role.Client, this.log);
            chaCha202 = new ChaCha20(version, Role.Server, this.log);
        } else {
            throw new IllegalStateException("unsupported cipher suite " + cipherSuite);
        }
        this.clientSecrets[encryptionLevel.ordinal()] = chaCha20;
        if (encryptionLevel != EncryptionLevel.ZeroRTT) {
            this.serverSecrets[encryptionLevel.ordinal()] = chaCha202;
        }
        chaCha20.setPeerAead(chaCha202);
        chaCha202.setPeerAead(chaCha20);
    }

    public synchronized void computeHandshakeSecrets(TrafficSecrets trafficSecrets, TlsConstants.CipherSuite cipherSuite) {
        this.selectedCipherSuite = cipherSuite;
        EncryptionLevel encryptionLevel = EncryptionLevel.Handshake;
        createKeys(encryptionLevel, cipherSuite, this.quicVersion.getVersion());
        byte[] clientHandshakeTrafficSecret = trafficSecrets.getClientHandshakeTrafficSecret();
        this.log.secret("ClientHandshakeTrafficSecret: ", clientHandshakeTrafficSecret);
        this.clientSecrets[encryptionLevel.ordinal()].computeKeys(clientHandshakeTrafficSecret);
        byte[] serverHandshakeTrafficSecret = trafficSecrets.getServerHandshakeTrafficSecret();
        this.log.secret("ServerHandshakeTrafficSecret: ", serverHandshakeTrafficSecret);
        this.serverSecrets[encryptionLevel.ordinal()].computeKeys(serverHandshakeTrafficSecret);
        if (this.writeSecretsToFile) {
            appendToFile("HANDSHAKE_TRAFFIC_SECRET", encryptionLevel);
        }
    }

    public synchronized void computeApplicationSecrets(TrafficSecrets trafficSecrets) {
        EncryptionLevel encryptionLevel = EncryptionLevel.App;
        createKeys(encryptionLevel, this.selectedCipherSuite, this.quicVersion.getVersion());
        byte[] clientApplicationTrafficSecret = trafficSecrets.getClientApplicationTrafficSecret();
        this.log.secret("ClientApplicationTrafficSecret: ", clientApplicationTrafficSecret);
        this.clientSecrets[encryptionLevel.ordinal()].computeKeys(clientApplicationTrafficSecret);
        byte[] serverApplicationTrafficSecret = trafficSecrets.getServerApplicationTrafficSecret();
        this.log.secret("ServerApplicationTrafficSecret: ", serverApplicationTrafficSecret);
        this.serverSecrets[encryptionLevel.ordinal()].computeKeys(serverApplicationTrafficSecret);
        if (this.writeSecretsToFile) {
            appendToFile("TRAFFIC_SECRET_0", encryptionLevel);
        }
    }

    private void appendToFile(String str, EncryptionLevel encryptionLevel) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("CLIENT_" + str + " " + Bytes.bytesToHex(this.clientRandom) + " " + Bytes.bytesToHex(this.clientSecrets[encryptionLevel.ordinal()].getTrafficSecret()));
        arrayList.add("SERVER_" + str + " " + Bytes.bytesToHex(this.clientRandom) + " " + Bytes.bytesToHex(this.serverSecrets[encryptionLevel.ordinal()].getTrafficSecret()));
        try {
            Files.write(this.wiresharkSecretsFile, (Iterable<? extends CharSequence>) arrayList, StandardOpenOption.APPEND);
        } catch (IOException e) {
            this.log.error("Writing secrets to file '" + this.wiresharkSecretsFile + "' failed", e);
            this.writeSecretsToFile = false;
        }
    }

    public void setClientRandom(byte[] bArr) {
        this.clientRandom = bArr;
    }

    public synchronized Aead getPeerAead(EncryptionLevel encryptionLevel) {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return checkNotNull(this.ownRole == Role.Client ? this.serverSecrets[encryptionLevel.ordinal()] : this.clientSecrets[encryptionLevel.ordinal()], encryptionLevel);
    }

    public synchronized Aead getOwnAead(EncryptionLevel encryptionLevel) {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return checkNotNull(this.ownRole == Role.Client ? this.clientSecrets[encryptionLevel.ordinal()] : this.serverSecrets[encryptionLevel.ordinal()], encryptionLevel);
    }

    private Aead checkNotNull(Aead aead, EncryptionLevel encryptionLevel) throws MissingKeysException {
        if (aead != null) {
            return aead;
        }
        throw new MissingKeysException(encryptionLevel, this.discarded[encryptionLevel.ordinal()]);
    }

    public void discardKeys(EncryptionLevel encryptionLevel) {
        this.discarded[encryptionLevel.ordinal()] = true;
        this.clientSecrets[encryptionLevel.ordinal()] = null;
        this.serverSecrets[encryptionLevel.ordinal()] = null;
    }
}

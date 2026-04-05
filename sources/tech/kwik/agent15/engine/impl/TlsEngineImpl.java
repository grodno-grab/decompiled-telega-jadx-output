package tech.kwik.agent15.engine.impl;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.alert.HandshakeFailureAlert;
import tech.kwik.agent15.alert.InternalErrorAlert;
import tech.kwik.agent15.engine.TlsEngine;
import tech.kwik.agent15.env.AlgorithmMapping;
import tech.kwik.agent15.env.PlatformMapping;
import tech.kwik.agent15.extension.Extension;
import tech.kwik.agent15.extension.UnknownExtension;

/* JADX INFO: loaded from: classes5.dex */
public abstract class TlsEngineImpl implements TlsEngine {
    protected AlgorithmMapping algorithmMapping = PlatformMapping.algorithmMapping();
    protected PrivateKey privateKey;
    protected PublicKey publicKey;
    protected TlsState state;

    /* JADX INFO: renamed from: tech.kwik.agent15.engine.impl.TlsEngineImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$tech$kwik$agent15$TlsConstants$CipherSuite;

        static {
            int[] iArr = new int[TlsConstants.CipherSuite.values().length];
            $SwitchMap$tech$kwik$agent15$TlsConstants$CipherSuite = iArr;
            try {
                iArr[TlsConstants.CipherSuite.TLS_AES_128_GCM_SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$tech$kwik$agent15$TlsConstants$CipherSuite[TlsConstants.CipherSuite.TLS_AES_256_GCM_SHA384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$tech$kwik$agent15$TlsConstants$CipherSuite[TlsConstants.CipherSuite.TLS_CHACHA20_POLY1305_SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$tech$kwik$agent15$TlsConstants$CipherSuite[TlsConstants.CipherSuite.TLS_AES_128_CCM_SHA256.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$tech$kwik$agent15$TlsConstants$CipherSuite[TlsConstants.CipherSuite.TLS_AES_128_CCM_8_SHA256.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static int hashLength(TlsConstants.CipherSuite cipherSuite) {
        int i = AnonymousClass1.$SwitchMap$tech$kwik$agent15$TlsConstants$CipherSuite[cipherSuite.ordinal()];
        if (i == 1) {
            return 32;
        }
        if (i == 2) {
            return 48;
        }
        if (i == 3 || i == 4 || i == 5) {
            return 32;
        }
        throw new RuntimeException();
    }

    public static int keyLength(TlsConstants.CipherSuite cipherSuite) {
        int i = AnonymousClass1.$SwitchMap$tech$kwik$agent15$TlsConstants$CipherSuite[cipherSuite.ordinal()];
        if (i == 1) {
            return 16;
        }
        if (i == 2 || i == 3) {
            return 32;
        }
        if (i == 4 || i == 5) {
            return 16;
        }
        throw new RuntimeException();
    }

    protected void generateKeys(TlsConstants.NamedGroup namedGroup) {
        KeyPairGenerator keyPairGenerator;
        try {
            if (namedGroup == TlsConstants.NamedGroup.secp256r1 || namedGroup == TlsConstants.NamedGroup.secp384r1 || namedGroup == TlsConstants.NamedGroup.secp521r1) {
                keyPairGenerator = KeyPairGenerator.getInstance("EC");
                keyPairGenerator.initialize(new ECGenParameterSpec(namedGroup.toString()));
            } else {
                if (namedGroup != TlsConstants.NamedGroup.x25519 && namedGroup != TlsConstants.NamedGroup.x448) {
                    throw new RuntimeException("unsupported group " + namedGroup);
                }
                keyPairGenerator = KeyPairGenerator.getInstance("XDH");
                TlsEngineImpl$$ExternalSyntheticApiModelOutline1.m();
                keyPairGenerator.initialize(TlsEngineImpl$$ExternalSyntheticApiModelOutline0.m(namedGroup.toString().toUpperCase()));
            }
            KeyPair keyPairGenKeyPair = keyPairGenerator.genKeyPair();
            this.privateKey = keyPairGenKeyPair.getPrivate();
            this.publicKey = keyPairGenKeyPair.getPublic();
        } catch (InvalidAlgorithmParameterException unused) {
            throw new RuntimeException();
        } catch (NoSuchAlgorithmException unused2) {
            throw new RuntimeException("missing key pair generator algorithm EC");
        }
    }

    protected byte[] computeSignature(byte[] bArr, PrivateKey privateKey, TlsConstants.SignatureScheme signatureScheme, boolean z) throws InternalErrorAlert, HandshakeFailureAlert {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            String strM = TlsEngineImpl$$ExternalSyntheticBackport2.m(" ", 64);
            Charset charset = StandardCharsets.US_ASCII;
            byteArrayOutputStream.write(strM.getBytes(charset));
            byteArrayOutputStream.write(("TLS 1.3, " + (z ? "client" : "server") + " CertificateVerify").getBytes(charset));
            byteArrayOutputStream.write(0);
            byteArrayOutputStream.write(bArr);
            try {
                Signature signatureAlgorithm = getSignatureAlgorithm(signatureScheme);
                signatureAlgorithm.initSign(privateKey);
                signatureAlgorithm.update(byteArrayOutputStream.toByteArray());
                return signatureAlgorithm.sign();
            } catch (InvalidKeyException unused) {
                throw new InternalErrorAlert("invalid private key");
            } catch (SignatureException unused2) {
                throw new RuntimeException();
            }
        } catch (IOException unused3) {
            throw new RuntimeException();
        }
    }

    protected byte[] computeFinishedVerifyData(byte[] bArr, byte[] bArr2) {
        short hashLength = this.state.getHashLength();
        byte[] bArrHkdfExpandLabel = this.state.hkdfExpandLabel(bArr2, "finished", "", hashLength);
        String str = "HmacSHA" + (hashLength * 8);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArrHkdfExpandLabel, str);
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(secretKeySpec);
            mac.update(bArr);
            return mac.doFinal();
        } catch (InvalidKeyException unused) {
            throw new RuntimeException();
        } catch (NoSuchAlgorithmException unused2) {
            throw new RuntimeException("Missing " + str + " support");
        }
    }

    protected Signature getSignatureAlgorithm(TlsConstants.SignatureScheme signatureScheme) throws HandshakeFailureAlert {
        Signature signature = null;
        if (signatureScheme.equals(TlsConstants.SignatureScheme.rsa_pss_rsae_sha256)) {
            try {
                signature = Signature.getInstance(this.algorithmMapping.get("RSASSA-PSS", 256));
                signature.setParameter(new PSSParameterSpec("SHA-256", "MGF1", new MGF1ParameterSpec("SHA-256"), 32, 1));
                return signature;
            } catch (InvalidAlgorithmParameterException e) {
                throw new RuntimeException(e);
            } catch (NoSuchAlgorithmException unused) {
                noRsaSsaPssSupport();
                return signature;
            }
        }
        if (signatureScheme.equals(TlsConstants.SignatureScheme.rsa_pss_rsae_sha384)) {
            try {
                signature = Signature.getInstance(this.algorithmMapping.get("RSASSA-PSS", 384));
                signature.setParameter(new PSSParameterSpec("SHA-384", "MGF1", new MGF1ParameterSpec("SHA-384"), 48, 1));
                return signature;
            } catch (InvalidAlgorithmParameterException e2) {
                throw new RuntimeException(e2);
            } catch (NoSuchAlgorithmException unused2) {
                noRsaSsaPssSupport();
                return signature;
            }
        }
        if (signatureScheme.equals(TlsConstants.SignatureScheme.rsa_pss_rsae_sha512)) {
            try {
                signature = Signature.getInstance(this.algorithmMapping.get("RSASSA-PSS", 512));
                signature.setParameter(new PSSParameterSpec("SHA-512", "MGF1", new MGF1ParameterSpec("SHA-512"), 64, 1));
                return signature;
            } catch (InvalidAlgorithmParameterException e3) {
                throw new RuntimeException(e3);
            } catch (NoSuchAlgorithmException unused3) {
                noRsaSsaPssSupport();
                return signature;
            }
        }
        if (signatureScheme.equals(TlsConstants.SignatureScheme.ecdsa_secp256r1_sha256)) {
            try {
                return Signature.getInstance("SHA256withECDSA");
            } catch (NoSuchAlgorithmException unused4) {
                throw new RuntimeException("Missing SHA256withECDSA support");
            }
        }
        if (signatureScheme.equals(TlsConstants.SignatureScheme.ecdsa_secp384r1_sha384)) {
            try {
                return Signature.getInstance("SHA384withECDSA");
            } catch (NoSuchAlgorithmException unused5) {
                throw new RuntimeException("Missing SHA384withECDSA support");
            }
        }
        if (signatureScheme.equals(TlsConstants.SignatureScheme.ecdsa_secp521r1_sha512)) {
            try {
                return Signature.getInstance("SHA512withECDSA");
            } catch (NoSuchAlgorithmException unused6) {
                throw new RuntimeException("Missing SHA512withECDSA support");
            }
        }
        throw new HandshakeFailureAlert("Signature algorithm not supported " + signatureScheme);
    }

    private static void noRsaSsaPssSupport() {
        String str = "Missing RSASSA-PSS support";
        if (System.getProperty("java.vendor") != null && System.getProperty("java.vendor").contains("Android")) {
            str = "Missing RSASSA-PSS support. Did you set PlatformMapping.usePlatformMapping(PlatformMapping.Platform.Android)?";
        }
        throw new RuntimeException(str);
    }

    @Override // tech.kwik.agent15.engine.TrafficSecrets
    public byte[] getClientEarlyTrafficSecret() {
        TlsState tlsState = this.state;
        if (tlsState != null) {
            return tlsState.getClientEarlyTrafficSecret();
        }
        throw new IllegalStateException("Traffic secret not yet available");
    }

    @Override // tech.kwik.agent15.engine.TrafficSecrets
    public byte[] getClientHandshakeTrafficSecret() {
        TlsState tlsState = this.state;
        if (tlsState != null) {
            return tlsState.getClientHandshakeTrafficSecret();
        }
        throw new IllegalStateException("Traffic secret not yet available");
    }

    @Override // tech.kwik.agent15.engine.TrafficSecrets
    public byte[] getServerHandshakeTrafficSecret() {
        TlsState tlsState = this.state;
        if (tlsState != null) {
            return tlsState.getServerHandshakeTrafficSecret();
        }
        throw new IllegalStateException("Traffic secret not yet available");
    }

    @Override // tech.kwik.agent15.engine.TrafficSecrets
    public byte[] getClientApplicationTrafficSecret() {
        TlsState tlsState = this.state;
        if (tlsState != null) {
            return tlsState.getClientApplicationTrafficSecret();
        }
        throw new IllegalStateException("Traffic secret not yet available");
    }

    @Override // tech.kwik.agent15.engine.TrafficSecrets
    public byte[] getServerApplicationTrafficSecret() {
        TlsState tlsState = this.state;
        if (tlsState != null) {
            return tlsState.getServerApplicationTrafficSecret();
        }
        throw new IllegalStateException("Traffic secret not yet available");
    }

    protected boolean recognizedExtension(Extension extension) {
        return !(extension instanceof UnknownExtension);
    }
}

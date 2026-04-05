package tech.kwik.agent15.engine.impl;

import androidx.core.graphics.TypefaceCompat$$ExternalSyntheticBackport2;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import tech.kwik.agent15.NewSessionTicket;
import tech.kwik.agent15.ProtectionKeysType;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.alert.BadCertificateAlert;
import tech.kwik.agent15.alert.CertificateUnknownAlert;
import tech.kwik.agent15.alert.DecryptErrorAlert;
import tech.kwik.agent15.alert.HandshakeFailureAlert;
import tech.kwik.agent15.alert.IllegalParameterAlert;
import tech.kwik.agent15.alert.MissingExtensionAlert;
import tech.kwik.agent15.alert.UnexpectedMessageAlert;
import tech.kwik.agent15.alert.UnsupportedExtensionAlert;
import tech.kwik.agent15.engine.CertificateWithPrivateKey;
import tech.kwik.agent15.engine.ClientMessageProcessor;
import tech.kwik.agent15.engine.ClientMessageSender;
import tech.kwik.agent15.engine.DefaultHostnameVerifier;
import tech.kwik.agent15.engine.HostnameVerifier;
import tech.kwik.agent15.engine.TlsClientEngine;
import tech.kwik.agent15.engine.TlsStatusEventHandler;
import tech.kwik.agent15.extension.CertificateAuthoritiesExtension;
import tech.kwik.agent15.extension.ClientHelloPreSharedKeyExtension;
import tech.kwik.agent15.extension.Extension;
import tech.kwik.agent15.extension.KeyShareExtension;
import tech.kwik.agent15.extension.PreSharedKeyExtension;
import tech.kwik.agent15.extension.ServerPreSharedKeyExtension;
import tech.kwik.agent15.extension.SignatureAlgorithmsExtension;
import tech.kwik.agent15.extension.SupportedVersionsExtension;
import tech.kwik.agent15.extension.UnknownExtension;
import tech.kwik.agent15.handshake.CertificateMessage;
import tech.kwik.agent15.handshake.CertificateRequestMessage;
import tech.kwik.agent15.handshake.CertificateVerifyMessage;
import tech.kwik.agent15.handshake.ClientHello;
import tech.kwik.agent15.handshake.EncryptedExtensions;
import tech.kwik.agent15.handshake.FinishedMessage;
import tech.kwik.agent15.handshake.NewSessionTicketMessage;
import tech.kwik.agent15.handshake.ServerHello;
import tech.kwik.agent15.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class TlsClientEngineImpl extends TlsEngineImpl implements TlsClientEngine, ClientMessageProcessor {
    public static final List AVAILABLE_SIGNATURES = TypefaceCompat$$ExternalSyntheticBackport2.m(new Object[]{TlsConstants.SignatureScheme.rsa_pss_rsae_sha256, TlsConstants.SignatureScheme.rsa_pss_rsae_sha384, TlsConstants.SignatureScheme.rsa_pss_rsae_sha512, TlsConstants.SignatureScheme.ecdsa_secp256r1_sha256, TlsConstants.SignatureScheme.ecdsa_secp384r1_sha384, TlsConstants.SignatureScheme.ecdsa_secp521r1_sha512});
    private static final Charset ISO_8859_1 = Charset.forName("ISO-8859-1");
    private boolean clientAuthRequested;
    private List clientCertificateAuthorities;
    private ClientHello clientHello;
    private boolean compatibilityMode;
    private X509TrustManager customTrustManager;
    private TlsConstants.NamedGroup ecCurve;
    private NewSessionTicket newSessionTicket;
    private TlsConstants.CipherSuite selectedCipher;
    private final ClientMessageSender sender;
    private List sentExtensions;
    private X509Certificate serverCertificate;
    private String serverName;
    private List serverSupportedSignatureSchemes;
    private final TlsStatusEventHandler statusHandler;
    private List supportedSignatures;
    private TranscriptHash transcriptHash;
    private Status status = Status.Start;
    private List serverCertificateChain = Collections.emptyList();
    private boolean pskAccepted = false;
    private List supportedCiphers = new ArrayList();
    private List requestedExtensions = new ArrayList();
    private HostnameVerifier hostnameVerifier = new DefaultHostnameVerifier();
    private List obtainedNewSessionTickets = new ArrayList();
    private Function clientCertificateSelector = new Function() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda4
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return TlsClientEngineImpl.lambda$new$0((List) obj);
        }
    };

    enum Status {
        Start,
        WaitServerHello,
        WaitEncryptedExtensions,
        WaitCertificateRequest,
        WaitCertificate,
        WaitCertificateVerify,
        WaitFinished,
        Connected
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ CertificateWithPrivateKey lambda$new$0(List list) {
        return null;
    }

    public TlsClientEngineImpl(ClientMessageSender clientMessageSender, TlsStatusEventHandler tlsStatusEventHandler) {
        this.sender = clientMessageSender;
        this.statusHandler = tlsStatusEventHandler;
    }

    @Override // tech.kwik.agent15.engine.TlsClientEngine
    public void startHandshake(TlsConstants.NamedGroup namedGroup, List list) {
        List arrayList;
        if (this.status != Status.Start) {
            throw new IllegalStateException("Handshake already started");
        }
        if (!KeyShareExtension.supportedCurves.contains(namedGroup)) {
            throw new IllegalArgumentException("Named group " + namedGroup + " not supported");
        }
        if (list.stream().anyMatch(new Predicate() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda5
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return TlsClientEngineImpl.lambda$startHandshake$1((TlsConstants.SignatureScheme) obj);
            }
        })) {
            ArrayList arrayList2 = new ArrayList(list);
            arrayList2.removeAll(AVAILABLE_SIGNATURES);
            throw new IllegalArgumentException("Unsupported signature scheme(s): " + arrayList2);
        }
        NewSessionTicket newSessionTicket = this.newSessionTicket;
        if (newSessionTicket != null && !this.supportedCiphers.contains(newSessionTicket.getCipher())) {
            throw new IllegalStateException("For session resumption, support ciphers should contain the cipher used with the session-to-resume (" + this.newSessionTicket.getCipher().toString() + ")");
        }
        this.supportedSignatures = list;
        this.ecCurve = namedGroup;
        generateKeys(namedGroup);
        if (this.serverName == null || this.supportedCiphers.isEmpty()) {
            throw new IllegalStateException("not all mandatory properties are set");
        }
        if (this.newSessionTicket != null) {
            arrayList = new ArrayList();
            arrayList.addAll(this.requestedExtensions);
            arrayList.add(new ClientHelloPreSharedKeyExtension(this.newSessionTicket));
            TlsConstants.CipherSuite cipher = this.newSessionTicket.getCipher();
            this.transcriptHash = new TranscriptHash(TlsEngineImpl.hashLength(cipher));
            this.state = new TlsState(this.transcriptHash, this.newSessionTicket.getPSK(), TlsEngineImpl.keyLength(cipher), TlsEngineImpl.hashLength(cipher));
        } else {
            arrayList = this.requestedExtensions;
        }
        ClientHello clientHello = new ClientHello(this.serverName, this.publicKey, this.compatibilityMode, this.supportedCiphers, this.supportedSignatures, namedGroup, arrayList, this.state, ClientHello.PskKeyEstablishmentMode.PSKwithDHE);
        this.clientHello = clientHello;
        this.sentExtensions = clientHello.getExtensions();
        if (this.state != null) {
            this.transcriptHash.record(this.clientHello);
            this.state.computeEarlyTrafficSecret();
            this.statusHandler.earlySecretsKnown();
        }
        this.sender.send(this.clientHello);
        this.status = Status.WaitServerHello;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$startHandshake$1(TlsConstants.SignatureScheme signatureScheme) {
        return !AVAILABLE_SIGNATURES.contains(signatureScheme);
    }

    @Override // tech.kwik.agent15.engine.MessageProcessor
    public void received(ServerHello serverHello, ProtectionKeysType protectionKeysType) throws IllegalParameterAlert, MissingExtensionAlert {
        if (this.status != Status.WaitServerHello) {
            return;
        }
        boolean zAnyMatch = serverHello.getExtensions().stream().anyMatch(new Predicate() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda6
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return TlsClientEngineImpl.lambda$received$2((Extension) obj);
            }
        });
        boolean zAnyMatch2 = serverHello.getExtensions().stream().anyMatch(new Predicate() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda8
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return TlsClientEngineImpl.lambda$received$3((Extension) obj);
            }
        });
        if (!zAnyMatch || !zAnyMatch2) {
            throw new MissingExtensionAlert();
        }
        if (((Short) serverHello.getExtensions().stream().filter(new Predicate() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda9
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return TlsClientEngineImpl.lambda$received$4((Extension) obj);
            }
        }).map(new Function() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda10
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return TlsClientEngineImpl.lambda$received$5((Extension) obj);
            }
        }).findFirst().get()).shortValue() != 772) {
            throw new IllegalParameterAlert("invalid tls version");
        }
        if (serverHello.getExtensions().stream().filter(new Predicate() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda11
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f$0.recognizedExtension((Extension) obj);
            }
        }).anyMatch(new Predicate() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda12
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return TlsClientEngineImpl.lambda$received$6((Extension) obj);
            }
        })) {
            throw new IllegalParameterAlert("illegal extension in server hello");
        }
        Optional optionalFindFirst = serverHello.getExtensions().stream().filter(new Predicate() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda13
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return TlsClientEngineImpl.lambda$received$7((Extension) obj);
            }
        }).findFirst();
        Optional optionalEmpty = Optional.empty();
        if (optionalFindFirst.isPresent()) {
            optionalEmpty = Optional.of((KeyShareExtension.KeyShareEntry) optionalFindFirst.filter(new Predicate() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda14
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return TlsClientEngineImpl.lambda$received$8((Extension) obj);
                }
            }).map(new Function() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda15
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return TlsClientEngineImpl.lambda$received$9((Extension) obj);
                }
            }).orElseThrow(new Supplier() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda16
                @Override // java.util.function.Supplier
                public final Object get() {
                    return TlsClientEngineImpl.lambda$received$10();
                }
            }));
            if (((KeyShareExtension.KeyShareEntry) optionalEmpty.get()).getNamedGroup() != this.ecCurve) {
                throw new IllegalParameterAlert("server supplied key share does not match client supported named group");
            }
        }
        Optional optionalFindFirst2 = serverHello.getExtensions().stream().filter(new Predicate() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda7
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return TlsClientEngineImpl.lambda$received$11((Extension) obj);
            }
        }).findFirst();
        if (TlsClientEngineImpl$$ExternalSyntheticBackport1.m(optionalEmpty) && TlsClientEngineImpl$$ExternalSyntheticBackport1.m(optionalFindFirst2)) {
            throw new MissingExtensionAlert(" either the pre_shared_key extension or the key_share extension must be present");
        }
        if (optionalFindFirst2.isPresent()) {
            this.pskAccepted = true;
        }
        if (!this.supportedCiphers.contains(serverHello.getCipherSuite())) {
            throw new IllegalParameterAlert("cipher suite does not match");
        }
        this.selectedCipher = serverHello.getCipherSuite();
        if (this.state == null) {
            this.transcriptHash = new TranscriptHash(TlsEngineImpl.hashLength(this.selectedCipher));
            this.state = new TlsState(this.transcriptHash, TlsEngineImpl.keyLength(this.selectedCipher), TlsEngineImpl.hashLength(this.selectedCipher));
            this.transcriptHash.record(this.clientHello);
            this.state.computeEarlyTrafficSecret();
            this.statusHandler.earlySecretsKnown();
        }
        if (optionalFindFirst2.isPresent()) {
            this.state.setPskSelected(((ServerPreSharedKeyExtension) optionalFindFirst2.get()).getSelectedIdentity());
            Logger.debug("Server has accepted PSK key establishment");
        } else {
            this.state.setNoPskSelected();
        }
        if (optionalEmpty.isPresent()) {
            this.state.setOwnKey(this.privateKey);
            this.state.setPeerKey(((KeyShareExtension.KeyShareEntry) optionalEmpty.get()).getKey());
            this.state.computeSharedSecret();
        }
        this.transcriptHash.record(serverHello);
        this.state.computeHandshakeSecrets();
        this.status = Status.WaitEncryptedExtensions;
        this.statusHandler.handshakeSecretsKnown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$received$2(Extension extension) {
        return extension instanceof SupportedVersionsExtension;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$received$3(Extension extension) {
        return (extension instanceof PreSharedKeyExtension) || (extension instanceof KeyShareExtension);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$received$4(Extension extension) {
        return extension instanceof SupportedVersionsExtension;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Short lambda$received$5(Extension extension) {
        return Short.valueOf(((SupportedVersionsExtension) extension).getTlsVersion());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$received$6(Extension extension) {
        return ((extension instanceof SupportedVersionsExtension) || (extension instanceof PreSharedKeyExtension) || (extension instanceof KeyShareExtension)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$received$7(Extension extension) {
        return extension instanceof KeyShareExtension;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$received$8(Extension extension) {
        return !((KeyShareExtension) extension).getKeyShareEntries().isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ KeyShareExtension.KeyShareEntry lambda$received$9(Extension extension) {
        return (KeyShareExtension.KeyShareEntry) ((KeyShareExtension) extension).getKeyShareEntries().get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalParameterAlert lambda$received$10() {
        return new IllegalParameterAlert("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$received$11(Extension extension) {
        return extension instanceof ServerPreSharedKeyExtension;
    }

    @Override // tech.kwik.agent15.engine.MessageProcessor
    public void received(EncryptedExtensions encryptedExtensions, ProtectionKeysType protectionKeysType) throws UnsupportedExtensionAlert, UnexpectedMessageAlert {
        if (protectionKeysType != ProtectionKeysType.Handshake) {
            throw new UnexpectedMessageAlert("incorrect protection level");
        }
        if (this.status != Status.WaitEncryptedExtensions) {
            throw new UnexpectedMessageAlert("unexpected encrypted extensions message");
        }
        final List list = (List) this.sentExtensions.stream().map(new Function() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda25
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Extension) obj).getClass();
            }
        }).collect(Collectors.toList());
        if (!encryptedExtensions.getExtensions().stream().filter(new Predicate() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda26
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return TlsClientEngineImpl.lambda$received$13((Extension) obj);
            }
        }).allMatch(new Predicate() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda27
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return TlsClientEngineImpl.lambda$received$14(list, (Extension) obj);
            }
        })) {
            throw new UnsupportedExtensionAlert("extension response to missing request");
        }
        if (((Set) encryptedExtensions.getExtensions().stream().map(new Function() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda28
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Extension) obj).getClass();
            }
        }).collect(Collectors.toSet())).size() != encryptedExtensions.getExtensions().size()) {
            throw new UnsupportedExtensionAlert("duplicate extensions not allowed");
        }
        this.transcriptHash.record(encryptedExtensions);
        this.status = this.pskAccepted ? Status.WaitFinished : Status.WaitCertificateRequest;
        this.statusHandler.extensionsReceived(encryptedExtensions.getExtensions());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$received$13(Extension extension) {
        return !(extension instanceof UnknownExtension);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$received$14(List list, Extension extension) {
        return list.contains(extension.getClass());
    }

    @Override // tech.kwik.agent15.engine.MessageProcessor
    public void received(CertificateMessage certificateMessage, ProtectionKeysType protectionKeysType) throws IllegalParameterAlert, UnexpectedMessageAlert {
        if (protectionKeysType != ProtectionKeysType.Handshake) {
            throw new UnexpectedMessageAlert("incorrect protection level");
        }
        Status status = this.status;
        if (status != Status.WaitCertificate && status != Status.WaitCertificateRequest) {
            throw new UnexpectedMessageAlert("unexpected certificate message");
        }
        if (certificateMessage.getRequestContext().length > 0) {
            throw new IllegalParameterAlert("certificate request context should be zero length");
        }
        if (certificateMessage.getEndEntityCertificate() == null) {
            throw new IllegalParameterAlert("missing certificate");
        }
        this.serverCertificate = certificateMessage.getEndEntityCertificate();
        this.serverCertificateChain = certificateMessage.getCertificateChain();
        this.transcriptHash.recordServer(certificateMessage);
        this.status = Status.WaitCertificateVerify;
    }

    @Override // tech.kwik.agent15.engine.MessageProcessor
    public void received(CertificateVerifyMessage certificateVerifyMessage, ProtectionKeysType protectionKeysType) throws BadCertificateAlert, IllegalParameterAlert, CertificateUnknownAlert, DecryptErrorAlert, UnexpectedMessageAlert {
        if (protectionKeysType != ProtectionKeysType.Handshake) {
            throw new UnexpectedMessageAlert("incorrect protection level");
        }
        if (this.status != Status.WaitCertificateVerify) {
            throw new UnexpectedMessageAlert("unexpected certificate verify message");
        }
        TlsConstants.SignatureScheme signatureScheme = certificateVerifyMessage.getSignatureScheme();
        if (signatureScheme == null || !this.supportedSignatures.contains(signatureScheme)) {
            throw new IllegalParameterAlert("signature scheme does not match");
        }
        if (!verifySignature(certificateVerifyMessage.getSignature(), signatureScheme, this.serverCertificate, this.transcriptHash.getServerHash(TlsConstants.HandshakeType.certificate))) {
            throw new DecryptErrorAlert("signature verification fails");
        }
        checkCertificateValidity(this.serverCertificateChain);
        if (!this.hostnameVerifier.verify(this.serverName, this.serverCertificate)) {
            throw new CertificateUnknownAlert("servername does not match");
        }
        this.transcriptHash.recordServer(certificateVerifyMessage);
        this.status = Status.WaitFinished;
    }

    @Override // tech.kwik.agent15.engine.MessageProcessor
    public void received(FinishedMessage finishedMessage, ProtectionKeysType protectionKeysType) throws DecryptErrorAlert, UnexpectedMessageAlert {
        if (protectionKeysType != ProtectionKeysType.Handshake) {
            throw new UnexpectedMessageAlert("incorrect protection level");
        }
        if (this.status != Status.WaitFinished) {
            throw new UnexpectedMessageAlert("unexpected finished message");
        }
        this.transcriptHash.recordServer(finishedMessage);
        TranscriptHash transcriptHash = this.transcriptHash;
        TlsConstants.HandshakeType handshakeType = TlsConstants.HandshakeType.certificate_verify;
        if (!Arrays.equals(finishedMessage.getVerifyData(), computeFinishedVerifyData(transcriptHash.getServerHash(handshakeType), this.state.getServerHandshakeTrafficSecret()))) {
            throw new DecryptErrorAlert("incorrect finished message");
        }
        if (this.clientAuthRequested) {
            sendClientAuth();
        }
        FinishedMessage finishedMessage2 = new FinishedMessage(computeFinishedVerifyData(this.transcriptHash.getClientHash(handshakeType), this.state.getClientHandshakeTrafficSecret()));
        this.sender.send(finishedMessage2);
        this.transcriptHash.recordClient(finishedMessage2);
        this.state.computeApplicationSecrets();
        this.state.computeResumptionMasterSecret();
        this.status = Status.Connected;
        this.statusHandler.handshakeFinished();
    }

    @Override // tech.kwik.agent15.engine.MessageProcessor
    public void received(NewSessionTicketMessage newSessionTicketMessage, ProtectionKeysType protectionKeysType) throws UnexpectedMessageAlert {
        if (protectionKeysType != ProtectionKeysType.Application) {
            throw new UnexpectedMessageAlert("incorrect protection level");
        }
        NewSessionTicket newSessionTicket = new NewSessionTicket(this.state.computePSK(newSessionTicketMessage.getTicketNonce()), newSessionTicketMessage, this.selectedCipher);
        this.obtainedNewSessionTickets.add(newSessionTicket);
        this.statusHandler.newSessionTicketReceived(newSessionTicket);
    }

    @Override // tech.kwik.agent15.engine.MessageProcessor
    public void received(CertificateRequestMessage certificateRequestMessage, ProtectionKeysType protectionKeysType) throws UnexpectedMessageAlert {
        if (protectionKeysType != ProtectionKeysType.Handshake) {
            throw new UnexpectedMessageAlert("incorrect protection level");
        }
        if (this.status != Status.WaitCertificateRequest) {
            throw new UnexpectedMessageAlert("unexpected certificate request message");
        }
        this.serverSupportedSignatureSchemes = (List) certificateRequestMessage.getExtensions().stream().filter(new Predicate() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda20
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return TlsClientEngineImpl.lambda$received$16((Extension) obj);
            }
        }).findFirst().map(new Function() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda21
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return TlsClientEngineImpl.lambda$received$17((Extension) obj);
            }
        }).orElseThrow(new Supplier() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda22
            @Override // java.util.function.Supplier
            public final Object get() {
                return TlsClientEngineImpl.lambda$received$18();
            }
        });
        this.transcriptHash.record(certificateRequestMessage);
        this.clientCertificateAuthorities = (List) certificateRequestMessage.getExtensions().stream().filter(new Predicate() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda23
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return TlsClientEngineImpl.lambda$received$19((Extension) obj);
            }
        }).findFirst().map(new Function() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda24
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return TlsClientEngineImpl.lambda$received$20((Extension) obj);
            }
        }).orElse(Collections.emptyList());
        this.clientAuthRequested = true;
        this.status = Status.WaitCertificate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$received$16(Extension extension) {
        return extension instanceof SignatureAlgorithmsExtension;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$received$17(Extension extension) {
        return ((SignatureAlgorithmsExtension) extension).getSignatureAlgorithms();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ MissingExtensionAlert lambda$received$18() {
        return new MissingExtensionAlert();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$received$19(Extension extension) {
        return extension instanceof CertificateAuthoritiesExtension;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$received$20(Extension extension) {
        return ((CertificateAuthoritiesExtension) extension).getAuthorities();
    }

    protected boolean verifySignature(byte[] bArr, TlsConstants.SignatureScheme signatureScheme, Certificate certificate, byte[] bArr2) throws HandshakeFailureAlert {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate("TLS 1.3, server CertificateVerify".getBytes(ISO_8859_1).length + 65 + bArr2.length);
        for (int i = 0; i < 64; i++) {
            byteBufferAllocate.put((byte) 32);
        }
        byteBufferAllocate.put("TLS 1.3, server CertificateVerify".getBytes(ISO_8859_1));
        byteBufferAllocate.put((byte) 0);
        byteBufferAllocate.put(bArr2);
        try {
            Signature signatureAlgorithm = getSignatureAlgorithm(signatureScheme);
            signatureAlgorithm.initVerify(certificate);
            signatureAlgorithm.update(byteBufferAllocate.array());
            return signatureAlgorithm.verify(bArr);
        } catch (InvalidKeyException unused) {
            Logger.debug("Certificate verify: invalid key.");
            return false;
        } catch (SignatureException unused2) {
            Logger.debug("Certificate verify: invalid signature.");
            return false;
        }
    }

    protected void checkCertificateValidity(List list) throws BadCertificateAlert {
        try {
            X509TrustManager x509TrustManager = this.customTrustManager;
            if (x509TrustManager != null) {
                x509TrustManager.checkServerTrusted((X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA");
                return;
            }
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("PKIX");
            trustManagerFactory.init((KeyStore) null);
            ((X509TrustManager) trustManagerFactory.getTrustManagers()[0]).checkServerTrusted((X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "UNKNOWN");
        } catch (KeyStoreException unused) {
            throw new RuntimeException("keystore exception");
        } catch (NoSuchAlgorithmException unused2) {
            throw new RuntimeException("unsupported trust manager algorithm");
        } catch (CertificateException e) {
            throw new BadCertificateAlert((String) extractReason(e).orElse("certificate validation failed"));
        }
    }

    private void sendClientAuth() {
        final CertificateWithPrivateKey certificateWithPrivateKey = (CertificateWithPrivateKey) this.clientCertificateSelector.apply(this.clientCertificateAuthorities);
        CertificateMessage certificateMessage = new CertificateMessage(certificateWithPrivateKey != null ? certificateWithPrivateKey.getCertificate() : null);
        this.sender.send(certificateMessage);
        this.transcriptHash.recordClient(certificateMessage);
        if (certificateWithPrivateKey != null) {
            Stream stream = this.serverSupportedSignatureSchemes.stream();
            final List list = this.supportedSignatures;
            Objects.requireNonNull(list);
            TlsConstants.SignatureScheme signatureScheme = (TlsConstants.SignatureScheme) stream.filter(new Predicate() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda17
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return list.contains((TlsConstants.SignatureScheme) obj);
                }
            }).filter(new Predicate() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda18
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return this.f$0.lambda$sendClientAuth$21(certificateWithPrivateKey, (TlsConstants.SignatureScheme) obj);
                }
            }).findFirst().orElseThrow(new Supplier() { // from class: tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticLambda19
                @Override // java.util.function.Supplier
                public final Object get() {
                    return TlsClientEngineImpl.lambda$sendClientAuth$22();
                }
            });
            CertificateVerifyMessage certificateVerifyMessage = new CertificateVerifyMessage(signatureScheme, computeSignature(this.transcriptHash.getClientHash(TlsConstants.HandshakeType.certificate), certificateWithPrivateKey.getPrivateKey(), signatureScheme, true));
            this.sender.send(certificateVerifyMessage);
            this.transcriptHash.recordClient(certificateVerifyMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$sendClientAuth$21(CertificateWithPrivateKey certificateWithPrivateKey, TlsConstants.SignatureScheme signatureScheme) {
        return certificateSupportsSignature(certificateWithPrivateKey.getCertificate(), signatureScheme);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ HandshakeFailureAlert lambda$sendClientAuth$22() {
        return new HandshakeFailureAlert("failed to negotiate signature scheme");
    }

    private boolean certificateSupportsSignature(X509Certificate x509Certificate, TlsConstants.SignatureScheme signatureScheme) {
        String sigAlgName = x509Certificate.getSigAlgName();
        if (sigAlgName.toLowerCase().contains("withrsa")) {
            return TypefaceCompat$$ExternalSyntheticBackport2.m(new Object[]{TlsConstants.SignatureScheme.rsa_pss_rsae_sha256, TlsConstants.SignatureScheme.rsa_pss_rsae_sha384}).contains(signatureScheme);
        }
        if (sigAlgName.toLowerCase().contains("withecdsa")) {
            return TypefaceCompat$$ExternalSyntheticBackport2.m(new Object[]{TlsConstants.SignatureScheme.ecdsa_secp256r1_sha256}).contains(signatureScheme);
        }
        return false;
    }

    private Optional extractReason(CertificateException certificateException) {
        Throwable cause = certificateException.getCause();
        if (cause instanceof CertPathValidatorException) {
            return Optional.of(cause.getMessage() + ": " + ((CertPathValidatorException) cause).getReason());
        }
        if (cause instanceof CertPathBuilderException) {
            return Optional.of(cause.getMessage());
        }
        return Optional.empty();
    }

    @Override // tech.kwik.agent15.engine.TlsClientEngine
    public void setServerName(String str) {
        this.serverName = str;
    }

    @Override // tech.kwik.agent15.engine.TlsClientEngine
    public void addSupportedCiphers(List list) {
        this.supportedCiphers.addAll(list);
    }

    @Override // tech.kwik.agent15.engine.TlsClientEngine
    public void add(Extension extension) {
        this.requestedExtensions.add(extension);
    }

    @Override // tech.kwik.agent15.engine.TlsClientEngine
    public void setTrustManager(X509TrustManager x509TrustManager) {
        this.customTrustManager = x509TrustManager;
    }

    @Override // tech.kwik.agent15.engine.TlsClientEngine
    public void setNewSessionTicket(NewSessionTicket newSessionTicket) {
        this.newSessionTicket = newSessionTicket;
    }

    @Override // tech.kwik.agent15.engine.TlsClientEngine
    public TlsConstants.CipherSuite getSelectedCipher() {
        TlsConstants.CipherSuite cipherSuite = this.selectedCipher;
        if (cipherSuite != null) {
            return cipherSuite;
        }
        throw new IllegalStateException("No (valid) server hello received yet");
    }

    @Override // tech.kwik.agent15.engine.TlsClientEngine
    public void setHostnameVerifier(HostnameVerifier hostnameVerifier) {
        if (hostnameVerifier != null) {
            this.hostnameVerifier = hostnameVerifier;
        }
    }

    @Override // tech.kwik.agent15.engine.TlsClientEngine
    public void setClientCertificateCallback(Function function) {
        this.clientCertificateSelector = function;
    }
}

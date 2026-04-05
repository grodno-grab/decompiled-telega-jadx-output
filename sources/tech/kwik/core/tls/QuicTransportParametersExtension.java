package tech.kwik.core.tls;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;
import ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticBackport0;
import tech.kwik.agent15.TlsProtocolException;
import tech.kwik.agent15.alert.DecodeErrorException;
import tech.kwik.agent15.extension.Extension;
import tech.kwik.core.QuicConstants$TransportErrorCode;
import tech.kwik.core.QuicConstants$TransportParameterId;
import tech.kwik.core.generic.InvalidIntegerEncodingException;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.core.impl.Role;
import tech.kwik.core.impl.TransportError;
import tech.kwik.core.impl.TransportParameters;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;
import tech.kwik.core.util.Bytes;

/* JADX INFO: loaded from: classes5.dex */
public class QuicTransportParametersExtension extends Extension {
    private byte[] data;
    private Integer discardTransportParameterSize;
    private TransportParameters params;
    private final Version quicVersion;
    private Role senderRole;

    public static boolean isCodepoint(Version version, int i) {
        return version.isV1V2() ? i == 57 : i == 65445;
    }

    public QuicTransportParametersExtension(Version version) {
        this.quicVersion = version;
        this.params = new TransportParameters();
    }

    public QuicTransportParametersExtension(Version version, TransportParameters transportParameters, Role role) {
        this.quicVersion = version;
        this.params = transportParameters;
        this.senderRole = role;
    }

    @Override // tech.kwik.agent15.extension.Extension
    public byte[] getBytes() {
        if (this.data == null) {
            serialize();
        }
        return this.data;
    }

    public void addDiscardTransportParameter(int i) {
        this.discardTransportParameterSize = Integer.valueOf(i);
    }

    protected void serialize() {
        Integer num = this.discardTransportParameterSize;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((num != null ? num.intValue() : 0) + 1024);
        byteBufferAllocate.putShort((short) ((this.quicVersion.equals(Version.QUIC_version_1) || this.quicVersion.isV2()) ? 57 : 65445));
        byteBufferAllocate.putShort((short) 0);
        Role role = this.senderRole;
        Role role2 = Role.Server;
        if (role == role2) {
            addTransportParameter(byteBufferAllocate, QuicConstants$TransportParameterId.original_destination_connection_id, this.params.getOriginalDestinationConnectionId());
        }
        addTransportParameter(byteBufferAllocate, QuicConstants$TransportParameterId.max_idle_timeout, this.params.getMaxIdleTimeout());
        if (this.senderRole == role2 && this.params.getStatelessResetToken() != null) {
            addTransportParameter(byteBufferAllocate, QuicConstants$TransportParameterId.stateless_reset_token, this.params.getStatelessResetToken());
        }
        addTransportParameter(byteBufferAllocate, QuicConstants$TransportParameterId.max_udp_payload_size, this.params.getMaxUdpPayloadSize());
        addTransportParameter(byteBufferAllocate, QuicConstants$TransportParameterId.initial_max_data, this.params.getInitialMaxData());
        addTransportParameter(byteBufferAllocate, QuicConstants$TransportParameterId.initial_max_stream_data_bidi_local, this.params.getInitialMaxStreamDataBidiLocal());
        addTransportParameter(byteBufferAllocate, QuicConstants$TransportParameterId.initial_max_stream_data_bidi_remote, this.params.getInitialMaxStreamDataBidiRemote());
        addTransportParameter(byteBufferAllocate, QuicConstants$TransportParameterId.initial_max_stream_data_uni, this.params.getInitialMaxStreamDataUni());
        addTransportParameter(byteBufferAllocate, QuicConstants$TransportParameterId.initial_max_streams_bidi, this.params.getInitialMaxStreamsBidi());
        addTransportParameter(byteBufferAllocate, QuicConstants$TransportParameterId.initial_max_streams_uni, this.params.getInitialMaxStreamsUni());
        addTransportParameter(byteBufferAllocate, QuicConstants$TransportParameterId.ack_delay_exponent, this.params.getAckDelayExponent());
        addTransportParameter(byteBufferAllocate, QuicConstants$TransportParameterId.max_ack_delay, this.params.getMaxAckDelay());
        if (this.params.getDisableMigration()) {
            addTransportParameter(byteBufferAllocate, QuicConstants$TransportParameterId.disable_active_migration);
        }
        addTransportParameter(byteBufferAllocate, QuicConstants$TransportParameterId.active_connection_id_limit, this.params.getActiveConnectionIdLimit());
        addTransportParameter(byteBufferAllocate, QuicConstants$TransportParameterId.initial_source_connection_id, this.params.getInitialSourceConnectionId());
        if (this.senderRole == role2 && this.params.getRetrySourceConnectionId() != null) {
            addTransportParameter(byteBufferAllocate, QuicConstants$TransportParameterId.retry_source_connection_id, this.params.getRetrySourceConnectionId());
        }
        Integer num2 = this.discardTransportParameterSize;
        if (num2 != null) {
            addTransportParameter(byteBufferAllocate, 5950, new byte[num2.intValue()]);
        }
        if (this.params.getVersionInformation() != null) {
            TransportParameters.VersionInformation versionInformation = this.params.getVersionInformation();
            final ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate((versionInformation.getOtherVersions().size() * 4) + 4);
            byteBufferAllocate2.put(versionInformation.getChosenVersion().getBytes());
            versionInformation.getOtherVersions().forEach(new Consumer() { // from class: tech.kwik.core.tls.QuicTransportParametersExtension$$ExternalSyntheticLambda0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    QuicTransportParametersExtension.lambda$serialize$0(byteBufferAllocate2, (Version) obj);
                }
            });
            addTransportParameter(byteBufferAllocate, QuicConstants$TransportParameterId.version_information, byteBufferAllocate2.array());
        }
        if (this.params.getMaxDatagramFrameSize() > 0) {
            addTransportParameter(byteBufferAllocate, 32, this.params.getMaxDatagramFrameSize());
        }
        int iPosition = byteBufferAllocate.position();
        byteBufferAllocate.putShort(2, (short) (iPosition - 4));
        this.data = new byte[iPosition];
        byteBufferAllocate.get(this.data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serialize$0(ByteBuffer byteBuffer, Version version) {
        byteBuffer.put(version.getBytes());
    }

    public QuicTransportParametersExtension parse(ByteBuffer byteBuffer, Role role, Logger logger) throws TlsProtocolException {
        if (!isCodepoint(this.quicVersion, byteBuffer.getShort() & 65535)) {
            throw new RuntimeException();
        }
        short s = byteBuffer.getShort();
        int iPosition = byteBuffer.position();
        HashSet hashSet = new HashSet();
        logger.debug("Transport parameters: ");
        while (byteBuffer.position() - iPosition < s) {
            try {
                parseTransportParameter(byteBuffer, hashSet, logger);
            } catch (InvalidIntegerEncodingException unused) {
                throw new DecodeErrorException("invalid integer encoding in transport parameter extension");
            } catch (TransportError e) {
                throw new TlsProtocolException(e.getMessage(), e);
            }
        }
        if (byteBuffer.position() - iPosition == s) {
            return this;
        }
        throw new DecodeErrorException("inconsistent size in transport parameter extension");
    }

    void parseTransportParameter(ByteBuffer byteBuffer, Set set, Logger logger) throws InvalidIntegerEncodingException, TransportError, DecodeErrorException {
        String str;
        long j = VariableLengthInteger.parseLong(byteBuffer);
        if (!set.add(Long.valueOf(j))) {
            throw new TransportError(QuicConstants$TransportErrorCode.TRANSPORT_PARAMETER_ERROR, "duplicate transport parameter");
        }
        int i = VariableLengthInteger.parse(byteBuffer);
        if (byteBuffer.remaining() < i) {
            throw new DecodeErrorException("Invalid transport parameter extension");
        }
        int iPosition = byteBuffer.position();
        if (j == QuicConstants$TransportParameterId.original_destination_connection_id.value) {
            byte[] bArr = new byte[i];
            byteBuffer.get(bArr);
            logger.debug("- original destination connection id: ", bArr);
            this.params.setOriginalDestinationConnectionId(bArr);
        } else if (j == QuicConstants$TransportParameterId.max_idle_timeout.value) {
            long j2 = VariableLengthInteger.parseLong(byteBuffer);
            logger.debug("- max idle timeout: " + j2);
            this.params.setMaxIdleTimeout(j2);
        } else if (j == QuicConstants$TransportParameterId.stateless_reset_token.value) {
            byte[] bArr2 = new byte[16];
            byteBuffer.get(bArr2);
            logger.debug("- stateless reset token: " + Bytes.bytesToHex(bArr2));
            this.params.setStatelessResetToken(bArr2);
        } else if (j == QuicConstants$TransportParameterId.max_udp_payload_size.value) {
            int i2 = VariableLengthInteger.parse(byteBuffer);
            logger.debug("- max udp payload size: " + i2);
            this.params.setMaxUdpPayloadSize(i2);
        } else if (j == QuicConstants$TransportParameterId.initial_max_data.value) {
            long j3 = VariableLengthInteger.parseLong(byteBuffer);
            logger.debug("- initial max data: " + j3);
            this.params.setInitialMaxData(j3);
        } else if (j == QuicConstants$TransportParameterId.initial_max_stream_data_bidi_local.value) {
            long j4 = VariableLengthInteger.parseLong(byteBuffer);
            logger.debug("- initial max stream data bidi local: " + j4);
            this.params.setInitialMaxStreamDataBidiLocal(j4);
        } else if (j == QuicConstants$TransportParameterId.initial_max_stream_data_bidi_remote.value) {
            long j5 = VariableLengthInteger.parseLong(byteBuffer);
            logger.debug("- initial max stream data bidi remote: " + j5);
            this.params.setInitialMaxStreamDataBidiRemote(j5);
        } else if (j == QuicConstants$TransportParameterId.initial_max_stream_data_uni.value) {
            long j6 = VariableLengthInteger.parseLong(byteBuffer);
            logger.debug("- initial max stream data uni: " + j6);
            this.params.setInitialMaxStreamDataUni(j6);
        } else if (j == QuicConstants$TransportParameterId.initial_max_streams_bidi.value) {
            long j7 = VariableLengthInteger.parseLong(byteBuffer);
            logger.debug("- initial max bidi streams: " + j7);
            this.params.setInitialMaxStreamsBidi(j7);
        } else if (j == QuicConstants$TransportParameterId.initial_max_streams_uni.value) {
            long j8 = VariableLengthInteger.parseLong(byteBuffer);
            logger.debug("- max uni streams: " + j8);
            this.params.setInitialMaxStreamsUni(j8);
        } else if (j == QuicConstants$TransportParameterId.ack_delay_exponent.value) {
            int i3 = VariableLengthInteger.parse(byteBuffer);
            logger.debug("- ack delay exponent: " + i3);
            this.params.setAckDelayExponent(i3);
        } else if (j == QuicConstants$TransportParameterId.max_ack_delay.value) {
            int i4 = VariableLengthInteger.parse(byteBuffer);
            logger.debug("- max ack delay: " + i4);
            this.params.setMaxAckDelay(i4);
        } else if (j == QuicConstants$TransportParameterId.disable_active_migration.value) {
            logger.debug("- disable migration");
            this.params.setDisableMigration(true);
        } else if (j == QuicConstants$TransportParameterId.preferred_address.value) {
            parsePreferredAddress(byteBuffer, logger);
        } else if (j == QuicConstants$TransportParameterId.active_connection_id_limit.value) {
            long j9 = VariableLengthInteger.parseLong(byteBuffer);
            logger.debug("- active connection id limit: " + j9);
            this.params.setActiveConnectionIdLimit((int) j9);
        } else if (j == QuicConstants$TransportParameterId.initial_source_connection_id.value) {
            byte[] bArr3 = new byte[i];
            byteBuffer.get(bArr3);
            logger.debug("- initial source connection id: " + Bytes.bytesToHex(bArr3));
            this.params.setInitialSourceConnectionId(bArr3);
        } else if (j == QuicConstants$TransportParameterId.retry_source_connection_id.value) {
            byte[] bArr4 = new byte[i];
            byteBuffer.get(bArr4);
            logger.debug("- retry source connection id: " + Bytes.bytesToHex(bArr4));
            this.params.setRetrySourceConnectionId(bArr4);
        } else if (j == QuicConstants$TransportParameterId.version_information.value) {
            if (i % 4 != 0 || i < 4) {
                throw new DecodeErrorException("invalid parameters size");
            }
            int i5 = byteBuffer.getInt();
            ArrayList arrayList = new ArrayList();
            for (int i6 = 0; i6 < (i / 4) - 1; i6++) {
                arrayList.add(Version.parse(byteBuffer.getInt()));
            }
            this.params.setVersionInformation(new TransportParameters.VersionInformation(Version.parse(i5), arrayList));
        } else if (j == 32) {
            long j10 = VariableLengthInteger.parseLong(byteBuffer);
            logger.debug("- max datagram frame size: " + j10);
            this.params.setMaxDatagramFrameSize(j10);
        } else {
            String str2 = j == 32 ? "datagram" : "";
            if (j == 64) {
                str2 = "multi-path";
            }
            if (j == 4183) {
                str2 = "loss-bits";
            }
            if (j == 5950) {
                str2 = "discard";
            }
            if (j == 10930) {
                str2 = "grease-quic-bit";
            }
            if (j == 29015) {
                str2 = "timestamp";
            }
            String str3 = j != 29016 ? str2 : "timestamp";
            if (j == 29659) {
                str3 = "version-negotiation";
            }
            if (j == 56858) {
                str3 = "delayed-ack";
            }
            if (j == 16741339) {
                str3 = "version-information-4-13";
            }
            String str4 = j != 4278378010L ? str3 : "delayed-ack";
            if (PeerConnectionClient$$ExternalSyntheticBackport0.m(str4)) {
                str = String.format("- unknown transport parameter 0x%04x, size %d", Long.valueOf(j), Integer.valueOf(i));
            } else {
                str = String.format("- unsupported transport parameter 0x%04x, size %d (%s)", Long.valueOf(j), Integer.valueOf(i), str4);
            }
            logger.warn(str);
            byteBuffer.get(new byte[i]);
        }
        if (byteBuffer.position() - iPosition != i) {
            throw new DecodeErrorException("inconsistent size in transport parameter");
        }
    }

    private void parsePreferredAddress(ByteBuffer byteBuffer, Logger logger) throws DecodeErrorException {
        try {
            TransportParameters.PreferredAddress preferredAddress = new TransportParameters.PreferredAddress();
            byte[] bArr = new byte[4];
            byteBuffer.get(bArr);
            if (!Bytes.allZero(bArr)) {
                preferredAddress.setIp4(InetAddress.getByAddress(bArr));
            }
            preferredAddress.setIp4Port((byteBuffer.get() << 8) | byteBuffer.get());
            byte[] bArr2 = new byte[16];
            byteBuffer.get(bArr2);
            if (!Bytes.allZero(bArr2)) {
                preferredAddress.setIp6(InetAddress.getByAddress(bArr2));
            }
            preferredAddress.setIp6Port((byteBuffer.get() << 8) | byteBuffer.get());
            if (preferredAddress.getIp4() == null && preferredAddress.getIp6() == null) {
                throw new DecodeErrorException("Preferred address: no valid IP address");
            }
            preferredAddress.setConnectionId(byteBuffer, byteBuffer.get());
            preferredAddress.setStatelessResetToken(byteBuffer, 16);
            this.params.setPreferredAddress(preferredAddress);
        } catch (UnknownHostException unused) {
            throw new RuntimeException();
        }
    }

    private void addTransportParameter(ByteBuffer byteBuffer, QuicConstants$TransportParameterId quicConstants$TransportParameterId, long j) {
        addTransportParameter(byteBuffer, quicConstants$TransportParameterId.value, j);
    }

    private void addTransportParameter(ByteBuffer byteBuffer, QuicConstants$TransportParameterId quicConstants$TransportParameterId) {
        VariableLengthInteger.encode(quicConstants$TransportParameterId.value, byteBuffer);
        VariableLengthInteger.encode(0, byteBuffer);
    }

    private void addTransportParameter(ByteBuffer byteBuffer, int i, long j) {
        VariableLengthInteger.encode(i, byteBuffer);
        int iEncode = VariableLengthInteger.encode(j, byteBuffer);
        VariableLengthInteger.encode(iEncode, byteBuffer);
        VariableLengthInteger.encode(j, byteBuffer);
    }

    protected void addTransportParameter(ByteBuffer byteBuffer, QuicConstants$TransportParameterId quicConstants$TransportParameterId, byte[] bArr) {
        addTransportParameter(byteBuffer, quicConstants$TransportParameterId.value, bArr);
    }

    private void addTransportParameter(ByteBuffer byteBuffer, int i, byte[] bArr) {
        VariableLengthInteger.encode(i, byteBuffer);
        VariableLengthInteger.encode(bArr.length, byteBuffer);
        byteBuffer.put(bArr);
    }

    public TransportParameters getTransportParameters() {
        return this.params;
    }
}

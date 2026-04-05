package ru.ok.android.webrtc.protocol.impl.serializers;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.msgpack.core.MessagePack;
import org.msgpack.core.MessagePacker;
import org.msgpack.core.MessageUnpacker;
import ru.ok.android.webrtc.layout.internal.ServerDisplayLayout;
import ru.ok.android.webrtc.layout.internal.ServerDisplayLayoutItem;
import ru.ok.android.webrtc.protocol.RtcCommand;
import ru.ok.android.webrtc.protocol.RtcCommandSerializer;
import ru.ok.android.webrtc.protocol.RtcFormat;
import ru.ok.android.webrtc.protocol.commands.ReportNetworkStatCommand;
import ru.ok.android.webrtc.protocol.commands.ReportPerfStatCommand;
import ru.ok.android.webrtc.protocol.commands.ReportPerfStatResponse;
import ru.ok.android.webrtc.protocol.commands.RequestAsrCommand;
import ru.ok.android.webrtc.protocol.commands.UpdateDisplayLayoutV2Command;
import ru.ok.android.webrtc.protocol.commands.UpdateDisplayLayoutV2Response;
import ru.ok.android.webrtc.protocol.exceptions.RtcCommandSerializeException;
import ru.ok.android.webrtc.protocol.impl.utils.Hex;
import ru.ok.android.webrtc.protocol.mappings.MappingProcessor;
import ru.ok.android.webrtc.signaling.api.SignalingProtocol;
import ru.ok.android.webrtc.videotracks.CallVideoTrackParticipantKey;

/* JADX INFO: loaded from: classes5.dex */
public final class RtcCommandsMsgPackSerializer implements RtcCommandSerializer {
    public static final Companion Companion = new Companion(null);
    public final MappingProcessor a;

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public RtcCommandsMsgPackSerializer(MappingProcessor mappingProcessor) {
        Intrinsics.checkNotNullParameter(mappingProcessor, "mappingProcessor");
        this.a = mappingProcessor;
    }

    public static RtcCommandSerializer.SerializeResult a(long j, RtcCommand rtcCommand) {
        if (rtcCommand == null) {
            throw new IllegalArgumentException("Illegal 'command' value: null");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            MessagePacker messagePackerNewDefaultPacker = MessagePack.newDefaultPacker(byteArrayOutputStream);
            try {
                Intrinsics.checkNotNull(messagePackerNewDefaultPacker);
                a(messagePackerNewDefaultPacker, j, rtcCommand);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(messagePackerNewDefaultPacker, null);
                return new RtcCommandSerializer.SerializeResult(byteArrayOutputStream.toByteArray(), RtcFormat.BINARY);
            } finally {
            }
        } catch (JSONException e) {
            throw new IllegalArgumentException("Unable to serialize command: " + rtcCommand.getClass(), e);
        }
    }

    @Override // ru.ok.android.webrtc.protocol.RtcCommandSerializer
    public RtcCommandSerializer.DeserializeResult deserialize(byte[] value, RtcFormat format) throws RtcCommandSerializeException {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(format, "format");
        try {
            return a(value, format);
        } catch (Throwable th) {
            throw new RtcCommandSerializeException(null, false, th);
        }
    }

    @Override // ru.ok.android.webrtc.protocol.RtcCommandSerializer
    public RtcCommandSerializer.SerializeResult serialize(long j, RtcCommand command) throws RtcCommandSerializeException {
        Intrinsics.checkNotNullParameter(command, "command");
        try {
            return a(j, command);
        } catch (Throwable th) {
            throw new RtcCommandSerializeException(Long.valueOf(j), false, th);
        }
    }

    public static void a(MessagePacker messagePacker, long j, RtcCommand rtcCommand) throws IOException {
        if (rtcCommand instanceof ReportPerfStatCommand) {
            ReportPerfStatCommand reportPerfStatCommand = (ReportPerfStatCommand) rtcCommand;
            messagePacker.packInt(1);
            messagePacker.packInt(0);
            messagePacker.packLong(j);
            messagePacker.packLong(reportPerfStatCommand.framesDecoded);
            messagePacker.packLong(reportPerfStatCommand.framesReceived);
            return;
        }
        if (rtcCommand instanceof UpdateDisplayLayoutV2Command) {
            UpdateDisplayLayoutV2Command updateDisplayLayoutV2Command = (UpdateDisplayLayoutV2Command) rtcCommand;
            messagePacker.packInt(0);
            messagePacker.packInt(0);
            messagePacker.packLong(j);
            messagePacker.packBoolean(updateDisplayLayoutV2Command.isSnapshot);
            int size = updateDisplayLayoutV2Command.layouts.size();
            if (size == 0) {
                messagePacker.packNil();
            } else {
                messagePacker.packArrayHeader(size * 2);
                List<ServerDisplayLayoutItem> layouts = updateDisplayLayoutV2Command.layouts;
                Intrinsics.checkNotNullExpressionValue(layouts, "layouts");
                for (ServerDisplayLayoutItem serverDisplayLayoutItem : layouts) {
                    messagePacker.packString(SignalingProtocol.getUpdateDisplayLayoutKey(serverDisplayLayoutItem));
                    ServerDisplayLayout layout = serverDisplayLayoutItem.getLayout();
                    Intrinsics.checkNotNullExpressionValue(layout, "getLayout(...)");
                    if (layout.shouldStopStream()) {
                        messagePacker.packInt(1);
                    } else {
                        messagePacker.packInt(0);
                        messagePacker.packNil();
                        messagePacker.packInt(layout.getWidth());
                        messagePacker.packInt(layout.getHeight());
                        messagePacker.packInt(layout.getFit().serverCode);
                    }
                }
            }
            messagePacker.packNil();
            return;
        }
        if (rtcCommand instanceof RequestAsrCommand) {
            messagePacker.packInt(3);
            messagePacker.packInt(0);
            messagePacker.packLong(j);
            messagePacker.packBoolean(((RequestAsrCommand) rtcCommand).start);
            return;
        }
        if (rtcCommand instanceof ReportNetworkStatCommand) {
            ReportNetworkStatCommand reportNetworkStatCommand = (ReportNetworkStatCommand) rtcCommand;
            messagePacker.packInt(4);
            messagePacker.packInt(0);
            messagePacker.packLong(j);
            messagePacker.packLong(reportNetworkStatCommand.timestamp);
            messagePacker.packLong(reportNetworkStatCommand.sendBitrate);
            return;
        }
        throw new IllegalArgumentException("No serializer for command: " + j + " " + rtcCommand.getClass());
    }

    public final RtcCommandSerializer.DeserializeResult a(byte[] bArr, RtcFormat rtcFormat) {
        RtcCommandSerializer.DeserializeResult deserializeResultA;
        if (bArr == null) {
            throw new IllegalArgumentException("Illegal 'value' value: null");
        }
        if (rtcFormat != null) {
            if (rtcFormat == RtcFormat.BINARY) {
                try {
                    MessageUnpacker messageUnpackerNewDefaultUnpacker = MessagePack.newDefaultUnpacker(bArr);
                    try {
                        int iUnpackInt = messageUnpackerNewDefaultUnpacker.unpackInt();
                        int iUnpackInt2 = messageUnpackerNewDefaultUnpacker.unpackInt();
                        int iUnpackInt3 = messageUnpackerNewDefaultUnpacker.unpackInt();
                        if (iUnpackInt2 != 0) {
                            throw new UnsupportedOperationException("Unsupported version: " + iUnpackInt2 + " for command " + iUnpackInt);
                        }
                        if (iUnpackInt3 == 0) {
                            if (iUnpackInt == 0) {
                                Intrinsics.checkNotNull(messageUnpackerNewDefaultUnpacker);
                                deserializeResultA = a(messageUnpackerNewDefaultUnpacker);
                            } else if (iUnpackInt != 1) {
                                deserializeResultA = null;
                            } else {
                                Intrinsics.checkNotNull(messageUnpackerNewDefaultUnpacker);
                                deserializeResultA = new RtcCommandSerializer.DeserializeResult(messageUnpackerNewDefaultUnpacker.unpackLong(), new ReportPerfStatResponse(Integer.valueOf(messageUnpackerNewDefaultUnpacker.unpackInt())));
                            }
                            CloseableKt.closeFinally(messageUnpackerNewDefaultUnpacker, null);
                            return deserializeResultA;
                        }
                        throw new IllegalArgumentException("Error code " + iUnpackInt3 + " for command " + iUnpackInt);
                    } finally {
                    }
                } catch (Throwable th) {
                    throw new IllegalArgumentException("Unable to decode command body: " + Hex.toString(bArr), th);
                }
            } else {
                throw new UnsupportedOperationException("Only binary format is supported");
            }
        } else {
            throw new IllegalArgumentException("Illegal 'format' value: null");
        }
    }

    public final RtcCommandSerializer.DeserializeResult a(MessageUnpacker messageUnpacker) throws IOException {
        CallVideoTrackParticipantKey callVideoTrackParticipantKeyQueryKey;
        UpdateDisplayLayoutV2Response.Error error;
        long jUnpackLong = messageUnpacker.unpackLong();
        HashMap map = new HashMap();
        int iUnpackMapHeader = messageUnpacker.unpackMapHeader();
        for (int i = 0; i < iUnpackMapHeader; i++) {
            if (messageUnpacker.getNextFormat().getValueType().isStringType()) {
                String strUnpackString = messageUnpacker.unpackString();
                callVideoTrackParticipantKeyQueryKey = SignalingProtocol.parseVideoTrackParticipantKey(strUnpackString);
                if (callVideoTrackParticipantKeyQueryKey == null) {
                    throw new IllegalArgumentException("Not found video track participant key for " + strUnpackString);
                }
            } else {
                int iUnpackInt = messageUnpacker.unpackInt();
                callVideoTrackParticipantKeyQueryKey = this.a.queryKey(iUnpackInt);
                if (callVideoTrackParticipantKeyQueryKey == null) {
                    throw new IllegalArgumentException("Not found video track participant key for " + iUnpackInt);
                }
            }
            Intrinsics.checkNotNull(callVideoTrackParticipantKeyQueryKey);
            if (messageUnpacker.unpackInt() == -1) {
                error = UpdateDisplayLayoutV2Response.Error.NOT_ENOUGH_VIDEO_TRACKS;
            } else {
                error = UpdateDisplayLayoutV2Response.Error.UNKNOWN;
            }
            map.put(callVideoTrackParticipantKeyQueryKey, error);
        }
        return new RtcCommandSerializer.DeserializeResult(jUnpackLong, new UpdateDisplayLayoutV2Response(map));
    }
}

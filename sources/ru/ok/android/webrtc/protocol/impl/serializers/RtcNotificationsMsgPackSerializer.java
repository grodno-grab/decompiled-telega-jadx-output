package ru.ok.android.webrtc.protocol.impl.serializers;

import java.util.ArrayList;
import java.util.HashMap;
import org.msgpack.core.MessagePack;
import org.msgpack.core.MessageUnpacker;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.protocol.RtcFormat;
import ru.ok.android.webrtc.protocol.RtcNotification;
import ru.ok.android.webrtc.protocol.RtcNotificationSerializer;
import ru.ok.android.webrtc.protocol.exceptions.RtcNotificationSerializeException;
import ru.ok.android.webrtc.protocol.impl.utils.Hex;
import ru.ok.android.webrtc.protocol.mappings.MappingProcessor;
import ru.ok.android.webrtc.protocol.notifications.AudioActivityNotification;
import ru.ok.android.webrtc.protocol.notifications.IdMappingNotification;
import ru.ok.android.webrtc.protocol.notifications.NetworkStatusNotification;
import ru.ok.android.webrtc.protocol.notifications.SpeakerChangedNotification;
import ru.ok.android.webrtc.protocol.notifications.StalledParticipantsNotification;
import ru.ok.android.webrtc.protocol.notifications.VideoQualityUpdateNotification;
import ru.ok.android.webrtc.protocol.notifications.WatchTogetherUpdateNotification;
import ru.ok.android.webrtc.protocol.notifications.handlers.videoquality.VideoQualityUpdateNotificationParser;
import ru.ok.android.webrtc.protocol.notifications.parser.WatchTogetherUpdateNotificationParser;
import ru.ok.android.webrtc.signaling.api.SignalingProtocol;
import ru.ok.android.webrtc.videotracks.CallVideoTrackParticipantKey;

/* JADX INFO: loaded from: classes5.dex */
public class RtcNotificationsMsgPackSerializer implements RtcNotificationSerializer {
    public final MappingProcessor a;
    public final WatchTogetherUpdateNotificationParser b;
    public final VideoQualityUpdateNotificationParser c;

    public RtcNotificationsMsgPackSerializer(MappingProcessor mappingProcessor, RTCLog rTCLog) {
        this.a = mappingProcessor;
        this.b = new WatchTogetherUpdateNotificationParser(mappingProcessor, rTCLog);
        this.c = new VideoQualityUpdateNotificationParser(rTCLog);
    }

    @Override // ru.ok.android.webrtc.protocol.RtcNotificationSerializer
    public RtcNotification deserialize(byte[] bArr, RtcFormat rtcFormat) throws RtcNotificationSerializeException {
        if (bArr == null) {
            throw new RtcNotificationSerializeException(new IllegalArgumentException("Illegal 'value' value: null"));
        }
        if (rtcFormat == null) {
            throw new RtcNotificationSerializeException(new IllegalArgumentException("Illegal 'format' value: null"));
        }
        if (rtcFormat != RtcFormat.BINARY) {
            throw new RtcNotificationSerializeException(new UnsupportedOperationException("Only binary format is supported"));
        }
        try {
            MessageUnpacker messageUnpackerNewDefaultUnpacker = MessagePack.newDefaultUnpacker(bArr);
            try {
                int i = 0;
                switch (messageUnpackerNewDefaultUnpacker.unpackInt()) {
                    case 1:
                        int iUnpackMapHeader = messageUnpackerNewDefaultUnpacker.unpackMapHeader();
                        HashMap map = new HashMap();
                        while (i < iUnpackMapHeader) {
                            CallVideoTrackParticipantKey videoTrackParticipantKey = SignalingProtocol.parseVideoTrackParticipantKey(messageUnpackerNewDefaultUnpacker.unpackString());
                            int iUnpackInt = messageUnpackerNewDefaultUnpacker.unpackInt();
                            if (videoTrackParticipantKey != null) {
                                map.put(Integer.valueOf(iUnpackInt), videoTrackParticipantKey);
                            }
                            i++;
                        }
                        this.a.update(map);
                        IdMappingNotification idMappingNotification = new IdMappingNotification(map);
                        messageUnpackerNewDefaultUnpacker.close();
                        return idMappingNotification;
                    case 2:
                        int iUnpackArrayHeader = messageUnpackerNewDefaultUnpacker.unpackArrayHeader();
                        ArrayList arrayList = new ArrayList();
                        while (i < iUnpackArrayHeader) {
                            CallParticipant.ParticipantId participantIdQuery = this.a.query(messageUnpackerNewDefaultUnpacker.unpackInt());
                            if (participantIdQuery != null) {
                                arrayList.add(participantIdQuery);
                            }
                            i++;
                        }
                        AudioActivityNotification audioActivityNotification = new AudioActivityNotification(arrayList);
                        messageUnpackerNewDefaultUnpacker.close();
                        return audioActivityNotification;
                    case 3:
                        SpeakerChangedNotification speakerChangedNotification = new SpeakerChangedNotification(this.a.query(messageUnpackerNewDefaultUnpacker.unpackInt()));
                        messageUnpackerNewDefaultUnpacker.close();
                        return speakerChangedNotification;
                    case 4:
                        int iUnpackArrayHeader2 = messageUnpackerNewDefaultUnpacker.unpackArrayHeader();
                        ArrayList arrayList2 = new ArrayList();
                        while (i < iUnpackArrayHeader2) {
                            CallParticipant.ParticipantId participantIdQuery2 = this.a.query(messageUnpackerNewDefaultUnpacker.unpackInt());
                            if (participantIdQuery2 != null) {
                                arrayList2.add(participantIdQuery2);
                            }
                            i++;
                        }
                        StalledParticipantsNotification stalledParticipantsNotification = new StalledParticipantsNotification(arrayList2);
                        messageUnpackerNewDefaultUnpacker.close();
                        return stalledParticipantsNotification;
                    case 5:
                        VideoQualityUpdateNotification videoQualityUpdateNotification = this.c.parse(messageUnpackerNewDefaultUnpacker);
                        messageUnpackerNewDefaultUnpacker.close();
                        return videoQualityUpdateNotification;
                    case 6:
                        int iUnpackMapHeader2 = messageUnpackerNewDefaultUnpacker.unpackMapHeader();
                        HashMap map2 = new HashMap();
                        while (i < iUnpackMapHeader2) {
                            map2.put(this.a.query(messageUnpackerNewDefaultUnpacker.unpackInt()), Float.valueOf(messageUnpackerNewDefaultUnpacker.unpackInt() / 100.0f));
                            i++;
                        }
                        NetworkStatusNotification networkStatusNotification = new NetworkStatusNotification(map2);
                        messageUnpackerNewDefaultUnpacker.close();
                        return networkStatusNotification;
                    case 7:
                    default:
                        messageUnpackerNewDefaultUnpacker.close();
                        return null;
                    case 8:
                        WatchTogetherUpdateNotification watchTogetherUpdateNotification = this.b.parse(messageUnpackerNewDefaultUnpacker);
                        messageUnpackerNewDefaultUnpacker.close();
                        return watchTogetherUpdateNotification;
                }
            } finally {
            }
        } catch (Throwable th) {
            throw new RtcNotificationSerializeException(new IllegalArgumentException("Unable to decode notification body: " + Hex.toString(bArr), th));
        }
    }
}

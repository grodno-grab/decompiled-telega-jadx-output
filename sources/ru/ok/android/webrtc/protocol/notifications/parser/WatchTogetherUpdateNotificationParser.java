package ru.ok.android.webrtc.protocol.notifications.parser;

import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.msgpack.core.MessageUnpacker;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.protocol.mappings.MappingProcessor;
import ru.ok.android.webrtc.protocol.notifications.WatchTogetherUpdateNotification;
import ru.ok.android.webrtc.videotracks.CallVideoTrackParticipantKey;
import ru.ok.android.webrtc.watch_together.MovieStateUpdate;
import ru.ok.android.webrtc.watch_together.MovieStateUpdates;

/* JADX INFO: loaded from: classes5.dex */
public final class WatchTogetherUpdateNotificationParser {
    public final MappingProcessor a;
    public final RTCLog b;

    public WatchTogetherUpdateNotificationParser(MappingProcessor processor, RTCLog log) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(log, "log");
        this.a = processor;
        this.b = log;
    }

    public final MovieStateUpdate a(MessageUnpacker messageUnpacker) throws IOException {
        int iUnpackArrayHeader = messageUnpacker.unpackArrayHeader();
        CallVideoTrackParticipantKey callVideoTrackParticipantKey = null;
        Long lValueOf = null;
        float fUnpackFloat = 1.0f;
        boolean zUnpackBoolean = false;
        boolean zUnpackBoolean2 = false;
        for (int i = 0; i < iUnpackArrayHeader; i++) {
            if (i == 0) {
                int iUnpackInt = messageUnpacker.unpackInt();
                CallVideoTrackParticipantKey callVideoTrackParticipantKeyQueryKey = this.a.queryKey(iUnpackInt);
                if (callVideoTrackParticipantKeyQueryKey == null) {
                    throw new RuntimeException("Can't find compact id for " + iUnpackInt);
                }
                callVideoTrackParticipantKey = callVideoTrackParticipantKeyQueryKey;
            } else if (i == 1) {
                fUnpackFloat = messageUnpacker.unpackFloat();
            } else if (i == 2) {
                zUnpackBoolean = messageUnpacker.unpackBoolean();
            } else if (i != 3) {
                if (i != 4) {
                    messageUnpacker.skipValue();
                } else {
                    zUnpackBoolean2 = messageUnpacker.unpackBoolean();
                }
            } else if (messageUnpacker.getNextFormat().getValueType().isIntegerType()) {
                lValueOf = Long.valueOf(messageUnpacker.unpackLong());
            }
        }
        if (callVideoTrackParticipantKey != null) {
            return new MovieStateUpdate(callVideoTrackParticipantKey, fUnpackFloat, zUnpackBoolean, lValueOf, zUnpackBoolean2);
        }
        throw new RuntimeException("Watch together parse error");
    }

    public final WatchTogetherUpdateNotification parse(MessageUnpacker parser) throws IOException {
        Intrinsics.checkNotNullParameter(parser, "parser");
        int iUnpackArrayHeader = parser.unpackArrayHeader();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iUnpackArrayHeader; i++) {
            try {
                arrayList.add(a(parser));
            } catch (Throwable th) {
                this.b.log("WatchTogetherUpdateParser", "Can't parse video state update " + th);
            }
        }
        return new WatchTogetherUpdateNotification(new MovieStateUpdates(arrayList));
    }
}

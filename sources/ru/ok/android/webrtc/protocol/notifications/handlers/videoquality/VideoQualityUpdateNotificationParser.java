package ru.ok.android.webrtc.protocol.notifications.handlers.videoquality;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.msgpack.core.MessageUnpacker;
import org.msgpack.value.ImmutableValue;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.protocol.notifications.VideoQualityUpdateNotification;
import ru.ok.android.webrtc.video.qualityupdate.VideoQualityUpdate;

/* JADX INFO: loaded from: classes5.dex */
public final class VideoQualityUpdateNotificationParser {
    public final RTCLog a;

    public VideoQualityUpdateNotificationParser(RTCLog log) {
        Intrinsics.checkNotNullParameter(log, "log");
        this.a = log;
    }

    public final VideoQualityUpdateNotification parse(MessageUnpacker parser) throws IOException {
        Intrinsics.checkNotNullParameter(parser, "parser");
        int iUnpackArrayHeader = parser.unpackArrayHeader();
        int iUnpackInt = 0;
        int iUnpackInt2 = 0;
        int iAsInt = 0;
        for (int i = 0; i < iUnpackArrayHeader; i++) {
            if (i == 0) {
                iUnpackInt = parser.unpackInt();
            } else if (i == 1) {
                iUnpackInt2 = parser.unpackInt();
            } else if (i != 2) {
                try {
                    parser.skipValue();
                } catch (Throwable th) {
                    this.a.log("VideoQualityUpdateNotificationParser", "Can't parse VideoQualityUpdate " + th);
                    return null;
                }
            } else {
                ImmutableValue immutableValueUnpackValue = parser.unpackValue();
                if (immutableValueUnpackValue.isIntegerValue() && !immutableValueUnpackValue.isNilValue()) {
                    iAsInt = immutableValueUnpackValue.asIntegerValue().asInt();
                }
            }
        }
        return new VideoQualityUpdateNotification(new VideoQualityUpdate(iUnpackInt, iUnpackInt2, iAsInt));
    }
}

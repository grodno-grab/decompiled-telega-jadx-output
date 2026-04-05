package ru.ok.android.webrtc.protocol.commands;

import java.util.Map;
import java.util.Objects;
import ru.ok.android.webrtc.protocol.RtcResponse;

/* JADX INFO: loaded from: classes5.dex */
public class UpdateDisplayLayoutV2Response implements RtcResponse {
    public final Map participantsToErrorMap;

    public enum Error {
        UNKNOWN,
        NOT_ENOUGH_VIDEO_TRACKS
    }

    public UpdateDisplayLayoutV2Response(Map map) {
        this.participantsToErrorMap = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.participantsToErrorMap.equals(((UpdateDisplayLayoutV2Response) obj).participantsToErrorMap);
    }

    public int hashCode() {
        return Objects.hash(this.participantsToErrorMap);
    }

    public String toString() {
        return "UpdateDisplayLayoutCommandV2Response{participantsToErrorMap=" + this.participantsToErrorMap + '}';
    }
}

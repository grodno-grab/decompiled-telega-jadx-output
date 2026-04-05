package ru.ok.android.webrtc.topology;

import java.util.Map;
import org.webrtc.StatsReport;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public interface StatsObserver {

    public static class MediaTrackMapping {
        public final CallParticipant a;
        public final boolean b;

        public MediaTrackMapping(CallParticipant callParticipant, boolean z) {
            this.a = callParticipant;
            this.b = z;
        }

        public static MediaTrackMapping forAudioMix() {
            return new MediaTrackMapping(null, true);
        }

        public static MediaTrackMapping forCallParticipant(CallParticipant callParticipant) {
            return new MediaTrackMapping(callParticipant, false);
        }

        public CallParticipant getCallParticipant() {
            return this.a;
        }

        public boolean isAudioMixTrack() {
            return this.b;
        }
    }

    void onComplete(StatsReport[] statsReportArr, StatsReport[] statsReportArr2, MediaTrackMapping[] mediaTrackMappingArr, Map map, CallTopology callTopology);
}

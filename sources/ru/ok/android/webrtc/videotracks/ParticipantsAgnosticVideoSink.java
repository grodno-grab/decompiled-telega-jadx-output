package ru.ok.android.webrtc.videotracks;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
import ru.ok.android.webrtc.protocol.mappings.MappingProcessor;

/* JADX INFO: loaded from: classes5.dex */
public class ParticipantsAgnosticVideoSink implements VideoSink {
    public final Map a;
    public final MappingProcessor b;

    public ParticipantsAgnosticVideoSink(Map map, MappingProcessor mappingProcessor) {
        this.a = map;
        this.b = mappingProcessor;
    }

    @Override // org.webrtc.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        Long compactParticipantId;
        List list;
        if ((videoFrame.getRotatedWidth() > 16 || videoFrame.getRotatedHeight() > 16) && (compactParticipantId = videoFrame.getCompactParticipantId()) != null) {
            CallVideoTrackParticipantKey callVideoTrackParticipantKeyQueryKey = this.b.queryKey((int) compactParticipantId.longValue());
            if (callVideoTrackParticipantKeyQueryKey == null || (list = (List) this.a.get(callVideoTrackParticipantKeyQueryKey)) == null) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((VideoSink) it.next()).onFrame(videoFrame);
            }
        }
    }
}

package ru.ok.android.webrtc.mediarecord;

import kotlin.jvm.internal.Intrinsics;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.RtpSender;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.utils.MiscHelper;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MediaRecord {
    public final String a;
    public final MediaStream b;
    public final RTCLog c;
    public MediaSource d;
    public MediaStreamTrack e;

    public MediaRecord(String trackId, MediaStream mediaStream, RTCLog log) {
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(log, "log");
        this.a = trackId;
        this.b = mediaStream;
        this.c = log;
    }

    public abstract void afterCreateTrack(MediaStream mediaStream, MediaStreamTrack mediaStreamTrack);

    public abstract void beforeRemoveTrack(MediaStream mediaStream, MediaStreamTrack mediaStreamTrack);

    public abstract MediaSource createSource();

    public abstract MediaStreamTrack createTrack(String str, MediaSource mediaSource);

    public final boolean getEnabled() {
        MediaStreamTrack mediaStreamTrack = this.e;
        if (mediaStreamTrack != null) {
            return mediaStreamTrack.enabled();
        }
        return false;
    }

    public final RTCLog getLog() {
        return this.c;
    }

    public String getLogTag() {
        return getClass().getSimpleName();
    }

    public final MediaSource getSource() {
        return this.d;
    }

    public final MediaStreamTrack getTrack() {
        return this.e;
    }

    public final void init() {
        if (this.e != null) {
            RTCLog rTCLog = this.c;
            String logTag = getLogTag();
            Intrinsics.checkNotNullExpressionValue(logTag, "<get-logTag>(...)");
            rTCLog.log(logTag, this + ": An attempt to create track, while got one, ignore");
            return;
        }
        if (this.d != null) {
            RTCLog rTCLog2 = this.c;
            String logTag2 = getLogTag();
            Intrinsics.checkNotNullExpressionValue(logTag2, "<get-logTag>(...)");
            rTCLog2.log(logTag2, this + ": An attempt to create source, while got one, ignore");
            return;
        }
        MediaSource mediaSourceCreateSource = createSource();
        this.d = mediaSourceCreateSource;
        MediaStreamTrack mediaStreamTrackCreateTrack = mediaSourceCreateSource != null ? createTrack(this.a, mediaSourceCreateSource) : null;
        this.e = mediaStreamTrackCreateTrack;
        if (mediaStreamTrackCreateTrack != null) {
            afterCreateTrack(this.b, mediaStreamTrackCreateTrack);
        }
    }

    public void release() {
        MediaStreamTrack mediaStreamTrack = this.e;
        if (mediaStreamTrack != null) {
            beforeRemoveTrack(this.b, mediaStreamTrack);
        }
        MediaStreamTrack mediaStreamTrack2 = this.e;
        if (mediaStreamTrack2 != null) {
            mediaStreamTrack2.dispose();
            RTCLog rTCLog = this.c;
            String logTag = getLogTag();
            Intrinsics.checkNotNullExpressionValue(logTag, "<get-logTag>(...)");
            rTCLog.log(logTag, this + ": " + MiscHelper.identity2(mediaStreamTrack2) + " was disposed");
        }
        this.e = null;
        MediaSource mediaSource = this.d;
        if (mediaSource != null) {
            mediaSource.dispose();
            RTCLog rTCLog2 = this.c;
            String logTag2 = getLogTag();
            Intrinsics.checkNotNullExpressionValue(logTag2, "<get-logTag>(...)");
            rTCLog2.log(logTag2, this + ": " + MiscHelper.identity2(mediaSource) + " was disposed");
        }
        this.d = null;
    }

    public final void setEnabled(boolean z) {
        MediaStreamTrack mediaStreamTrack = this.e;
        if (mediaStreamTrack != null) {
            mediaStreamTrack.setEnabled(z);
        }
    }

    public final void updateSender(RtpSender rtpSender) {
        MediaStreamTrack mediaStreamTrack = this.e;
        if (rtpSender == null || mediaStreamTrack == null || rtpSender.track() == mediaStreamTrack) {
            return;
        }
        RTCLog rTCLog = this.c;
        String logTag = getLogTag();
        Intrinsics.checkNotNullExpressionValue(logTag, "<get-logTag>(...)");
        rTCLog.log(logTag, this + ": bind " + MiscHelper.identity2(mediaStreamTrack) + " with " + MiscHelper.identity2(rtpSender));
        rtpSender.setTrack(mediaStreamTrack, false);
    }
}

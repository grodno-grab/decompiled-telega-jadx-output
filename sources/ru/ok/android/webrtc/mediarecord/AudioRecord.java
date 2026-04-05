package ru.ok.android.webrtc.mediarecord;

import kotlin.jvm.internal.Intrinsics;
import org.webrtc.AudioSource;
import org.webrtc.AudioTrack;
import org.webrtc.MediaConstraints;
import org.webrtc.MediaStream;
import org.webrtc.PeerConnectionFactory;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: loaded from: classes5.dex */
public final class AudioRecord extends MediaRecord {
    public final PeerConnectionFactory f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioRecord(PeerConnectionFactory peerConnectionFactory, String trackId, MediaStream mediaStream, RTCLog log) {
        super(trackId, mediaStream, log);
        Intrinsics.checkNotNullParameter(peerConnectionFactory, "peerConnectionFactory");
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(log, "log");
        this.f = peerConnectionFactory;
    }

    public String toString() {
        return "OkSdkAudioRecord";
    }

    @Override // ru.ok.android.webrtc.mediarecord.MediaRecord
    public void afterCreateTrack(MediaStream mediaStream, AudioTrack track) {
        Intrinsics.checkNotNullParameter(track, "track");
        if (mediaStream != null) {
            mediaStream.addTrack(track);
        }
    }

    @Override // ru.ok.android.webrtc.mediarecord.MediaRecord
    public void beforeRemoveTrack(MediaStream mediaStream, AudioTrack track) {
        Intrinsics.checkNotNullParameter(track, "track");
        if (mediaStream != null) {
            mediaStream.removeTrack(track);
        }
    }

    @Override // ru.ok.android.webrtc.mediarecord.MediaRecord
    public AudioSource createSource() {
        AudioSource audioSourceCreateAudioSource = this.f.createAudioSource(new MediaConstraints());
        Intrinsics.checkNotNullExpressionValue(audioSourceCreateAudioSource, "createAudioSource(...)");
        return audioSourceCreateAudioSource;
    }

    @Override // ru.ok.android.webrtc.mediarecord.MediaRecord
    public AudioTrack createTrack(String trackId, AudioSource source) {
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(source, "source");
        AudioTrack audioTrackCreateAudioTrack = this.f.createAudioTrack(trackId, source);
        Intrinsics.checkNotNullExpressionValue(audioTrackCreateAudioTrack, "createAudioTrack(...)");
        return audioTrackCreateAudioTrack;
    }
}

package ru.ok.android.webrtc.stat;

import ru.ok.android.webrtc.protocol.screenshare.recv.ScreenshareRecvStat;
import ru.ok.android.webrtc.utils.AudioProcessor;

/* JADX INFO: loaded from: classes5.dex */
public final class MediaStat {
    public long a;
    public final AudioProcessor audioProcessor = new AudioProcessor();
    public final b b = new b();
    public final b c = new b();
    public long d;
    public long e;
    public long f;
    public long g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public long m;
    public long n;
    public ScreenshareRecvStat screenshareRecvStat;

    public long getAudioPacketsLost() {
        return this.e;
    }

    public long getAudioPacketsSent() {
        return this.g;
    }

    public long getAudioRtt() {
        return this.n;
    }

    public double getSentBitrate() {
        return this.b.b.a.getValue() + this.b.a.a.getValue();
    }

    public long getVideoPacketsLost() {
        return this.d;
    }

    public long getVideoPacketsSent() {
        return this.f;
    }

    public long getVideoRtt() {
        return this.m;
    }

    public void setAudioPacketsSent(long j) {
        this.g = j;
    }

    public void setAudioRtt(long j) {
        this.n = j;
    }

    public void setScreenshareRecvStat(ScreenshareRecvStat screenshareRecvStat) {
        this.screenshareRecvStat = screenshareRecvStat;
    }

    public void setVideoCodecName(String str) {
        this.k = str;
    }

    public void setVideoPacketsSent(long j) {
        this.f = j;
    }

    public void setVideoRtt(long j) {
        this.m = j;
    }
}

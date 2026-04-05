package ru.ok.android.webrtc.protocol.screenshare.recv;

import ru.ok.android.webrtc.protocol.screenshare.recv.stat.FreezeStat;

/* JADX INFO: loaded from: classes5.dex */
public class ScreenshareRecvStat {
    public final long allocatedBuffersStat;
    public final long allocatedMemStat;
    public final String codecName;
    public final long completeFramesStat;
    public final long decodeErrors;
    public final long deltaFramesEnqStat;
    public final double frameDecodeErrorEventRateMs;
    public final double frameDecodedEventRateMs;
    public final int frameHeight;
    public final double frameReceivedEventRateMs;
    public final long frameStartsRecvStat;
    public final int frameWidth;
    public final long framesDecodedStat;
    public final long framesDroppedOnEnqStat;
    public final FreezeStat freeze;
    public final String implName;
    public final long keyFramesEnqStat;
    public final double packetReceivedEventRateMs;
    public final long packetsRecvStat;
    public final long recvOdditiesStat;

    public ScreenshareRecvStat(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, double d, double d2, double d3, double d4, String str, String str2, int i, int i2, FreezeStat freezeStat) {
        this.packetsRecvStat = j;
        this.frameStartsRecvStat = j2;
        this.recvOdditiesStat = j3;
        this.completeFramesStat = j4;
        this.keyFramesEnqStat = j5;
        this.deltaFramesEnqStat = j6;
        this.framesDroppedOnEnqStat = j7;
        this.framesDecodedStat = j8;
        this.decodeErrors = j9;
        this.allocatedBuffersStat = j10;
        this.allocatedMemStat = j11;
        this.packetReceivedEventRateMs = d;
        this.frameReceivedEventRateMs = d2;
        this.frameDecodedEventRateMs = d3;
        this.frameDecodeErrorEventRateMs = d4;
        this.codecName = str;
        this.implName = str2;
        this.frameWidth = i;
        this.frameHeight = i2;
        this.freeze = freezeStat;
    }

    public String toString() {
        return "ScreenshareRecvStat{packetsRecvStat=" + this.packetsRecvStat + ", frameStartsRecvStat=" + this.frameStartsRecvStat + ", recvOdditiesStat=" + this.recvOdditiesStat + ", completeFramesStat=" + this.completeFramesStat + ", keyFramesEnqStat=" + this.keyFramesEnqStat + ", deltaFramesEnqStat=" + this.deltaFramesEnqStat + ", framesDroppedOnEnqStat=" + this.framesDroppedOnEnqStat + ", framesDecodedStat=" + this.framesDecodedStat + ", decodeErrors=" + this.decodeErrors + ", allocatedBuffersStat=" + this.allocatedBuffersStat + ", allocatedMemStat=" + this.allocatedMemStat + ", packetReceivedEventRateMs=" + this.packetReceivedEventRateMs + ", frameReceivedEventRateMs=" + this.frameReceivedEventRateMs + ", frameDecodedEventRateMs=" + this.frameDecodedEventRateMs + ", frameDecodeErrorEventRateMs=" + this.frameDecodeErrorEventRateMs + '}';
    }
}

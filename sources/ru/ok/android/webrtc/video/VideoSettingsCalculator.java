package ru.ok.android.webrtc.video;

import android.content.Context;
import android.net.ConnectivityManager;
import android.telephony.TelephonyManager;
import io.appmetrica.analytics.coreutils.internal.services.telephony.CellularNetworkTypeExtractor;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.LocalMediaStreamSource;
import ru.ok.android.webrtc.PeerVideoSettings;
import ru.ok.android.webrtc.PeerVideoSettingsBitrateTable;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.SharedPeerConnectionFactory;
import ru.ok.android.webrtc.mediarecord.ScreenShareRecord;
import ru.ok.android.webrtc.mediarecord.VideoRecord;
import ru.ok.android.webrtc.utils.MiscHelper;
import ru.ok.android.webrtc.video.qualityupdate.VideoQualityUpdate;
import ru.ok.android.webrtc.video.qualityupdate.VideoQualityUpdates;

/* JADX INFO: loaded from: classes5.dex */
public final class VideoSettingsCalculator {
    public static final Companion Companion = new Companion(null);
    public final SharedPeerConnectionFactory a;
    public final Context b;
    public final CallParams c;
    public final RTCLog d;
    public final VideoQualityUpdates e;
    public PeerVideoSettings f;
    public int g;
    public int h;
    public int i;
    public int j;

    public static final class BitRates {
        public final int a;
        public final int b;

        public BitRates(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BitRates)) {
                return false;
            }
            BitRates bitRates = (BitRates) obj;
            return this.a == bitRates.a && this.b == bitRates.b;
        }

        public final int getBitrateAudio() {
            return this.a;
        }

        public final int getBitrateVideo() {
            return this.b;
        }

        public int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
        }

        public String toString() {
            return "BitRates(bitrateAudio=" + this.a + ", bitrateVideo=" + this.b + ")";
        }
    }

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public VideoSettingsCalculator(SharedPeerConnectionFactory sharedPeerConnectionFactory, Context context, CallParams callParams, RTCLog log) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callParams, "callParams");
        Intrinsics.checkNotNullParameter(log, "log");
        this.a = sharedPeerConnectionFactory;
        this.b = context;
        this.c = callParams;
        this.d = log;
        this.e = new VideoQualityUpdates(null, 1, null);
    }

    public final int a(PeerVideoSettings peerVideoSettings, String str, boolean z) {
        int iMin;
        int bitrate;
        String str2 = "select bitrate " + (z ? "for screenshare" : "for camera") + " by videoSettings=";
        int i = z ? this.i : this.g;
        int i2 = z ? this.j : this.h;
        int iMax = Math.max(i, i2);
        int maxDimension = peerVideoSettings.getMaxDimension();
        int maxBitrateK = peerVideoSettings.getMaxBitrateK() * 1000;
        PeerVideoSettingsBitrateTable bitrateTable = peerVideoSettings.getBitrateTable();
        if (bitrateTable == null || iMax <= 0) {
            iMin = 0;
            bitrate = 0;
        } else {
            iMin = Math.min(peerVideoSettings.getMaxDimensionForBitrateTableCalc(), iMax);
            bitrate = bitrateTable.getBitrate(iMin, str);
        }
        if (bitrate > 0) {
            int iMin2 = Math.min(maxBitrateK, bitrate);
            this.d.log("VideoSettingCalculator", str2 + iMin2 + " by table; encoder=" + str + " maxDimensionForTable=" + iMin + " tableBitrate=" + bitrate + " maxBitrateSetting=" + maxBitrateK);
            return iMin2;
        }
        if (iMax <= 0 || iMax >= maxDimension) {
            this.d.log("VideoSettingCalculator", str2 + maxBitrateK + " by maxBitrateSetting");
            return maxBitrateK;
        }
        int bitrateByVideoSize = peerVideoSettings.getBitrateByVideoSize(i, i2) * 1024;
        this.d.log("VideoSettingCalculator", str2 + bitrateByVideoSize + " by videoSize=" + i + "x" + i2);
        return bitrateByVideoSize;
    }

    public final BitRates getMaxBitrates(boolean z) {
        PeerVideoSettings peerVideoSettings = this.f;
        SharedPeerConnectionFactory sharedPeerConnectionFactory = this.a;
        String lastSelectedEncoderName = sharedPeerConnectionFactory != null ? sharedPeerConnectionFactory.getLastSelectedEncoderName() : null;
        if (lastSelectedEncoderName == null) {
            lastSelectedEncoderName = CellularNetworkTypeExtractor.UNKNOWN_NETWORK_TYPE_VALUE;
        }
        Object systemService = this.b.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        Object systemService2 = this.b.getSystemService("phone");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        BitRates bitRatesCalcAudioVideoBitrates = MiscHelper.calcAudioVideoBitrates((ConnectivityManager) systemService, (TelephonyManager) systemService2, this.c.getBitrates(), this.b);
        Intrinsics.checkNotNullExpressionValue(bitRatesCalcAudioVideoBitrates, "calcAudioVideoBitrates(...)");
        int bitrateAudio = bitRatesCalcAudioVideoBitrates.getBitrateAudio();
        int bitrateVideo = bitRatesCalcAudioVideoBitrates.getBitrateVideo();
        String str = "; network maxBitrate=" + bitrateVideo;
        if (peerVideoSettings != null) {
            int iA = a(peerVideoSettings, lastSelectedEncoderName, z);
            bitrateVideo = Math.min(bitrateVideo, iA);
            str = str + "; videoSettings maxBitrate=" + iA;
        }
        VideoQualityUpdate screenShareQuality = z ? this.e.getScreenShareQuality() : this.e.getCameraQuality();
        if (screenShareQuality != null && screenShareQuality.getMaxBitrate() > 0) {
            int maxBitrate = screenShareQuality.getMaxBitrate();
            bitrateVideo = Math.min(bitrateVideo, maxBitrate);
            str = str + "; videoQualityUpdate b=" + maxBitrate;
        }
        this.d.log("VideoSettingCalculator", "getMaxBitrates() AudioBitrate=" + bitrateAudio + " VideoBitrate=" + bitrateVideo + str);
        return new BitRates(bitrateAudio, bitrateVideo);
    }

    public final VideoQualityUpdate getVideoQualityUpdateBySource(int i) {
        return this.e.getVideoQualityBySource(i);
    }

    public final void maybeUpdateEncodedFastScreenShareVideoSize(LocalMediaStreamSource.LocalMediaStream localMediaStream, PeerVideoSettings videoSettings) {
        Intrinsics.checkNotNullParameter(videoSettings, "videoSettings");
        int maxFrameRate = videoSettings.getMaxFrameRate();
        List listMutableListOf = CollectionsKt.mutableListOf(Integer.valueOf(videoSettings.getMaxDimension()));
        int i = this.i;
        int i2 = this.j;
        int iMax = Math.max(i, i2);
        int iMin = Math.min(i, i2);
        VideoQualityUpdate screenShareQuality = this.e.getScreenShareQuality();
        listMutableListOf.add(Integer.valueOf(screenShareQuality != null ? screenShareQuality.getMaxDimension() : 0));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMutableListOf) {
            if (((Number) obj).intValue() > 0) {
                arrayList.add(obj);
            }
        }
        Integer num = (Integer) CollectionsKt.minOrNull(arrayList);
        ScreenShareRecord screenShareRecord = localMediaStream != null ? localMediaStream.getScreenShareRecord() : null;
        if (screenShareRecord == null) {
            return;
        }
        if (num == null || num.intValue() >= iMax) {
            screenShareRecord.setVideoMaxDimension(iMax, iMin, maxFrameRate);
            this.d.log("VideoSettingCalculator", "select screenshare dimension: " + iMax + "x" + iMin);
            return;
        }
        int iRound = Math.round(num.intValue() * (iMin / iMax));
        screenShareRecord.setVideoMaxDimension(num.intValue(), iRound, maxFrameRate);
        this.d.log("VideoSettingCalculator", "select screenshare dimension compressed: " + num + "x" + iRound);
    }

    public final void maybeUpdateEncodedVideoSize(LocalMediaStreamSource.LocalMediaStream localMediaStream, int i) {
        List listMutableListOf = CollectionsKt.mutableListOf(Integer.valueOf(i));
        VideoRecord cameraRecord = localMediaStream != null ? localMediaStream.getCameraRecord() : null;
        if (cameraRecord == null) {
            return;
        }
        VideoQualityUpdate cameraQuality = this.e.getCameraQuality();
        listMutableListOf.add(Integer.valueOf(cameraQuality != null ? cameraQuality.getMaxDimension() : 0));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMutableListOf) {
            if (((Number) obj).intValue() > 0) {
                arrayList.add(obj);
            }
        }
        cameraRecord.restrictMaxDimension((Integer) CollectionsKt.minOrNull(arrayList));
    }

    public final void setCameraHeight(int i) {
        this.h = i;
    }

    public final void setCameraWidth(int i) {
        this.g = i;
    }

    public final void setPeerVideoSettings(PeerVideoSettings peerVideoSettings) {
        this.f = peerVideoSettings;
    }

    public final void setScreenShareHeight(int i) {
        this.j = i;
    }

    public final void setScreenShareWidth(int i) {
        this.i = i;
    }

    public final void setVideoQualityUpdate(VideoQualityUpdate update) {
        Intrinsics.checkNotNullParameter(update, "update");
        this.e.updateVideoQuality(update);
    }
}

package ru.ok.android.externcalls.sdk.stat.supportedcodecs;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.functions.Consumer;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import ru.ok.android.externcalls.sdk.api.OkApiServiceInternal;
import ru.ok.android.externcalls.sdk.api.request.ClientSupportedCodecs$Response;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.utils.PreferencesHelper;

/* JADX INFO: compiled from: SupportedCodecsStatistics.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SupportedCodecsStatistics {
    public static final SupportedCodecsStatistics INSTANCE = new SupportedCodecsStatistics();
    private static final long ONE_MONTH_IN_MS = TimeUnit.DAYS.toMillis(30);
    private static final Map CODEC_ALIASES = MapsKt.mapOf(TuplesKt.to("video/av1", "AV1"), TuplesKt.to("video/av01", "AV1"), TuplesKt.to("video/x-vnd.on2.vp8", "VP8"), TuplesKt.to("video/x-vnd.on2.vp9", "VP9"), TuplesKt.to(MediaController.VIDEO_MIME_TYPE, "H264"), TuplesKt.to("video/hevc", "H265"), TuplesKt.to("audio/opus", "OPUS"));

    private SupportedCodecsStatistics() {
    }

    public static final void tryToReport(OkApiServiceInternal okApiService, final PreferencesHelper preferencesHelper, final RTCLog rtcLog) {
        Intrinsics.checkNotNullParameter(okApiService, "okApiService");
        Intrinsics.checkNotNullParameter(preferencesHelper, "preferencesHelper");
        Intrinsics.checkNotNullParameter(rtcLog, "rtcLog");
        final long time = new Date().getTime();
        if (time - preferencesHelper.getLong("supportedCodecsLastUpdate") < ONE_MONTH_IN_MS) {
            return;
        }
        JSONObject jSONObjectBuildCodecLists = INSTANCE.buildCodecLists();
        rtcLog.log("SupportedCodecsStatistics", "Sending supported codecs " + jSONObjectBuildCodecLists);
        okApiService.sendSupportedCodecsStatistics(jSONObjectBuildCodecLists).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: ru.ok.android.externcalls.sdk.stat.supportedcodecs.SupportedCodecsStatistics.tryToReport.1
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(ClientSupportedCodecs$Response it) {
                Intrinsics.checkNotNullParameter(it, "it");
                rtcLog.log("SupportedCodecsStatistics", "Supported codecs are sent with success=" + it.getSuccess());
                if (it.getSuccess()) {
                    preferencesHelper.putLong("supportedCodecsLastUpdate", time);
                }
            }
        }, new Consumer() { // from class: ru.ok.android.externcalls.sdk.stat.supportedcodecs.SupportedCodecsStatistics.tryToReport.2
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                rtcLog.log("SupportedCodecsStatistics", "Failed to send supported codecs with error: " + it.getMessage());
            }
        });
    }

    private final JSONObject buildCodecLists() throws JSONException {
        int i = 0;
        MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Intrinsics.checkNotNull(codecInfos);
        int length = codecInfos.length;
        int i2 = 0;
        while (i2 < length) {
            MediaCodecInfo mediaCodecInfo = codecInfos[i2];
            JSONObject jSONObject2 = new JSONObject();
            String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
            if (supportedTypes != null && supportedTypes.length != 0) {
                int length2 = supportedTypes.length;
                int i3 = i;
                while (i3 < length2) {
                    String str = supportedTypes[i3];
                    String str2 = (String) CODEC_ALIASES.get(str);
                    if (str2 != null) {
                        jSONObject2.put("codec_name", str2);
                        jSONObject2.put("codec_implementation", mediaCodecInfo.getName());
                        jSONObject2.put("mime_type", str);
                        jSONObject2.put("is_encoder", mediaCodecInfo.isEncoder());
                        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
                        MediaCodecInfo.CodecProfileLevel[] profileLevels = capabilitiesForType.profileLevels;
                        Intrinsics.checkNotNullExpressionValue(profileLevels, "profileLevels");
                        int length3 = profileLevels.length;
                        int i4 = i;
                        int i5 = i4;
                        while (i4 < length3) {
                            i5 += profileLevels[i4].profile;
                            i4++;
                        }
                        jSONObject2.put("profiles", i5);
                        int i6 = Build.VERSION.SDK_INT;
                        jSONObject2.put("instance_count", capabilitiesForType.getMaxSupportedInstances());
                        if (i6 >= 29) {
                            jSONObject2.put("is_hardware", mediaCodecInfo.isHardwareAccelerated());
                        }
                        jSONArray.put(jSONObject2);
                    }
                    i3++;
                    i = 0;
                }
            }
            i2++;
            i = 0;
        }
        jSONObject.put("codecs", jSONArray);
        return jSONObject;
    }
}

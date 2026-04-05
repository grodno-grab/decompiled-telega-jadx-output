package ru.ok.android.webrtc.codecs;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import okcalls.g1;
import org.telegram.messenger.MediaController;

/* JADX INFO: loaded from: classes5.dex */
public final class CodecListEstimator {
    public final Lazy a = LazyKt.lazy(new g1(this));

    public static int a(CodecListEstimator codecListEstimator) {
        if (Build.VERSION.SDK_INT >= 29) {
            MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
            Intrinsics.checkNotNull(codecInfos);
            ArrayList arrayList = new ArrayList();
            for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                Intrinsics.checkNotNullExpressionValue(supportedTypes, "getSupportedTypes(...)");
                if (ArraysKt.contains(supportedTypes, MediaController.VIDEO_MIME_TYPE) && !mediaCodecInfo.isEncoder() && mediaCodecInfo.isHardwareAccelerated()) {
                    arrayList.add(mediaCodecInfo);
                }
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                MediaCodecInfo.CodecCapabilities capabilitiesForType = ((MediaCodecInfo) obj).getCapabilitiesForType(MediaController.VIDEO_MIME_TYPE);
                if (capabilitiesForType.getMaxSupportedInstances() > 0) {
                    return capabilitiesForType.getMaxSupportedInstances();
                }
            }
        }
        return 0;
    }

    public final int getMaxH264DecoderInstancesSupported() {
        return ((Number) this.a.getValue()).intValue();
    }
}

package ru.ok.android.webrtc.utils;

import android.content.Context;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.telephony.TelephonyManager;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.services.telephony.CellularNetworkTypeExtractor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import okcalls.i2;
import org.webrtc.CameraEnumerationAndroid;
import org.webrtc.IceCandidate;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.RTCStatistics;
import ru.ok.android.webrtc.StatKeys;
import ru.ok.android.webrtc.video.VideoSettingsCalculator;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MiscHelper {
    public static final boolean a = (Build.MANUFACTURER + " " + Build.MODEL + " " + Build.DEVICE).equalsIgnoreCase(new String[]{"HUAWEI CHM-U01 hwCHM-H"}[0]);

    public static VideoSettingsCalculator.BitRates calcAudioVideoBitrates(ConnectivityManager connectivityManager, TelephonyManager telephonyManager, CallParams.Bitrates bitrates, Context context) {
        int bitrateVideo2g;
        int bitrateAudio2g;
        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
        if (networkInfo != null && networkInfo.isConnected()) {
            bitrateVideo2g = bitrates.getBitrateVideoWifi();
            bitrateAudio2g = bitrates.getBitrateAudioWifi();
        } else if (context.checkPermission("android.permission.READ_PHONE_STATE", Process.myPid(), Process.myUid()) == 0) {
            switch (telephonyManager.getNetworkType()) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    bitrateVideo2g = bitrates.getBitrateVideo2g();
                    bitrateAudio2g = bitrates.getBitrateAudio2g();
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    bitrateVideo2g = bitrates.getBitrateVideo3g();
                    bitrateAudio2g = bitrates.getBitrateAudio3g();
                    break;
                case 13:
                default:
                    bitrateVideo2g = bitrates.getBitrateVideoLte();
                    bitrateAudio2g = bitrates.getBitrateAudioLte();
                    break;
            }
        } else {
            bitrateVideo2g = bitrates.getBitrateVideoLte();
            bitrateAudio2g = bitrates.getBitrateAudioLte();
        }
        return new VideoSettingsCalculator.BitRates(bitrateAudio2g, bitrateVideo2g);
    }

    public static Point calculateAspectRatioResolution(int i, int i2) {
        int iMax = Math.max(i, i2);
        if (iMax > 1280) {
            float f = 1280.0f / iMax;
            i = Math.round(i * f);
            i2 = Math.round(i2 * f);
        }
        return new Point(i, i2);
    }

    public static Point calculateScreenSharingDimensions(int i, int i2) {
        return (i > 1280 || i2 > 720) ? calculateAspectRatioResolution(i, i2) : new Point(i, i2);
    }

    public static String getNetworkType(ConnectivityManager connectivityManager, TelephonyManager telephonyManager) {
        String subtypeName = CellularNetworkTypeExtractor.UNKNOWN_NETWORK_TYPE_VALUE;
        if (connectivityManager != null) {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                subtypeName = activeNetworkInfo.getType() == 0 ? activeNetworkInfo.getSubtypeName() : activeNetworkInfo.getTypeName();
            }
            if (telephonyManager != null && (activeNetworkInfo == null || activeNetworkInfo.getType() != 1)) {
                return subtypeName + "." + telephonyManager.getNetworkOperatorName();
            }
        }
        return subtypeName;
    }

    public static String identity(Object obj) {
        return obj != null ? Integer.toString(System.identityHashCode(obj)) : "Ø";
    }

    public static String identity2(Object obj) {
        if (obj == null) {
            return "Ø";
        }
        return obj.getClass().getSimpleName() + '@' + System.identityHashCode(obj);
    }

    public static boolean isVideoHwAccelerationEnabled() {
        return !a;
    }

    public static void logCallSpecError(RTCStatistics rTCStatistics, String str, String str2, String str3) {
        HashMap map = new HashMap(3);
        map.put("param", str + "_" + str2);
        rTCStatistics.log(RTCStatistics.COLLECTOR_WEBRTC, StatKeys.callSpecError.value, map);
    }

    public static String secureIceCandidateSdpString(IceCandidate iceCandidate) {
        String str = iceCandidate.sdp;
        if (str == null) {
            return "";
        }
        String[] strArrSplit = str.split(" ");
        if (strArrSplit == null) {
            return iceCandidate.sdp;
        }
        StringBuilder sb = new StringBuilder();
        int i = 3;
        for (String str2 : strArrSplit) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            int iA = i2.a(i);
            if (iA != 0) {
                if (iA != 1) {
                    sb.append(str2);
                } else {
                    sb.append("9");
                }
            } else if (str2.contains(StringUtils.PROCESS_POSTFIX_DELIMITER)) {
                sb.append("::");
            } else {
                sb.append("0.0.0.0");
            }
            i = "raddr".equals(str2) ? 1 : "rport".equals(str2) ? 2 : 3;
        }
        return sb.toString();
    }

    public static CameraEnumerationAndroid.CaptureFormat selectFormat(List list, boolean z) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException();
        }
        h hVar = new h();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CameraEnumerationAndroid.CaptureFormat captureFormat = (CameraEnumerationAndroid.CaptureFormat) it.next();
            int i = captureFormat.width;
            if (i >= 500) {
                int i2 = captureFormat.height;
                if (i * i2 <= 921600) {
                    float f = i / i2;
                    if (Math.abs(f - 1.7777778f) < 0.1f) {
                        arrayList.add(captureFormat);
                    } else if (f > 1.1d && !z) {
                        arrayList2.add(captureFormat);
                    }
                }
            }
        }
        Collections.sort(arrayList, hVar);
        Collections.sort(arrayList2, hVar);
        return arrayList.size() > 0 ? (CameraEnumerationAndroid.CaptureFormat) arrayList.get(0) : arrayList2.size() > 0 ? (CameraEnumerationAndroid.CaptureFormat) arrayList2.get(0) : (CameraEnumerationAndroid.CaptureFormat) list.get(list.size() - 1);
    }

    public static void throwIfNotBgThread() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw new IllegalStateException("Background thread expected");
        }
    }

    public static void throwIfNotMainThread() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Main (UI) thread expected");
        }
    }

    public static String toYesNo(Boolean bool) {
        return bool.booleanValue() ? "yes" : "no";
    }

    public static String identity(List list) {
        if (list == null || list.isEmpty()) {
            return "[Ø]";
        }
        StringBuilder sb = new StringBuilder("[");
        boolean z = true;
        for (Object obj : list) {
            if (!z) {
                sb.append(", ");
            }
            if (obj != null) {
                sb.append(obj.getClass().getSimpleName());
                sb.append('@');
                sb.append(System.identityHashCode(obj));
            } else {
                sb.append((char) 216);
            }
            z = false;
        }
        sb.append(']');
        return sb.toString();
    }

    public static String identity(Object[] objArr) {
        if (objArr != null && objArr.length != 0) {
            StringBuilder sb = new StringBuilder("[");
            int length = objArr.length;
            boolean z = true;
            int i = 0;
            while (i < length) {
                Object obj = objArr[i];
                if (!z) {
                    sb.append(", ");
                }
                if (obj != null) {
                    sb.append(obj.getClass().getSimpleName());
                    sb.append('@');
                    sb.append(System.identityHashCode(obj));
                } else {
                    sb.append((char) 216);
                }
                i++;
                z = false;
            }
            sb.append(']');
            return sb.toString();
        }
        return "[Ø]";
    }
}

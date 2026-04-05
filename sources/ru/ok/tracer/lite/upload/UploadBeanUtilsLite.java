package ru.ok.tracer.lite.upload;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.File;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.tracer.base.builduuid.BuildUuidUtils;
import ru.ok.tracer.base.compat.PackageInfoCompat;
import ru.ok.tracer.base.compat.PackageManagerCompat;
import ru.ok.tracer.base.datetime.DateTimeUtils;
import ru.ok.tracer.base.deviceid.DeviceIdUtils;
import ru.ok.tracer.base.sessionuuuid.SessionUuidUtils;
import ru.ok.tracer.lite.TracerLibraryInfo;

/* JADX INFO: compiled from: UploadBeanUtilsLite.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class UploadBeanUtilsLite {
    public static final JSONObject composeLibUploadBean(Context context, TracerLibraryInfo libraryInfo, Date date, String str, List list) throws JSONException, PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(libraryInfo, "libraryInfo");
        PackageManager packageManager = context.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "context.packageManager");
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
        PackageInfo packageInfoCompat = PackageManagerCompat.getPackageInfoCompat(packageManager, packageName, 0);
        String hostBuildUuid = BuildUuidUtils.getHostBuildUuid(context);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("packageName", packageInfoCompat.packageName);
        jSONObject.put("versionName", packageInfoCompat.versionName);
        jSONObject.put("versionCode", PackageInfoCompat.getLongVersionCodeCompat(packageInfoCompat));
        jSONObject.put("buildUuid", hostBuildUuid);
        jSONObject.put("sessionUuid", SessionUuidUtils.getCurrentSessionUuid());
        jSONObject.put("device", Build.MODEL);
        jSONObject.put("deviceId", DeviceIdUtils.getDeviceId(context));
        jSONObject.put("vendor", Build.MANUFACTURER);
        jSONObject.put("osVersion", String.valueOf(Build.VERSION.SDK_INT));
        jSONObject.put("inBackground", !isInForeground());
        jSONObject.put("isRooted", isRooted(context));
        jSONObject.put("properties", composeProperties(date, str));
        jSONObject.put("tags", composeTags(list));
        jSONObject.put("libraryInfo", composeLibraryInfoJsonObject(libraryInfo));
        return jSONObject;
    }

    private static final JSONObject composeLibraryInfoJsonObject(TracerLibraryInfo tracerLibraryInfo) throws JSONException {
        if (tracerLibraryInfo == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("packageName", tracerLibraryInfo.getPackageName());
        jSONObject.put("versionName", tracerLibraryInfo.getVersionName());
        jSONObject.put("buildUuid", tracerLibraryInfo.getBuildUuid());
        jSONObject.put("environment", tracerLibraryInfo.getEnvironment());
        return jSONObject;
    }

    private static final JSONObject composeProperties(Date date, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (date != null) {
            jSONObject.put("date", DateTimeUtils.formatISO8601(date));
        }
        jSONObject.put("board", Build.BOARD);
        jSONObject.put("brand", Build.BRAND);
        jSONObject.put("cpuABI", TextUtils.join(", ", Build.SUPPORTED_ABIS));
        jSONObject.put("device", Build.DEVICE);
        jSONObject.put(CommonUrlParts.MANUFACTURER, Build.MANUFACTURER);
        jSONObject.put(CommonUrlParts.MODEL, Build.MODEL);
        jSONObject.put("cpuCount", String.valueOf(Runtime.getRuntime().availableProcessors()));
        jSONObject.put("osVersionSdkInt", String.valueOf(Build.VERSION.SDK_INT));
        jSONObject.put("osVersionRelease", Build.VERSION.RELEASE);
        if (str != null) {
            jSONObject.put("issueKey", str);
        }
        return jSONObject;
    }

    private static final JSONArray composeTags(List list) {
        if (list == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put((String) it.next());
        }
        return jSONArray;
    }

    private static final boolean isInForeground() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        int i = runningAppProcessInfo.importance;
        return i == 100 || i == 200;
    }

    private static final boolean isRooted(Context context) {
        boolean zIsEmulator = isEmulator(context);
        String str = Build.TAGS;
        if ((zIsEmulator || str == null || !StringsKt.contains$default((CharSequence) str, (CharSequence) "test-keys", false, 2, (Object) null)) && !new File("/system/app/Superuser.apk").exists()) {
            File file = new File("/system/xbin/su");
            if (zIsEmulator || !file.exists()) {
                return false;
            }
        }
        return true;
    }

    private static final boolean isEmulator(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        String str = Build.PRODUCT;
        return Intrinsics.areEqual("sdk", str) || Intrinsics.areEqual("google_sdk", str) || string == null;
    }
}

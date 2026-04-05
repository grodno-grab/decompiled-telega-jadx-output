package ru.ok.android.webrtc.signaling.transport;

import android.net.Uri;
import android.os.Build;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.signaling.api.EndpointParameters;

/* JADX INFO: loaded from: classes5.dex */
public abstract class EndpointParametersUtilsKt {
    public static final String createEndpointUrlWithReplaceParameters(EndpointParameters parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        ArrayList arrayList = new ArrayList();
        String userId = parameters.getUserId();
        if (userId != null) {
            arrayList.add(TuplesKt.to("userId", userId));
        }
        String token = parameters.getToken();
        if (token != null) {
            arrayList.add(TuplesKt.to("token", token));
        }
        arrayList.add(TuplesKt.to("conversationId", parameters.getConversationId()));
        if (parameters.getProtocolVersion() >= 6) {
            arrayList.add(TuplesKt.to("deviceIdx", String.valueOf(parameters.getDeviceIndex())));
        }
        Long peerId = parameters.getPeerId();
        if (peerId != null) {
            arrayList.add(TuplesKt.to("peerId", String.valueOf(peerId.longValue())));
        }
        Locale locale = parameters.getLocale();
        if (locale != null) {
            arrayList.add(TuplesKt.to(CommonUrlParts.LOCALE, locale.getLanguage()));
        }
        arrayList.add(TuplesKt.to("version", String.valueOf(parameters.getProtocolVersion())));
        arrayList.add(TuplesKt.to("capabilities", parameters.getCapabilities()));
        arrayList.add(TuplesKt.to("device", Build.MANUFACTURER + "/" + Build.MODEL));
        arrayList.add(TuplesKt.to("platform", "ANDROID"));
        arrayList.add(TuplesKt.to("clientType", parameters.getClientType()));
        arrayList.add(TuplesKt.to("appVersion", parameters.getAppVersion()));
        arrayList.add(TuplesKt.to("osVersion", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(TuplesKt.to("ispAsOrg", parameters.getIspAsOrg()));
        arrayList.add(TuplesKt.to("locCc", parameters.getLocCc()));
        arrayList.add(TuplesKt.to("locReg", parameters.getLocReg()));
        Integer ispAsNo = parameters.getIspAsNo();
        if (ispAsNo != null) {
            arrayList.add(TuplesKt.to("ispAsNo", String.valueOf(ispAsNo.intValue())));
        }
        String startUrlType = parameters.getStartUrlType();
        if (startUrlType != null) {
            arrayList.add(TuplesKt.to("tgt", startUrlType));
        }
        String compression = parameters.getCompression();
        if (compression != null) {
            arrayList.add(TuplesKt.to("compression", compression));
        }
        Uri.Builder builderBuildUpon = Uri.parse(parameters.getEndpointBaseUrl()).buildUpon();
        Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
        String string = replaceOrAppendQueryParameters(builderBuildUpon, arrayList).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final Uri.Builder replaceOrAppendQueryParameters(Uri.Builder builder, List params) {
        Object next;
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        Uri uriBuild = builder.build();
        Set<String> queryParameterNames = uriBuild.getQueryParameterNames();
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(queryParameterNames);
        for (String str : queryParameterNames) {
            List<String> queryParameters = uriBuild.getQueryParameters(str);
            Intrinsics.checkNotNullExpressionValue(queryParameters, "getQueryParameters(...)");
            for (String str2 : queryParameters) {
                Iterator it = params.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.areEqual(((Pair) next).getFirst(), str)) {
                        break;
                    }
                }
                Pair pair = (Pair) next;
                if (pair == null) {
                    arrayList.add(TuplesKt.to(str, str2));
                } else {
                    arrayList.add(TuplesKt.to(str, pair.getSecond()));
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : params) {
            if (!queryParameterNames.contains(((Pair) obj).getFirst())) {
                arrayList2.add(obj);
            }
        }
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            arrayList.add((Pair) obj2);
        }
        builder.clearQuery();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj3 = arrayList.get(i);
            i++;
            Pair pair2 = (Pair) obj3;
            builder.appendQueryParameter((String) pair2.component1(), (String) pair2.component2());
        }
        return builder;
    }
}

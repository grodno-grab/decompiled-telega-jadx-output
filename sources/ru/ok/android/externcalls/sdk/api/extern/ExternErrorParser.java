package ru.ok.android.externcalls.sdk.api.extern;

import android.text.TextUtils;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.api.core.ApiInvocationException;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: ExternErrorParser.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ExternErrorParser {
    private static final Companion Companion = new Companion(null);
    private final RTCLog log;

    public ExternErrorParser(RTCLog log) {
        Intrinsics.checkNotNullParameter(log, "log");
        this.log = log;
    }

    /* JADX INFO: compiled from: ExternErrorParser.kt */
    public static final class ErrorDescription {
        private final int errorCode;
        private final String extendedError;

        public ErrorDescription(int i, String str) {
            this.errorCode = i;
            this.extendedError = str;
        }

        public final int getErrorCode() {
            return this.errorCode;
        }

        public final String getExtendedError() {
            return this.extendedError;
        }
    }

    public final ErrorDescription parse(ApiInvocationException exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        return new ErrorDescription(parseErrorCode(exception), parseExtendedError(exception));
    }

    private final int parseErrorCode(ApiInvocationException apiInvocationException) {
        List listEmptyList;
        try {
            String errorMessage = apiInvocationException.getErrorMessage();
            if (errorMessage == null) {
                return 0;
            }
            List listSplit = new Regex(" : ").split(errorMessage, 0);
            if (!listSplit.isEmpty()) {
                ListIterator listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
            if (strArr.length < 2 || TextUtils.isEmpty(strArr[1])) {
                return 0;
            }
            return Integer.parseInt(strArr[1]);
        } catch (NumberFormatException e) {
            this.log.reportException("ExternErrorParser", "errorcode.parse.failed", e);
            return 0;
        }
    }

    private final String parseExtendedError(ApiInvocationException apiInvocationException) {
        try {
            String errorCustomJson = apiInvocationException.getErrorCustomJson();
            JSONObject jSONObject = errorCustomJson != null ? new JSONObject(errorCustomJson) : null;
            if (jSONObject != null) {
                return jSONObject.getString("extended_code");
            }
            return null;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: compiled from: ExternErrorParser.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

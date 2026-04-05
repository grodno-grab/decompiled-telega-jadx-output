package ru.ok.android.api.core;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiInvocationException;
import ru.ok.android.api.json.JsonParseException;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonReader;
import ru.ok.android.api.message.MessagePlainJsonParser;
import ru.ok.android.api.session.ApiRecreateSessionException;
import ru.ok.android.api.session.ApiSessionChangedException;

/* JADX INFO: compiled from: ApiInvocationExceptionParser.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ApiInvocationExceptionParser implements JsonParser {
    public static final ApiInvocationExceptionParser INSTANCE = new ApiInvocationExceptionParser();

    private ApiInvocationExceptionParser() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // ru.ok.android.api.json.JsonParser
    public ApiInvocationException parse(JsonReader reader) throws JsonParseException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        String strStringValue = null;
        int iIntValue = 0;
        String strStringValue2 = null;
        String strStringValue3 = null;
        String strStringValue4 = null;
        String strNullableStringValue = null;
        ApiInvocationException.ErrorPageInfo errorPage = null;
        String strNullableStringValue2 = null;
        String strName = null;
        String strJsonValue = null;
        while (reader.hasNext()) {
            String strName2 = reader.name();
            switch (strName2.hashCode()) {
                case -1125973592:
                    if (!strName2.equals("ver_redirect_url")) {
                        reader.skipValue();
                    } else {
                        strStringValue3 = reader.stringValue();
                    }
                    break;
                case -830722045:
                    if (!strName2.equals("error_field")) {
                        reader.skipValue();
                    } else {
                        strNullableStringValue = reader.nullableStringValue();
                    }
                    break;
                case -22145738:
                    if (!strName2.equals("session_key")) {
                        reader.skipValue();
                    } else {
                        strStringValue = reader.stringValue();
                    }
                    break;
                case 96784904:
                    if (!strName2.equals("error")) {
                        reader.skipValue();
                    } else {
                        strStringValue4 = reader.stringValue();
                    }
                    break;
                case 329868490:
                    if (!strName2.equals("error_msg")) {
                        reader.skipValue();
                    } else {
                        strStringValue4 = reader.stringValue();
                    }
                    break;
                case 438353305:
                    if (!strName2.equals("session_secret_key")) {
                        reader.skipValue();
                    } else {
                        strStringValue2 = reader.stringValue();
                    }
                    break;
                case 717465530:
                    if (!strName2.equals("custom_error")) {
                        reader.skipValue();
                    } else if (reader.peek() == 110) {
                        reader.skipValue();
                    } else {
                        reader.beginObject();
                        while (reader.hasNext()) {
                            strName = reader.name();
                            strJsonValue = reader.jsonValue();
                        }
                        reader.endObject();
                    }
                    break;
                case 1635686852:
                    if (!strName2.equals("error_code")) {
                        reader.skipValue();
                    } else {
                        iIntValue = reader.intValue();
                    }
                    break;
                case 1635703681:
                    if (!strName2.equals("error_data")) {
                        reader.skipValue();
                    } else {
                        strNullableStringValue2 = reader.nullableStringValue();
                    }
                    break;
                case 1636060774:
                    if (!strName2.equals("error_page")) {
                        reader.skipValue();
                    } else {
                        errorPage = readErrorPage(reader);
                    }
                    break;
                default:
                    reader.skipValue();
                    break;
            }
        }
        reader.endObject();
        if (iIntValue == 100) {
            return new ApiInvocationParamException(strStringValue4, strNullableStringValue, strNullableStringValue2, strName, strJsonValue);
        }
        if (iIntValue != 107) {
            return iIntValue != 401 ? iIntValue != 403 ? (iIntValue == 102 || iIntValue == 103) ? new ApiRecreateSessionException(iIntValue, strStringValue4) : new ApiInvocationException(iIntValue, strStringValue4, strNullableStringValue, strNullableStringValue2, strName, strJsonValue, errorPage) : new ApiCaptchaException(strStringValue4, strStringValue3, strNullableStringValue, strNullableStringValue2, strName, strJsonValue) : new ApiLoginException(strStringValue4, strNullableStringValue, strNullableStringValue2, strName, strJsonValue);
        }
        if (strStringValue == null) {
            throw new JsonParseException("No sessionKey");
        }
        if (strStringValue2 != null) {
            return new ApiSessionChangedException(strStringValue4, strStringValue, strStringValue2);
        }
        throw new JsonParseException("No sessionSecretKey");
    }

    private final ApiInvocationException.ErrorPageInfo readErrorPage(JsonReader jsonReader) {
        String strStringValue;
        int iPeek = jsonReader.peek();
        if (iPeek == 110) {
            jsonReader.skipValue();
            strStringValue = null;
        } else if (iPeek == 123) {
            jsonReader.beginObject();
            String str = null;
            while (jsonReader.hasNext()) {
                String strName = jsonReader.name();
                if (strName.hashCode() == 954925063 && strName.equals("message")) {
                    str = MessagePlainJsonParser.INSTANCE.parse(jsonReader);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            strStringValue = str;
        } else {
            strStringValue = jsonReader.stringValue();
        }
        if (strStringValue != null) {
            return new ApiInvocationException.ErrorPageInfo(strStringValue);
        }
        return null;
    }
}

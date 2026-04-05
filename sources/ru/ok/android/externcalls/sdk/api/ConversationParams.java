package ru.ok.android.externcalls.sdk.api;

import android.util.Base64;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.PeerConnection;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonReader;
import ru.ok.android.api.json.org.OrgJsonReaders;
import ru.ok.android.externcalls.sdk.log.GlobalRTCLogger;
import ru.ok.android.externcalls.sdk.rate.Question;
import ru.ok.android.externcalls.sdk.rate.RateCallData;
import ru.ok.android.util.compressor.LZ4;

/* JADX INFO: loaded from: classes5.dex */
public class ConversationParams {
    public static final JsonParser PARSER = new JsonParser() { // from class: ru.ok.android.externcalls.sdk.api.ConversationParams$$ExternalSyntheticLambda0
        @Override // ru.ok.android.api.json.JsonParser
        public final Object parse(JsonReader jsonReader) {
            return ConversationParams.parseCallParams(jsonReader);
        }
    };
    public String clientType;
    public int deviceIndex;
    public String endpoint;
    public String id;
    public boolean isP2PForbidden;
    public Integer ispAsNo;
    public String ispAsOrg;
    public String locCc;
    public String locReg;
    public RateCallData rateCallData;
    public List stunTurnServers = new ArrayList();
    public String token;
    public String wtEndpoint;

    public static ConversationParams parseCallParams(JSONObject jSONObject) {
        try {
            ConversationParams conversationParams = new ConversationParams();
            conversationParams.token = jSONObject.getString("token");
            conversationParams.deviceIndex = jSONObject.optInt("device_idx", 0);
            conversationParams.clientType = jSONObject.optString("client_type");
            conversationParams.rateCallData = parseRateCallData(jSONObject);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("turn_server");
            if (jSONObjectOptJSONObject == null) {
                GlobalRTCLogger.logException("ConversationParams", "null turn", new NullPointerException("null turn"));
            } else {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("urls");
                String strOptString = jSONObjectOptJSONObject.optString("username", null);
                String strOptString2 = jSONObjectOptJSONObject.optString("credential", null);
                if (jSONArrayOptJSONArray != null && strOptString != null && strOptString2 != null) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        conversationParams.stunTurnServers.add(PeerConnection.IceServer.builder(jSONArrayOptJSONArray.getString(i)).setUsername(strOptString).setPassword(strOptString2).createIceServer());
                    }
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("stun_server");
            if (jSONObjectOptJSONObject2 == null) {
                GlobalRTCLogger.logException("ConversationParams", "null stun", new NullPointerException("null stun"));
            } else {
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("urls");
                if (jSONArrayOptJSONArray2 != null) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        conversationParams.stunTurnServers.add(PeerConnection.IceServer.builder(jSONArrayOptJSONArray2.getString(i2)).createIceServer());
                    }
                }
            }
            conversationParams.endpoint = jSONObject.optString("endpoint");
            conversationParams.wtEndpoint = jSONObject.optString("wt_endpoint", null);
            if (jSONObject.has("isp_as_no")) {
                conversationParams.ispAsNo = Integer.valueOf(jSONObject.optInt("isp_as_no"));
            }
            conversationParams.ispAsOrg = jSONObject.optString("isp_as_org");
            conversationParams.locCc = jSONObject.optString("loc_cc");
            conversationParams.locReg = jSONObject.optString("loc_reg");
            return conversationParams;
        } catch (JSONException e) {
            GlobalRTCLogger.logException("ConversationParams", "json exception", e);
            return null;
        }
    }

    public static ConversationParams decode(String str) {
        int i;
        try {
            String[] strArrSplit = str.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
            if (strArrSplit.length < 2 || (i = Integer.parseInt(strArrSplit[0])) <= 0) {
                return null;
            }
            byte[] bArr = new byte[i];
            if (LZ4.decompress(Base64.decode(strArrSplit[1], 0), bArr) != i) {
                return null;
            }
            return parseCallParamsCompact(new JSONObject(new String(bArr)));
        } catch (Throwable th) {
            throw new RuntimeException("Error decode conversation params", th);
        }
    }

    public static RateCallData parseRateCallData(JSONObject jSONObject) throws JSONException {
        List listEmptyList;
        int iOptInt = jSONObject.optInt("max_rate_for_question", 0);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("questions");
        if (jSONArrayOptJSONArray != null) {
            listEmptyList = new ArrayList(jSONArrayOptJSONArray.length());
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                listEmptyList.add(new Question(jSONObject2.getInt("id"), jSONObject2.getString("text")));
            }
        } else {
            listEmptyList = Collections.emptyList();
        }
        return new RateCallData(iOptInt, listEmptyList);
    }

    public String toString() {
        return "ConversationParams{endpoint='" + this.endpoint + "', token='" + this.token + "', rateCallData=" + this.rateCallData + ", deviceIndex=" + this.deviceIndex + ", stunTurnServers=" + this.stunTurnServers + ", ispAsNo=" + this.ispAsNo + ", ispAsOrg='" + this.ispAsOrg + "', locCc='" + this.locCc + "', locReg='" + this.locReg + "'}";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ConversationParams parseCallParams(JsonReader jsonReader) {
        return parseCallParams(OrgJsonReaders.orgJsonObjectValue(jsonReader));
    }

    private static ConversationParams parseCallParamsCompact(JSONObject jSONObject) {
        ConversationParams conversationParams = new ConversationParams();
        try {
            conversationParams.token = jSONObject.getString("tkn");
            conversationParams.clientType = jSONObject.optString("srcp");
            String strOptString = jSONObject.optString("trne", null);
            String strOptString2 = jSONObject.optString("trnu", null);
            String strOptString3 = jSONObject.optString("trnp", null);
            if (strOptString != null && !strOptString.isEmpty() && strOptString2 != null && strOptString3 != null) {
                for (String str : strOptString.split(StringUtils.COMMA)) {
                    if (!str.isEmpty()) {
                        conversationParams.stunTurnServers.add(PeerConnection.IceServer.builder(str).setUsername(strOptString2).setPassword(strOptString3).createIceServer());
                    }
                }
            }
            String strOptString4 = jSONObject.optString("stne", null);
            if (strOptString4 != null && !strOptString4.isEmpty()) {
                for (String str2 : strOptString4.split(StringUtils.COMMA)) {
                    if (!str2.isEmpty()) {
                        conversationParams.stunTurnServers.add(PeerConnection.IceServer.builder(str2).createIceServer());
                    }
                }
            }
            conversationParams.endpoint = jSONObject.optString("wse");
            conversationParams.wtEndpoint = jSONObject.optString("wte", null);
            return conversationParams;
        } catch (JSONException e) {
            throw new RuntimeException("No token provided", e);
        }
    }
}

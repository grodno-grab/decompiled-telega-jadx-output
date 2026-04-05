package ru.ok.android.webrtc.protocol.impl.serializers;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import ru.dahl.messenger.utils.Tracker;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.layout.internal.ServerDisplayLayout;
import ru.ok.android.webrtc.layout.internal.ServerDisplayLayoutItem;
import ru.ok.android.webrtc.protocol.RtcCommand;
import ru.ok.android.webrtc.protocol.RtcCommandSerializer;
import ru.ok.android.webrtc.protocol.RtcFormat;
import ru.ok.android.webrtc.protocol.RtcResponse;
import ru.ok.android.webrtc.protocol.commands.ReportNetworkStatCommand;
import ru.ok.android.webrtc.protocol.commands.ReportPerfStatCommand;
import ru.ok.android.webrtc.protocol.commands.ReportPerfStatResponse;
import ru.ok.android.webrtc.protocol.commands.RequestAsrCommand;
import ru.ok.android.webrtc.protocol.commands.UpdateDisplayLayoutV2Command;
import ru.ok.android.webrtc.protocol.commands.UpdateDisplayLayoutV2Response;
import ru.ok.android.webrtc.protocol.exceptions.RtcCommandExecutionException;
import ru.ok.android.webrtc.protocol.exceptions.RtcCommandSerializeException;
import ru.ok.android.webrtc.signaling.api.SignalingProtocol;
import ru.ok.android.webrtc.utils.JsonUtils;
import ru.ok.android.webrtc.videotracks.CallVideoTrackParticipantKey;

/* JADX INFO: loaded from: classes5.dex */
public class RtcCommandsJsonSerializer implements RtcCommandSerializer {
    public RtcCommandsJsonSerializer(CallParams callParams) {
    }

    public static JSONObject a(long j, RtcCommand rtcCommand) throws JSONException {
        if (rtcCommand instanceof ReportPerfStatCommand) {
            ReportPerfStatCommand reportPerfStatCommand = (ReportPerfStatCommand) rtcCommand;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("framesReceived", reportPerfStatCommand.framesReceived);
            jSONObject.put("framesDecoded", reportPerfStatCommand.framesDecoded);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("sequence", j);
            jSONObject2.put("command", "report-perf-stat");
            jSONObject2.put("report", jSONObject);
            return jSONObject2;
        }
        if (!(rtcCommand instanceof UpdateDisplayLayoutV2Command)) {
            if (rtcCommand instanceof RequestAsrCommand) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("sequence", j);
                jSONObject3.put("command", "request-asr");
                jSONObject3.put("start", ((RequestAsrCommand) rtcCommand).start);
                return jSONObject3;
            }
            if (!(rtcCommand instanceof ReportNetworkStatCommand)) {
                return null;
            }
            ReportNetworkStatCommand reportNetworkStatCommand = (ReportNetworkStatCommand) rtcCommand;
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("sequence", j);
            jSONObject4.put("command", "report-network-stat");
            jSONObject4.put("timestamp", reportNetworkStatCommand.timestamp);
            jSONObject4.put("bitrate", reportNetworkStatCommand.sendBitrate);
            return jSONObject4;
        }
        UpdateDisplayLayoutV2Command updateDisplayLayoutV2Command = (UpdateDisplayLayoutV2Command) rtcCommand;
        JSONObject jSONObject5 = new JSONObject();
        for (ServerDisplayLayoutItem serverDisplayLayoutItem : updateDisplayLayoutV2Command.layouts) {
            ServerDisplayLayout layout = serverDisplayLayoutItem.getLayout();
            jSONObject5.put(SignalingProtocol.getUpdateDisplayLayoutKey(serverDisplayLayoutItem), layout.shouldStopStream() ? "ss" : "sz=" + layout.getWidth() + "x" + layout.getHeight() + ":fit=" + layout.getFit().serverValue);
        }
        JSONObject jSONObject6 = new JSONObject();
        jSONObject6.put("sequence", j);
        jSONObject6.put("command", "update-display-layout");
        jSONObject6.put("layouts", jSONObject5);
        if (updateDisplayLayoutV2Command.isSnapshot) {
            jSONObject6.put("snapshot", true);
        }
        return jSONObject6;
    }

    @Override // ru.ok.android.webrtc.protocol.RtcCommandSerializer
    public RtcCommandSerializer.DeserializeResult deserialize(byte[] bArr, RtcFormat rtcFormat) throws RtcCommandSerializeException, RtcCommandExecutionException {
        if (bArr == null) {
            throw new RtcCommandSerializeException(null, false, new IllegalArgumentException("Illegal 'value' value: null"));
        }
        if (rtcFormat == null) {
            throw new RtcCommandSerializeException(null, false, new IllegalArgumentException("Illegal 'format' value: null"));
        }
        if (rtcFormat != RtcFormat.TEXT) {
            throw new RtcCommandSerializeException(null, false, new UnsupportedOperationException("Only text format is supported"));
        }
        try {
            String str = new String(bArr);
            try {
                JSONObject jSONObject = new JSONObject(str);
                try {
                    Long lValueOf = jSONObject.has("sequence") ? Long.valueOf(jSONObject.getLong("sequence")) : null;
                    String string = jSONObject.has(Tracker.InviteAnalyticsConstants.PARAM_TYPE) ? jSONObject.getString(Tracker.InviteAnalyticsConstants.PARAM_TYPE) : null;
                    if (!"response".equals(string)) {
                        if ("error".equals(string)) {
                            throw new RtcCommandExecutionException(lValueOf, jSONObject.optBoolean("recoverable", false), jSONObject.optString("error", ""), JsonUtils.toStringMap(jSONObject));
                        }
                        return null;
                    }
                    if (lValueOf == null) {
                        throw new RtcCommandSerializeException(lValueOf, false, new IllegalArgumentException("Unable to decode response id: ".concat(str)));
                    }
                    try {
                        RtcResponse rtcResponseA = a(jSONObject);
                        if (rtcResponseA == null) {
                            return null;
                        }
                        return new RtcCommandSerializer.DeserializeResult(lValueOf.longValue(), rtcResponseA);
                    } catch (Throwable th) {
                        throw new RtcCommandSerializeException(lValueOf, false, new IllegalArgumentException("Unable to decode response body: ".concat(str), th));
                    }
                } catch (Throwable th2) {
                    throw new RtcCommandSerializeException(null, false, new IllegalArgumentException("Unable to decode response id/type: ".concat(str), th2));
                }
            } catch (Throwable th3) {
                throw new RtcCommandSerializeException(null, false, new IllegalArgumentException("Unable to decode response as json: ".concat(str), th3));
            }
        } catch (Throwable th4) {
            throw new RtcCommandSerializeException(null, false, new IllegalArgumentException("Unable to decode response as string", th4));
        }
    }

    @Override // ru.ok.android.webrtc.protocol.RtcCommandSerializer
    public RtcCommandSerializer.SerializeResult serialize(long j, RtcCommand rtcCommand) throws RtcCommandSerializeException {
        if (rtcCommand == null) {
            throw new RtcCommandSerializeException(Long.valueOf(j), false, new IllegalArgumentException("Illegal 'command' value: null"));
        }
        try {
            JSONObject jSONObjectA = a(j, rtcCommand);
            if (jSONObjectA != null) {
                return new RtcCommandSerializer.SerializeResult(jSONObjectA.toString().getBytes(), RtcFormat.TEXT);
            }
            throw new RtcCommandSerializeException(Long.valueOf(j), false, new IllegalStateException("No serializer for command: " + rtcCommand.getClass()));
        } catch (JSONException e) {
            throw new RtcCommandSerializeException(Long.valueOf(j), false, new IllegalArgumentException("Unable to serialize command: " + rtcCommand.getClass(), e));
        }
    }

    public static RtcResponse a(JSONObject jSONObject) throws JSONException {
        UpdateDisplayLayoutV2Response.Error error;
        String string = jSONObject.getString("response");
        string.getClass();
        if (string.equals("report-perf-stat")) {
            return new ReportPerfStatResponse(jSONObject.has("estimatedPerformanceIndex") ? Integer.valueOf(jSONObject.getInt("estimatedPerformanceIndex")) : null);
        }
        if (!string.equals("update-display-layout")) {
            return null;
        }
        if (jSONObject.has("errorCodeByParticipantId")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("errorCodeByParticipantId");
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                CallVideoTrackParticipantKey videoTrackParticipantKey = SignalingProtocol.parseVideoTrackParticipantKey(next);
                if (jSONObject2.getInt(next) == -1) {
                    error = UpdateDisplayLayoutV2Response.Error.NOT_ENOUGH_VIDEO_TRACKS;
                } else {
                    error = UpdateDisplayLayoutV2Response.Error.UNKNOWN;
                }
                map.put(videoTrackParticipantKey, error);
            }
            return new UpdateDisplayLayoutV2Response(map);
        }
        return new UpdateDisplayLayoutV2Response(Collections.EMPTY_MAP);
    }
}

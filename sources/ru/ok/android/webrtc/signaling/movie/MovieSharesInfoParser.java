package ru.ok.android.webrtc.signaling.movie;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.movie.Movie;
import ru.ok.android.webrtc.participant.movie.MovieId;
import ru.ok.android.webrtc.participant.movie.MovieSourceType;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;
import ru.ok.android.webrtc.signaling.util.JSONExtensionsKt;
import ru.ok.android.webrtc.watch_together.MovieStartInfo;
import ru.ok.android.webrtc.watch_together.MovieStopInfo;

/* JADX INFO: loaded from: classes5.dex */
public final class MovieSharesInfoParser {
    public final RTCLog a;

    public MovieSharesInfoParser(RTCLog logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = logger;
    }

    public static MovieStopInfo a(JSONObject jSONObject) throws JSONException {
        long j = jSONObject.getLong("movieId");
        CallParticipant.ParticipantId participantIdFromStringValue = CallParticipant.ParticipantId.fromStringValue(jSONObject.getString("initiatorId"));
        Intrinsics.checkNotNullExpressionValue(participantIdFromStringValue, "fromStringValue(...)");
        String string = jSONObject.getString("source");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        MovieSourceType movieSourceType = Intrinsics.areEqual(string, "MOVIE") ? MovieSourceType.MOVIE : Intrinsics.areEqual(string, "STREAM") ? MovieSourceType.STREAM : null;
        if (movieSourceType == null) {
            return null;
        }
        Integer numOptIntOrNull = JSONExtensionsKt.optIntOrNull(jSONObject, "roomId");
        return new MovieStopInfo(participantIdFromStringValue, numOptIntOrNull != null ? new SessionRoomId.Room(numOptIntOrNull.intValue()) : SessionRoomId.MainCall.INSTANCE, new MovieId(j), movieSourceType);
    }

    public final MovieStartInfo parseMovieInfoFromNotification(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        MovieStartInfo movieStartInfoA = null;
        try {
            JSONObject jSONObject = jsonObject.getJSONObject("movieShareInfo");
            Integer numOptIntOrNull = JSONExtensionsKt.optIntOrNull(jsonObject, "roomId");
            SessionRoomId room = numOptIntOrNull != null ? new SessionRoomId.Room(numOptIntOrNull.intValue()) : SessionRoomId.MainCall.INSTANCE;
            Intrinsics.checkNotNull(jSONObject);
            try {
                movieStartInfoA = a(jSONObject, room);
                return movieStartInfoA;
            } catch (Throwable th) {
                this.a.logException("VideoStreamsParser", "Can't parse movie", th);
                return null;
            }
        } catch (Throwable th2) {
            this.a.logException("VideoStreamsParser", "Can't parse movie", th2);
            return movieStartInfoA;
        }
    }

    public final MovieStopInfo parseMovieStopInfoFromNotification(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        try {
            return a(jsonObject);
        } catch (Throwable th) {
            this.a.logException("VideoStreamsParser", "Can't parse stop movie notification", th);
            return null;
        }
    }

    public final List parseMoviesFromParticipant(JSONObject jsonObject, SessionRoomId roomId) {
        MovieStartInfo movieStartInfoA;
        Movie movie;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        try {
            JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray("movieShareInfos");
            if (jSONArrayOptJSONArray == null) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                try {
                    movieStartInfoA = a(jSONObject, roomId);
                } catch (Throwable th) {
                    this.a.logException("VideoStreamsParser", "Can't parse movie", th);
                    movieStartInfoA = null;
                }
                if (movieStartInfoA != null && (movie = movieStartInfoA.getMovie()) != null) {
                    arrayList.add(movie);
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            this.a.logException("VideoStreamsParser", "Can't parse movies", th2);
            return CollectionsKt.emptyList();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static ru.ok.android.webrtc.watch_together.MovieStartInfo a(org.json.JSONObject r16, ru.ok.android.webrtc.sessionroom.SessionRoomId r17) throws org.json.JSONException {
        /*
            r0 = r16
            java.lang.String r1 = "movieId"
            long r1 = r0.getLong(r1)
            java.lang.String r3 = "initiatorId"
            java.lang.String r3 = r0.getString(r3)
            ru.ok.android.webrtc.participant.CallParticipant$ParticipantId r3 = ru.ok.android.webrtc.participant.CallParticipant.ParticipantId.fromStringValue(r3)
            java.lang.String r4 = "fromStringValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            java.lang.String r4 = "title"
            java.lang.String r8 = r0.getString(r4)
            java.lang.String r4 = "source"
            java.lang.String r4 = r0.getString(r4)
            java.lang.String r5 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            java.lang.String r5 = "MOVIE"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            r6 = 0
            if (r5 == 0) goto L35
            ru.ok.android.webrtc.participant.movie.MovieSourceType r4 = ru.ok.android.webrtc.participant.movie.MovieSourceType.MOVIE
        L33:
            r9 = r4
            goto L41
        L35:
            java.lang.String r5 = "STREAM"
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 == 0) goto L40
            ru.ok.android.webrtc.participant.movie.MovieSourceType r4 = ru.ok.android.webrtc.participant.movie.MovieSourceType.STREAM
            goto L33
        L40:
            r9 = r6
        L41:
            if (r9 != 0) goto L44
            return r6
        L44:
            java.lang.String r4 = "externalMovieId"
            java.lang.String r7 = r0.getString(r4)
            java.lang.String r4 = "duration"
            long r4 = r0.optLong(r4)
            r10 = 0
            int r6 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r6 > 0) goto L5a
            ru.ok.android.webrtc.participant.movie.MovieDuration$Undefined r4 = ru.ok.android.webrtc.participant.movie.MovieDuration.Undefined.INSTANCE
            r10 = r4
            goto L62
        L5a:
            ru.ok.android.webrtc.participant.movie.MovieDuration$Value r6 = new ru.ok.android.webrtc.participant.movie.MovieDuration$Value
            java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.SECONDS
            r6.<init>(r4, r10)
            r10 = r6
        L62:
            ru.ok.android.webrtc.watch_together.MovieStartInfo r4 = new ru.ok.android.webrtc.watch_together.MovieStartInfo
            ru.ok.android.webrtc.participant.movie.Movie r12 = new ru.ok.android.webrtc.participant.movie.Movie
            ru.ok.android.webrtc.participant.movie.MovieId r6 = new ru.ok.android.webrtc.participant.movie.MovieId
            r6.<init>(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r2 = "thumbnails"
            org.json.JSONArray r0 = r0.optJSONArray(r2)
            if (r0 == 0) goto Laf
            int r2 = r0.length()
            r5 = 0
        L83:
            if (r5 >= r2) goto Laf
            org.json.JSONObject r11 = r0.getJSONObject(r5)
            ru.ok.android.webrtc.participant.movie.MovieThumbnail$Quality r13 = new ru.ok.android.webrtc.participant.movie.MovieThumbnail$Quality
            java.lang.String r14 = "url"
            java.lang.String r14 = r11.optString(r14)
            java.lang.String r15 = "optString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r14, r15)
            java.lang.String r15 = "width"
            int r15 = r11.optInt(r15)
            r16 = r0
            java.lang.String r0 = "height"
            int r0 = r11.optInt(r0)
            r13.<init>(r14, r15, r0)
            r1.add(r13)
            int r5 = r5 + 1
            r0 = r16
            goto L83
        Laf:
            ru.ok.android.webrtc.participant.movie.MovieThumbnail r11 = new ru.ok.android.webrtc.participant.movie.MovieThumbnail
            r11.<init>(r1)
            r5 = r12
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r0 = r17
            r4.<init>(r3, r0, r12)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.webrtc.signaling.movie.MovieSharesInfoParser.a(org.json.JSONObject, ru.ok.android.webrtc.sessionroom.SessionRoomId):ru.ok.android.webrtc.watch_together.MovieStartInfo");
    }
}

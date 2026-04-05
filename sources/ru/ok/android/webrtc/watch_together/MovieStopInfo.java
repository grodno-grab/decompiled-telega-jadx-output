package ru.ok.android.webrtc.watch_together;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.movie.MovieId;
import ru.ok.android.webrtc.participant.movie.MovieSourceType;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: loaded from: classes5.dex */
public final class MovieStopInfo {
    public final CallParticipant.ParticipantId a;
    public final SessionRoomId b;
    public final MovieId c;
    public final MovieSourceType d;

    public MovieStopInfo(CallParticipant.ParticipantId initiatorId, SessionRoomId roomId, MovieId movieId, MovieSourceType sourceType) {
        Intrinsics.checkNotNullParameter(initiatorId, "initiatorId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(movieId, "movieId");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        this.a = initiatorId;
        this.b = roomId;
        this.c = movieId;
        this.d = sourceType;
    }

    public final CallParticipant.ParticipantId getInitiatorId() {
        return this.a;
    }

    public final MovieId getMovieId() {
        return this.c;
    }

    public final SessionRoomId getRoomId() {
        return this.b;
    }

    public final MovieSourceType getSourceType() {
        return this.d;
    }
}

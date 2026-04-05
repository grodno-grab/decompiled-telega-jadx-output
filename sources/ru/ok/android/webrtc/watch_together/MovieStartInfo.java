package ru.ok.android.webrtc.watch_together;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.movie.Movie;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: loaded from: classes5.dex */
public final class MovieStartInfo {
    public final CallParticipant.ParticipantId a;
    public final SessionRoomId b;
    public final Movie c;

    public MovieStartInfo(CallParticipant.ParticipantId initiatorId, SessionRoomId roomId, Movie movie) {
        Intrinsics.checkNotNullParameter(initiatorId, "initiatorId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(movie, "movie");
        this.a = initiatorId;
        this.b = roomId;
        this.c = movie;
    }

    public final CallParticipant.ParticipantId getInitiatorId() {
        return this.a;
    }

    public final Movie getMovie() {
        return this.c;
    }

    public final SessionRoomId getRoomId() {
        return this.b;
    }
}

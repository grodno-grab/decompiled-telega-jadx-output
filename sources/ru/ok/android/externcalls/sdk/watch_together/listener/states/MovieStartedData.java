package ru.ok.android.externcalls.sdk.watch_together.listener.states;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.webrtc.participant.movie.Movie;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: compiled from: MovieStartedData.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MovieStartedData {
    private final Movie movie;
    private final ParticipantId participant;
    private final SessionRoomId roomId;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MovieStartedData)) {
            return false;
        }
        MovieStartedData movieStartedData = (MovieStartedData) obj;
        return Intrinsics.areEqual(this.participant, movieStartedData.participant) && Intrinsics.areEqual(this.roomId, movieStartedData.roomId) && Intrinsics.areEqual(this.movie, movieStartedData.movie);
    }

    public int hashCode() {
        return (((this.participant.hashCode() * 31) + this.roomId.hashCode()) * 31) + this.movie.hashCode();
    }

    public String toString() {
        return "MovieStartedData(participant=" + this.participant + ", roomId=" + this.roomId + ", movie=" + this.movie + ")";
    }

    public MovieStartedData(ParticipantId participant, SessionRoomId roomId, Movie movie) {
        Intrinsics.checkNotNullParameter(participant, "participant");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(movie, "movie");
        this.participant = participant;
        this.roomId = roomId;
        this.movie = movie;
    }
}

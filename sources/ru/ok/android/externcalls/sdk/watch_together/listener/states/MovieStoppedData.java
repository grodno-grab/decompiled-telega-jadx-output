package ru.ok.android.externcalls.sdk.watch_together.listener.states;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.webrtc.participant.movie.MovieId;
import ru.ok.android.webrtc.participant.movie.MovieSourceType;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: compiled from: MovieStoppedData.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MovieStoppedData {
    private final MovieId movieId;
    private final ParticipantId participant;
    private final SessionRoomId roomId;
    private final MovieSourceType sourceType;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MovieStoppedData)) {
            return false;
        }
        MovieStoppedData movieStoppedData = (MovieStoppedData) obj;
        return Intrinsics.areEqual(this.participant, movieStoppedData.participant) && Intrinsics.areEqual(this.roomId, movieStoppedData.roomId) && Intrinsics.areEqual(this.movieId, movieStoppedData.movieId) && this.sourceType == movieStoppedData.sourceType;
    }

    public int hashCode() {
        return (((((this.participant.hashCode() * 31) + this.roomId.hashCode()) * 31) + this.movieId.hashCode()) * 31) + this.sourceType.hashCode();
    }

    public String toString() {
        return "MovieStoppedData(participant=" + this.participant + ", roomId=" + this.roomId + ", movieId=" + this.movieId + ", sourceType=" + this.sourceType + ")";
    }

    public MovieStoppedData(ParticipantId participant, SessionRoomId roomId, MovieId movieId, MovieSourceType sourceType) {
        Intrinsics.checkNotNullParameter(participant, "participant");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(movieId, "movieId");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        this.participant = participant;
        this.roomId = roomId;
        this.movieId = movieId;
        this.sourceType = sourceType;
    }
}

package ru.ok.android.externcalls.sdk.watch_together.listener.states;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.webrtc.participant.movie.Movie;
import ru.ok.android.webrtc.participant.movie.MoviePosition;
import ru.ok.android.webrtc.participant.movie.MovieVolume;

/* JADX INFO: compiled from: MovieState.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MovieState {
    private final boolean isMuted;
    private final boolean isPlaying;
    private final Movie movie;
    private final ParticipantId participantId;
    private final MoviePosition position;
    private final float volume;

    public /* synthetic */ MovieState(ParticipantId participantId, MoviePosition moviePosition, boolean z, float f, boolean z2, Movie movie, DefaultConstructorMarker defaultConstructorMarker) {
        this(participantId, moviePosition, z, f, z2, movie);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MovieState)) {
            return false;
        }
        MovieState movieState = (MovieState) obj;
        return Intrinsics.areEqual(this.participantId, movieState.participantId) && Intrinsics.areEqual(this.position, movieState.position) && this.isPlaying == movieState.isPlaying && MovieVolume.m18492equalsimpl0(this.volume, movieState.volume) && this.isMuted == movieState.isMuted && Intrinsics.areEqual(this.movie, movieState.movie);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.participantId.hashCode() * 31) + this.position.hashCode()) * 31) + Boolean.hashCode(this.isPlaying)) * 31) + MovieVolume.m18493hashCodeimpl(this.volume)) * 31) + Boolean.hashCode(this.isMuted)) * 31;
        Movie movie = this.movie;
        return iHashCode + (movie == null ? 0 : movie.hashCode());
    }

    public String toString() {
        return "MovieState(participantId=" + this.participantId + ", position=" + this.position + ", isPlaying=" + this.isPlaying + ", volume=" + MovieVolume.m18494toStringimpl(this.volume) + ", isMuted=" + this.isMuted + ", movie=" + this.movie + ")";
    }

    private MovieState(ParticipantId participantId, MoviePosition position, boolean z, float f, boolean z2, Movie movie) {
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        Intrinsics.checkNotNullParameter(position, "position");
        this.participantId = participantId;
        this.position = position;
        this.isPlaying = z;
        this.volume = f;
        this.isMuted = z2;
        this.movie = movie;
    }

    public final ParticipantId getParticipantId() {
        return this.participantId;
    }
}

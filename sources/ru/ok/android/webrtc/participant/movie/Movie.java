package ru.ok.android.webrtc.participant.movie;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Movie {
    public final MovieId a;
    public final String b;
    public final String c;
    public final MovieSourceType d;
    public final MovieDuration e;
    public final MovieThumbnail f;

    public Movie(MovieId movieId, String externalMovieId, String title, MovieSourceType sourceType, MovieDuration duration, MovieThumbnail thumbnail) {
        Intrinsics.checkNotNullParameter(movieId, "movieId");
        Intrinsics.checkNotNullParameter(externalMovieId, "externalMovieId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        this.a = movieId;
        this.b = externalMovieId;
        this.c = title;
        this.d = sourceType;
        this.e = duration;
        this.f = thumbnail;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Movie)) {
            return false;
        }
        Movie movie = (Movie) obj;
        return Intrinsics.areEqual(this.a, movie.a) && Intrinsics.areEqual(this.b, movie.b) && Intrinsics.areEqual(this.c, movie.c) && this.d == movie.d && Intrinsics.areEqual(this.e, movie.e) && Intrinsics.areEqual(this.f, movie.f);
    }

    public final MovieId getMovieId() {
        return this.a;
    }

    public final MovieSourceType getSourceType() {
        return this.d;
    }

    public int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "Movie(movieId=" + this.a + ", externalMovieId=" + this.b + ", title=" + this.c + ", sourceType=" + this.d + ", duration=" + this.e + ", thumbnail=" + this.f + ")";
    }
}

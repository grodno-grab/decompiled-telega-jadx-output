package ru.ok.android.webrtc.participant.movie;

/* JADX INFO: loaded from: classes5.dex */
public final class MovieId {
    public final long a;

    public MovieId(long j) {
        this.a = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MovieId) && this.a == ((MovieId) obj).a;
    }

    public final long getId() {
        return this.a;
    }

    public int hashCode() {
        return Long.hashCode(this.a);
    }

    public String toString() {
        return "MovieId(id=" + this.a + ")";
    }
}

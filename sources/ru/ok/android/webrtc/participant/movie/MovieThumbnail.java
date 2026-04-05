package ru.ok.android.webrtc.participant.movie;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okcalls.x0;

/* JADX INFO: loaded from: classes5.dex */
public final class MovieThumbnail {
    public final List a;

    public static final class Quality {
        public final String a;
        public final int b;
        public final int c;

        public Quality(String link, int i, int i2) {
            Intrinsics.checkNotNullParameter(link, "link");
            this.a = link;
            this.b = i;
            this.c = i2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Quality)) {
                return false;
            }
            Quality quality = (Quality) obj;
            return Intrinsics.areEqual(this.a, quality.a) && this.b == quality.b && this.c == quality.c;
        }

        public int hashCode() {
            return Integer.hashCode(this.c) + x0.a(this.b, this.a.hashCode() * 31, 31);
        }

        public String toString() {
            return "Quality(link=" + this.a + ", width=" + this.b + ", height=" + this.c + ")";
        }
    }

    public MovieThumbnail(List qualities) {
        Intrinsics.checkNotNullParameter(qualities, "qualities");
        this.a = qualities;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MovieThumbnail) && Intrinsics.areEqual(this.a, ((MovieThumbnail) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "MovieThumbnail(qualities=" + this.a + ")";
    }
}

package ru.ok.android.webrtc.media_options.internal;

import java.util.EnumMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.media_options.MediaOption;
import ru.ok.android.webrtc.media_options.MediaOptionState;
import ru.ok.android.webrtc.media_options.MediaOptions;

/* JADX INFO: loaded from: classes5.dex */
public final class MutableMediaOptions {
    public MediaOptionState a;
    public MediaOptionState b;
    public MediaOptionState c;
    public MediaOptionState d;

    public MutableMediaOptions() {
        this(null, null, null, null, 15, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MutableMediaOptions)) {
            return false;
        }
        MutableMediaOptions mutableMediaOptions = (MutableMediaOptions) obj;
        return this.a == mutableMediaOptions.a && this.b == mutableMediaOptions.b && this.c == mutableMediaOptions.c && this.d == mutableMediaOptions.d;
    }

    public final MediaOptionState getAudioState() {
        return this.a;
    }

    public final Map getDiff(MutableMediaOptions other) {
        Intrinsics.checkNotNullParameter(other, "other");
        EnumMap enumMap = new EnumMap(MediaOption.class);
        MediaOptionState mediaOptionState = this.a;
        if (mediaOptionState != other.a) {
            enumMap.put(MediaOption.AUDIO, mediaOptionState);
        }
        MediaOptionState mediaOptionState2 = this.b;
        if (mediaOptionState2 != other.b) {
            enumMap.put(MediaOption.VIDEO, mediaOptionState2);
        }
        MediaOptionState mediaOptionState3 = this.c;
        if (mediaOptionState3 != other.c) {
            enumMap.put(MediaOption.SCREEN_SHARING, mediaOptionState3);
        }
        MediaOptionState mediaOptionState4 = this.d;
        if (mediaOptionState4 != other.d) {
            enumMap.put(MediaOption.MOVIE_SHARING, mediaOptionState4);
        }
        return enumMap;
    }

    public final MediaOptionState getMovieSharingState() {
        return this.d;
    }

    public final MediaOptionState getScreenshareState() {
        return this.c;
    }

    public final MediaOptionState getVideoState() {
        return this.b;
    }

    public int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final void setAudioState(MediaOptionState mediaOptionState) {
        Intrinsics.checkNotNullParameter(mediaOptionState, "<set-?>");
        this.a = mediaOptionState;
    }

    public final void setMovieSharingState(MediaOptionState mediaOptionState) {
        Intrinsics.checkNotNullParameter(mediaOptionState, "<set-?>");
        this.d = mediaOptionState;
    }

    public final void setScreenshareState(MediaOptionState mediaOptionState) {
        Intrinsics.checkNotNullParameter(mediaOptionState, "<set-?>");
        this.c = mediaOptionState;
    }

    public final void setVideoState(MediaOptionState mediaOptionState) {
        Intrinsics.checkNotNullParameter(mediaOptionState, "<set-?>");
        this.b = mediaOptionState;
    }

    public final Map toMap() {
        EnumMap enumMap = new EnumMap(MediaOption.class);
        enumMap.put(MediaOption.AUDIO, this.a);
        enumMap.put(MediaOption.VIDEO, this.b);
        enumMap.put(MediaOption.SCREEN_SHARING, this.c);
        enumMap.put(MediaOption.MOVIE_SHARING, this.d);
        return enumMap;
    }

    public final MediaOptions toMediaOptions() {
        return new MediaOptions(this.a, this.b, this.c, this.d);
    }

    public String toString() {
        return "MutableMediaOptions(audioState=" + this.a + ", videoState=" + this.b + ", screenshareState=" + this.c + ", movieSharingState=" + this.d + ")";
    }

    public MutableMediaOptions(MediaOptionState audioState, MediaOptionState videoState, MediaOptionState screenshareState, MediaOptionState movieSharingState) {
        Intrinsics.checkNotNullParameter(audioState, "audioState");
        Intrinsics.checkNotNullParameter(videoState, "videoState");
        Intrinsics.checkNotNullParameter(screenshareState, "screenshareState");
        Intrinsics.checkNotNullParameter(movieSharingState, "movieSharingState");
        this.a = audioState;
        this.b = videoState;
        this.c = screenshareState;
        this.d = movieSharingState;
    }

    public /* synthetic */ MutableMediaOptions(MediaOptionState mediaOptionState, MediaOptionState mediaOptionState2, MediaOptionState mediaOptionState3, MediaOptionState mediaOptionState4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MediaOptionState.UNMUTED : mediaOptionState, (i & 2) != 0 ? MediaOptionState.UNMUTED : mediaOptionState2, (i & 4) != 0 ? MediaOptionState.UNMUTED : mediaOptionState3, (i & 8) != 0 ? MediaOptionState.UNMUTED : mediaOptionState4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MutableMediaOptions(MutableMediaOptions other) {
        this(other.a, other.b, other.c, other.d);
        Intrinsics.checkNotNullParameter(other, "other");
    }
}

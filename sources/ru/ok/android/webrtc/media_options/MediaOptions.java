package ru.ok.android.webrtc.media_options;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaOptions.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MediaOptions {
    private final MediaOptionState audioState;
    private final MediaOptionState movieSharingState;
    private final MediaOptionState screenshareState;
    private final MediaOptionState videoState;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaOptions)) {
            return false;
        }
        MediaOptions mediaOptions = (MediaOptions) obj;
        return this.audioState == mediaOptions.audioState && this.videoState == mediaOptions.videoState && this.screenshareState == mediaOptions.screenshareState && this.movieSharingState == mediaOptions.movieSharingState;
    }

    public int hashCode() {
        return (((((this.audioState.hashCode() * 31) + this.videoState.hashCode()) * 31) + this.screenshareState.hashCode()) * 31) + this.movieSharingState.hashCode();
    }

    public String toString() {
        return "MediaOptions(audioState=" + this.audioState + ", videoState=" + this.videoState + ", screenshareState=" + this.screenshareState + ", movieSharingState=" + this.movieSharingState + ")";
    }

    public MediaOptions(MediaOptionState audioState, MediaOptionState videoState, MediaOptionState screenshareState, MediaOptionState movieSharingState) {
        Intrinsics.checkNotNullParameter(audioState, "audioState");
        Intrinsics.checkNotNullParameter(videoState, "videoState");
        Intrinsics.checkNotNullParameter(screenshareState, "screenshareState");
        Intrinsics.checkNotNullParameter(movieSharingState, "movieSharingState");
        this.audioState = audioState;
        this.videoState = videoState;
        this.screenshareState = screenshareState;
        this.movieSharingState = movieSharingState;
    }

    public final MediaOptionState getAudioState() {
        return this.audioState;
    }

    public final MediaOptionState getVideoState() {
        return this.videoState;
    }

    public final MediaOptionState getScreenshareState() {
        return this.screenshareState;
    }

    public final MediaOptionState getMovieSharingState() {
        return this.movieSharingState;
    }
}

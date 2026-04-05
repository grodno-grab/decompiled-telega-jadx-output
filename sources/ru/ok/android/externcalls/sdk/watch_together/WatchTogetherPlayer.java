package ru.ok.android.externcalls.sdk.watch_together;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import ru.ok.android.externcalls.sdk.watch_together.listener.states.MovieStates;
import ru.ok.android.webrtc.participant.movie.MovieId;

/* JADX INFO: compiled from: WatchTogetherPlayer.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface WatchTogetherPlayer {
    MovieStates getMovieStates();

    void stop(MovieId movieId, Function0 function0, Function1 function1);

    static /* synthetic */ void stop$default(WatchTogetherPlayer watchTogetherPlayer, MovieId movieId, Function0 function0, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stop");
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        watchTogetherPlayer.stop(movieId, function0, function1);
    }
}

package ru.ok.android.externcalls.sdk.watch_together.internal.listener;

import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.externcalls.sdk.watch_together.listener.states.MovieStartedData;
import ru.ok.android.externcalls.sdk.watch_together.listener.states.MovieState;
import ru.ok.android.externcalls.sdk.watch_together.listener.states.MovieStates;
import ru.ok.android.externcalls.sdk.watch_together.listener.states.MovieStoppedData;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.movie.Movie;
import ru.ok.android.webrtc.participant.movie.MovieId;
import ru.ok.android.webrtc.participant.movie.MoviePosition;
import ru.ok.android.webrtc.participant.movie.MovieSourceType;
import ru.ok.android.webrtc.participant.movie.MovieSourceTypeExtensionsKt;
import ru.ok.android.webrtc.participant.movie.MovieVolume;
import ru.ok.android.webrtc.videotracks.VideoTrackType;
import ru.ok.android.webrtc.watch_together.MovieStartInfo;
import ru.ok.android.webrtc.watch_together.MovieStateUpdate;
import ru.ok.android.webrtc.watch_together.MovieStateUpdates;
import ru.ok.android.webrtc.watch_together.MovieStopInfo;

/* JADX INFO: compiled from: WatchTogetherListenerManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class WatchTogetherListenerManagerImpl implements WatchTogetherListenerManager {
    private final CopyOnWriteArraySet listeners;
    private final Handler mainHandler;
    private volatile MovieStates movieStates;
    private final ParticipantStore participantsStorage;

    public WatchTogetherListenerManagerImpl(ParticipantStore participantsStorage) {
        Intrinsics.checkNotNullParameter(participantsStorage, "participantsStorage");
        this.participantsStorage = participantsStorage;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.movieStates = new MovieStates(MapsKt.emptyMap());
        this.listeners = new CopyOnWriteArraySet();
    }

    public final void onVideoStarted(MovieStartInfo startInfo) {
        Intrinsics.checkNotNullParameter(startInfo, "startInfo");
        ConversationParticipant byInternal = this.participantsStorage.getByInternal(startInfo.getInitiatorId());
        if (byInternal != null) {
            Movie movie = startInfo.getMovie();
            ParticipantId externalId = byInternal.getExternalId();
            MovieStates movieStates = this.movieStates;
            Map mutableMap = MapsKt.toMutableMap(this.movieStates.getStates());
            MovieId movieId = movie.getMovieId();
            Intrinsics.checkNotNull(externalId);
            mutableMap.put(movieId, new MovieState(externalId, MoviePosition.Undefined.INSTANCE, true, MovieVolume.Companion.m18495getMUTED_pGdNCs(), true, movie, null));
            Unit unit = Unit.INSTANCE;
            this.movieStates = movieStates.copy(mutableMap);
            ParticipantId externalId2 = byInternal.getExternalId();
            Intrinsics.checkNotNullExpressionValue(externalId2, "getExternalId(...)");
            new MovieStartedData(externalId2, startInfo.getRoomId(), movie);
            Iterator it = this.listeners.iterator();
            if (it.hasNext()) {
                WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
                throw null;
            }
        }
    }

    public final void onVideoStatesUpdatedChanged(MovieStateUpdates updates) {
        Intrinsics.checkNotNullParameter(updates, "updates");
        updateState(updates);
        sendActualStateToAll();
    }

    public final void onVideoStopped(MovieStopInfo stopInfo) {
        Intrinsics.checkNotNullParameter(stopInfo, "stopInfo");
        Map mutableMap = MapsKt.toMutableMap(this.movieStates.getStates());
        MovieState movieState = (MovieState) mutableMap.remove(stopInfo.getMovieId());
        this.movieStates = this.movieStates.copy(mutableMap);
        if (movieState != null) {
            new MovieStoppedData(movieState.getParticipantId(), stopInfo.getRoomId(), stopInfo.getMovieId(), stopInfo.getSourceType());
            Iterator it = this.listeners.iterator();
            if (it.hasNext()) {
                WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
                throw null;
            }
        }
    }

    @Override // ru.ok.android.externcalls.sdk.watch_together.internal.listener.WatchTogetherListenerManager
    public MovieStates getMovieStates() {
        return this.movieStates;
    }

    private final void sendActualStateToAll() {
        Iterator it = this.listeners.iterator();
        if (it.hasNext()) {
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            throw null;
        }
    }

    private final void updateState(MovieStateUpdates movieStateUpdates) {
        Object next;
        HashMap map = new HashMap();
        for (MovieStateUpdate movieStateUpdate : movieStateUpdates.getUpdates()) {
            ParticipantStore participantStore = this.participantsStorage;
            CallParticipant.ParticipantId participantId = movieStateUpdate.getTrackKey().getParticipantId();
            Intrinsics.checkNotNullExpressionValue(participantId, "getParticipantId(...)");
            ConversationParticipant byInternal = participantStore.getByInternal(participantId);
            if (byInternal != null) {
                ParticipantId externalId = byInternal.getExternalId();
                MovieId movieId = movieStateUpdate.getTrackKey().getMovieId();
                if (movieId == null) {
                    continue;
                } else {
                    VideoTrackType type = movieStateUpdate.getTrackKey().getType();
                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                    MovieSourceType movieSourceType = MovieSourceTypeExtensionsKt.toMovieSourceType(type);
                    if (movieSourceType == null) {
                        continue;
                    } else {
                        List movies = byInternal.getMovies();
                        Intrinsics.checkNotNullExpressionValue(movies, "getMovies(...)");
                        Iterator it = movies.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            Movie movie = (Movie) next;
                            if (movie.getSourceType() == movieSourceType && Intrinsics.areEqual(movie.getMovieId(), movieId)) {
                                break;
                            }
                        }
                        Movie movie2 = (Movie) next;
                        Intrinsics.checkNotNull(externalId);
                        map.put(movieId, new MovieState(externalId, getPosition(movieStateUpdate.getPosition()), !movieStateUpdate.isPaused(), MovieVolume.m18491constructorimpl(movieStateUpdate.getVolume()), movieStateUpdate.isMuted(), movie2, null));
                        if (!this.movieStates.getStates().containsKey(movieId) && movie2 != null) {
                            new MovieStartedData(externalId, this.participantsStorage.getActiveRoomId(), movie2);
                            Iterator it2 = this.listeners.iterator();
                            if (it2.hasNext()) {
                                WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it2.next());
                                throw null;
                            }
                        }
                    }
                }
            }
        }
        this.movieStates = this.movieStates.copy(map);
    }

    private final MoviePosition getPosition(Long l) {
        if (l == null || l.longValue() < 0) {
            return MoviePosition.Undefined.INSTANCE;
        }
        return new MoviePosition.Defined(l.longValue(), TimeUnit.SECONDS);
    }
}

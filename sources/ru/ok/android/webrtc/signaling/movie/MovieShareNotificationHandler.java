package ru.ok.android.webrtc.signaling.movie;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ru.ok.android.webrtc.CallEvents;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.CallParticipants;
import ru.ok.android.webrtc.participant.movie.Movie;
import ru.ok.android.webrtc.participant.update.ParticipantAddOrUpdateParams;
import ru.ok.android.webrtc.watch_together.MovieStartInfo;
import ru.ok.android.webrtc.watch_together.MovieStopInfo;

/* JADX INFO: loaded from: classes5.dex */
public final class MovieShareNotificationHandler {
    public final CallParticipants a;
    public final MovieSharesInfoParser b;
    public final Function2 c;

    public MovieShareNotificationHandler(CallParticipants callParticipants, MovieSharesInfoParser movieSharesInfoParser, Function2 eventSender) {
        Intrinsics.checkNotNullParameter(callParticipants, "callParticipants");
        Intrinsics.checkNotNullParameter(movieSharesInfoParser, "movieSharesInfoParser");
        Intrinsics.checkNotNullParameter(eventSender, "eventSender");
        this.a = callParticipants;
        this.b = movieSharesInfoParser;
        this.c = eventSender;
    }

    public final void handleMovieShareStarted(JSONObject notification) {
        CallParticipant participant;
        Intrinsics.checkNotNullParameter(notification, "notification");
        MovieStartInfo movieInfoFromNotification = this.b.parseMovieInfoFromNotification(notification);
        if (movieInfoFromNotification == null || (participant = this.a.getParticipant(movieInfoFromNotification.getInitiatorId())) == null) {
            return;
        }
        List movies = participant.getMovies();
        Intrinsics.checkNotNullExpressionValue(movies, "getMovies(...)");
        CallParticipants.addOrUpdate$default(this.a, new ParticipantAddOrUpdateParams.Builder(movieInfoFromNotification.getInitiatorId()).setMovies(CollectionsKt.plus(movies, movieInfoFromNotification.getMovie())).build(), null, 2, null);
        this.c.invoke(CallEvents.WATCH_TOGETHER_START, movieInfoFromNotification);
    }

    public final void handleMovieShareStopped(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        MovieStopInfo movieStopInfoFromNotification = this.b.parseMovieStopInfoFromNotification(notification);
        if (movieStopInfoFromNotification == null) {
            return;
        }
        CallParticipant participant = this.a.getParticipant(movieStopInfoFromNotification.getInitiatorId());
        if (participant != null) {
            List movies = participant.getMovies();
            Intrinsics.checkNotNullExpressionValue(movies, "getMovies(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : movies) {
                Movie movie = (Movie) obj;
                if (!Intrinsics.areEqual(movie.getMovieId(), movieStopInfoFromNotification.getMovieId()) || movie.getSourceType() != movieStopInfoFromNotification.getSourceType()) {
                    arrayList.add(obj);
                }
            }
            CallParticipants.addOrUpdate$default(this.a, new ParticipantAddOrUpdateParams.Builder(movieStopInfoFromNotification.getInitiatorId()).setMovies(arrayList).build(), null, 2, null);
        }
        this.c.invoke(CallEvents.WATCH_TOGETHER_STOP, movieStopInfoFromNotification);
    }
}

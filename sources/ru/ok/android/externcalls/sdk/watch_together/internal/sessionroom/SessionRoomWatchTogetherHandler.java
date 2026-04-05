package ru.ok.android.externcalls.sdk.watch_together.internal.sessionroom;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.externcalls.sdk.watch_together.WatchTogetherPlayer;
import ru.ok.android.externcalls.sdk.watch_together.listener.states.MovieState;
import ru.ok.android.webrtc.listeners.CallSessionRoomsListener;
import ru.ok.android.webrtc.participant.movie.MovieId;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: compiled from: SessionRoomWatchTogetherHandler.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SessionRoomWatchTogetherHandler implements CallSessionRoomsListener {
    private SessionRoomId roomId;
    private final ParticipantStore store;
    private final WatchTogetherPlayer watchTogetherManager;

    public SessionRoomWatchTogetherHandler(ParticipantStore store, WatchTogetherPlayer watchTogetherManager) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(watchTogetherManager, "watchTogetherManager");
        this.store = store;
        this.watchTogetherManager = watchTogetherManager;
        this.roomId = SessionRoomId.MainCall.INSTANCE;
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomsListener
    public void onCurrentParticipantActiveRoomChanged(CallSessionRoomsListener.ActiveRoomChangedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!Intrinsics.areEqual(this.roomId, params.getRoomId())) {
            stopWatchTogetherForMe();
        }
        this.roomId = params.getRoomId();
    }

    private final void stopWatchTogetherForMe() {
        for (Map.Entry entry : this.watchTogetherManager.getMovieStates().getStates().entrySet()) {
            MovieId movieId = (MovieId) entry.getKey();
            ParticipantId participantId = ((MovieState) entry.getValue()).getParticipantId();
            ConversationParticipant me2 = this.store.getMe();
            if (Intrinsics.areEqual(participantId, me2 != null ? me2.getExternalId() : null)) {
                WatchTogetherPlayer.stop$default(this.watchTogetherManager, movieId, null, null, 6, null);
            }
        }
    }
}

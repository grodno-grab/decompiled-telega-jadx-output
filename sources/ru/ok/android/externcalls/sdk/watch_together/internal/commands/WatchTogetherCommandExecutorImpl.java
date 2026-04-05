package ru.ok.android.externcalls.sdk.watch_together.internal.commands;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.exceptions.ConversationNotPreparedException;
import ru.ok.android.externcalls.sdk.signaling.SignalingProvider;
import ru.ok.android.externcalls.sdk.watch_together.WatchTogetherError;
import ru.ok.android.externcalls.sdk.watch_together.exceptions.WatchTogetherException;
import ru.ok.android.webrtc.participant.movie.MovieId;
import ru.ok.android.webrtc.signaling.api.Signaling;
import ru.ok.android.webrtc.signaling.api.SignalingProtocol;
import ru.ok.android.webrtc.signaling.command.SignalingCommand;

/* JADX INFO: compiled from: WatchTogetherCommandExecutorImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class WatchTogetherCommandExecutorImpl implements WatchTogetherCommandsExecutor {
    private final Function0 mediaOptionsDelegate;
    private final SignalingProvider signalingProvider;

    public WatchTogetherCommandExecutorImpl(SignalingProvider signalingProvider, Function0 mediaOptionsDelegate) {
        Intrinsics.checkNotNullParameter(signalingProvider, "signalingProvider");
        Intrinsics.checkNotNullParameter(mediaOptionsDelegate, "mediaOptionsDelegate");
        this.signalingProvider = signalingProvider;
        this.mediaOptionsDelegate = mediaOptionsDelegate;
    }

    @Override // ru.ok.android.externcalls.sdk.watch_together.internal.commands.WatchTogetherCommandsExecutor
    public void stop(MovieId movieId, final Function0 function0, final Function1 function1) throws JSONException {
        Intrinsics.checkNotNullParameter(movieId, "movieId");
        Signaling signalingOrPassExceptionToOnError = getSignalingOrPassExceptionToOnError(function1);
        if (signalingOrPassExceptionToOnError == null) {
            return;
        }
        SignalingCommand signalingCommandCreateRemoveMovieCommand = SignalingProtocol.createRemoveMovieCommand(movieId.getId());
        Intrinsics.checkNotNullExpressionValue(signalingCommandCreateRemoveMovieCommand, "createRemoveMovieCommand(...)");
        signalingOrPassExceptionToOnError.send(signalingCommandCreateRemoveMovieCommand, new Signaling.Listener() { // from class: ru.ok.android.externcalls.sdk.watch_together.internal.commands.WatchTogetherCommandExecutorImpl$$ExternalSyntheticLambda0
            @Override // ru.ok.android.webrtc.signaling.api.Signaling.Listener
            public final void onResponse(JSONObject jSONObject) {
                WatchTogetherCommandExecutorImpl.stop$lambda$2(function0, jSONObject);
            }
        }, new Signaling.Listener() { // from class: ru.ok.android.externcalls.sdk.watch_together.internal.commands.WatchTogetherCommandExecutorImpl$$ExternalSyntheticLambda1
            @Override // ru.ok.android.webrtc.signaling.api.Signaling.Listener
            public final void onResponse(JSONObject jSONObject) {
                WatchTogetherCommandExecutorImpl.stop$lambda$3(this.f$0, function1, jSONObject);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stop$lambda$2(Function0 function0, JSONObject jSONObject) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stop$lambda$3(WatchTogetherCommandExecutorImpl this$0, Function1 function1, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(jSONObject);
        this$0.parseErrorResponse("stop", jSONObject, function1);
    }

    private final Signaling getSignalingOrPassExceptionToOnError(Function1 function1) {
        Signaling signaling = this.signalingProvider.getSignaling();
        if (signaling != null) {
            return signaling;
        }
        if (function1 == null) {
            return null;
        }
        function1.invoke(new ConversationNotPreparedException());
        return null;
    }

    private final void parseErrorResponse(String str, JSONObject jSONObject, Function1 function1) {
        String strOptString = jSONObject.optString("error");
        WatchTogetherError watchTogetherError = (Intrinsics.areEqual(strOptString, "movie-limit-exceeded") || Intrinsics.areEqual(strOptString, "movie-not-found")) ? WatchTogetherError.LIMIT_EXCEEDED : WatchTogetherError.UNKNOWN_ERROR;
        WatchTogetherError watchTogetherError2 = watchTogetherError;
        if (function1 != null) {
            function1.invoke(new WatchTogetherException(watchTogetherError2, "Error response for " + str + " command " + jSONObject, null, 4, null));
        }
    }
}

package ru.ok.android.externcalls.sdk.factory;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.events.ConversationEventsListener;
import ru.ok.android.externcalls.sdk.factory.BaseCallParams;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.sdk.api.TokenProvider;
import ru.ok.android.sdk.api.token.ApiTokenInfoProvider;
import ru.ok.android.webrtc.CapturedFrameInterceptor;
import ru.ok.android.webrtc.OKCameraCapturer;

/* JADX INFO: compiled from: AnswerCallParams.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AnswerCallParams extends BaseCallParams {
    private final boolean answerAsContact;
    private final String conversationId;
    private final String conversationParams;
    private final ParticipantId opponentId;
    private final ApiTokenInfoProvider tokenInfoProvider;
    private final TokenProvider tokenProvider;

    public /* synthetic */ AnswerCallParams(String str, ParticipantId participantId, boolean z, TokenProvider tokenProvider, ApiTokenInfoProvider apiTokenInfoProvider, String str2, ParticipantId participantId2, boolean z2, CapturedFrameInterceptor capturedFrameInterceptor, ConversationEventsListener conversationEventsListener, Function1 function1, Function1 function12, OKCameraCapturer.Factory factory, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, participantId, z, tokenProvider, apiTokenInfoProvider, str2, participantId2, z2, capturedFrameInterceptor, conversationEventsListener, function1, function12, factory, str3);
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final ParticipantId getOpponentId() {
        return this.opponentId;
    }

    public final boolean getAnswerAsContact() {
        return this.answerAsContact;
    }

    public final TokenProvider getTokenProvider() {
        return this.tokenProvider;
    }

    public final ApiTokenInfoProvider getTokenInfoProvider() {
        return this.tokenInfoProvider;
    }

    public final String getConversationParams() {
        return this.conversationParams;
    }

    private AnswerCallParams(String str, ParticipantId participantId, boolean z, TokenProvider tokenProvider, ApiTokenInfoProvider apiTokenInfoProvider, String str2, ParticipantId participantId2, boolean z2, CapturedFrameInterceptor capturedFrameInterceptor, ConversationEventsListener conversationEventsListener, Function1 function1, Function1 function12, OKCameraCapturer.Factory factory, String str3) {
        super(participantId2, conversationEventsListener, function1, function12, z2, capturedFrameInterceptor, factory, str3);
        this.conversationId = str;
        this.opponentId = participantId;
        this.answerAsContact = z;
        this.tokenProvider = tokenProvider;
        this.tokenInfoProvider = apiTokenInfoProvider;
        this.conversationParams = str2;
    }

    /* JADX INFO: compiled from: AnswerCallParams.kt */
    public static final class Builder extends BaseCallParams.Builder {
        private boolean answerAsContact;
        private String conversationId;
        private String conversationParams;
        private ParticipantId opponentId;
        private ApiTokenInfoProvider tokenInfoProvider;
        private TokenProvider tokenProvider;

        public final Builder setConversationId(String conversationId) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            this.conversationId = conversationId;
            return this;
        }

        public final Builder setOpponentId(ParticipantId opponentId) {
            Intrinsics.checkNotNullParameter(opponentId, "opponentId");
            this.opponentId = opponentId;
            return this;
        }

        public AnswerCallParams build() {
            String str = this.conversationId;
            if (str == null) {
                throw new IllegalArgumentException("Conversation id is required");
            }
            ParticipantId participantId = this.opponentId;
            if (participantId == null) {
                throw new IllegalArgumentException("Opponent id is required");
            }
            ParticipantId myId = getMyId();
            if (myId == null) {
                throw new IllegalArgumentException("Caller id is required");
            }
            Function1 onPrepared = getOnPrepared();
            if (onPrepared == null) {
                throw new IllegalArgumentException("onPrepared callback is required");
            }
            Function1 onError = getOnError();
            if (onError == null) {
                throw new IllegalArgumentException("onError callback is required");
            }
            ConversationEventsListener eventListener = getEventListener();
            boolean shouldStartWithVideo = getShouldStartWithVideo();
            boolean z = this.answerAsContact;
            getFrameInterceptor();
            return new AnswerCallParams(str, participantId, z, this.tokenProvider, this.tokenInfoProvider, this.conversationParams, myId, shouldStartWithVideo, null, eventListener, onPrepared, onError, getCameraCapturerFactory(), getFieldTrials(), null);
        }
    }
}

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

/* JADX INFO: compiled from: StartCallParams.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class StartCallParams extends BaseCallParams {
    private final Long chatId;
    private final boolean isWaitingForAdminEnabled;
    private final boolean isWatchTogetherEnabledForAll;
    private final ParticipantId opponentId;
    private final String payload;
    private final ApiTokenInfoProvider tokenInfoProvider;
    private final TokenProvider tokenProvider;

    public /* synthetic */ StartCallParams(ParticipantId participantId, String str, TokenProvider tokenProvider, ApiTokenInfoProvider apiTokenInfoProvider, Long l, boolean z, boolean z2, ParticipantId participantId2, Function1 function1, Function1 function12, CapturedFrameInterceptor capturedFrameInterceptor, ConversationEventsListener conversationEventsListener, OKCameraCapturer.Factory factory, boolean z3, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(participantId, str, tokenProvider, apiTokenInfoProvider, l, z, z2, participantId2, function1, function12, capturedFrameInterceptor, conversationEventsListener, factory, z3, str2);
    }

    public final ParticipantId getOpponentId() {
        return this.opponentId;
    }

    public final String getPayload() {
        return this.payload;
    }

    public final TokenProvider getTokenProvider() {
        return this.tokenProvider;
    }

    public final ApiTokenInfoProvider getTokenInfoProvider() {
        return this.tokenInfoProvider;
    }

    public final Long getChatId() {
        return this.chatId;
    }

    public final boolean isWatchTogetherEnabledForAll() {
        return this.isWatchTogetherEnabledForAll;
    }

    public final boolean isWaitingForAdminEnabled() {
        return this.isWaitingForAdminEnabled;
    }

    private StartCallParams(ParticipantId participantId, String str, TokenProvider tokenProvider, ApiTokenInfoProvider apiTokenInfoProvider, Long l, boolean z, boolean z2, ParticipantId participantId2, Function1 function1, Function1 function12, CapturedFrameInterceptor capturedFrameInterceptor, ConversationEventsListener conversationEventsListener, OKCameraCapturer.Factory factory, boolean z3, String str2) {
        super(participantId2, conversationEventsListener, function1, function12, z3, capturedFrameInterceptor, factory, str2);
        this.opponentId = participantId;
        this.payload = str;
        this.tokenProvider = tokenProvider;
        this.tokenInfoProvider = apiTokenInfoProvider;
        this.chatId = l;
        this.isWatchTogetherEnabledForAll = z;
        this.isWaitingForAdminEnabled = z2;
    }

    /* JADX INFO: compiled from: StartCallParams.kt */
    public static final class Builder extends BaseCallParams.Builder {
        private Long chatId;
        private boolean isWaitingForAdminEnabled;
        private boolean isWatchTogetherEnabledForAll;
        private ParticipantId opponentId;
        private String payload;
        private ApiTokenInfoProvider tokenInfoProvider;
        private TokenProvider tokenProvider;

        public final Builder setOpponentId(ParticipantId opponentId) {
            Intrinsics.checkNotNullParameter(opponentId, "opponentId");
            this.opponentId = opponentId;
            return this;
        }

        public StartCallParams build() {
            if (this.chatId == null && this.opponentId == null) {
                throw new IllegalArgumentException("target should exist: userId, callId or groupId");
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
            boolean shouldStartWithVideo = getShouldStartWithVideo();
            boolean z = this.isWaitingForAdminEnabled;
            ConversationEventsListener eventListener = getEventListener();
            ParticipantId participantId = this.opponentId;
            Long l = this.chatId;
            String str = this.payload;
            getFrameInterceptor();
            return new StartCallParams(participantId, str, this.tokenProvider, this.tokenInfoProvider, l, this.isWatchTogetherEnabledForAll, z, myId, onPrepared, onError, null, eventListener, getCameraCapturerFactory(), shouldStartWithVideo, getFieldTrials(), null);
        }
    }
}

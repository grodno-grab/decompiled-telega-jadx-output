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

/* JADX INFO: compiled from: JoinByLinkParams.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class JoinByLinkParams extends BaseCallParams {
    private final String link;
    private final String payload;
    private final ApiTokenInfoProvider tokenInfoProvider;
    private final TokenProvider tokenProvider;

    public /* synthetic */ JoinByLinkParams(String str, TokenProvider tokenProvider, ApiTokenInfoProvider apiTokenInfoProvider, String str2, ParticipantId participantId, Function1 function1, Function1 function12, boolean z, ConversationEventsListener conversationEventsListener, CapturedFrameInterceptor capturedFrameInterceptor, OKCameraCapturer.Factory factory, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, tokenProvider, apiTokenInfoProvider, str2, participantId, function1, function12, z, conversationEventsListener, capturedFrameInterceptor, factory, str3);
    }

    public final String getLink() {
        return this.link;
    }

    public final TokenProvider getTokenProvider() {
        return this.tokenProvider;
    }

    public final ApiTokenInfoProvider getTokenInfoProvider() {
        return this.tokenInfoProvider;
    }

    public final String getPayload() {
        return this.payload;
    }

    private JoinByLinkParams(String str, TokenProvider tokenProvider, ApiTokenInfoProvider apiTokenInfoProvider, String str2, ParticipantId participantId, Function1 function1, Function1 function12, boolean z, ConversationEventsListener conversationEventsListener, CapturedFrameInterceptor capturedFrameInterceptor, OKCameraCapturer.Factory factory, String str3) {
        super(participantId, conversationEventsListener, function1, function12, z, capturedFrameInterceptor, factory, str3);
        this.link = str;
        this.tokenProvider = tokenProvider;
        this.tokenInfoProvider = apiTokenInfoProvider;
        this.payload = str2;
    }

    /* JADX INFO: compiled from: JoinByLinkParams.kt */
    public static final class Builder extends BaseCallParams.Builder {
        private String link;
        private String payload;
        private ApiTokenInfoProvider tokenInfoProvider;
        private TokenProvider tokenProvider;

        public final Builder setTokenInfoProvider(ApiTokenInfoProvider apiTokenInfoProvider) {
            this.tokenInfoProvider = apiTokenInfoProvider;
            return this;
        }

        public final Builder setLink(String link) {
            Intrinsics.checkNotNullParameter(link, "link");
            this.link = link;
            return this;
        }

        public JoinByLinkParams build() {
            String str = this.link;
            if (str == null) {
                throw new IllegalArgumentException("Link is required");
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
            getFrameInterceptor();
            return new JoinByLinkParams(str, this.tokenProvider, this.tokenInfoProvider, this.payload, myId, onPrepared, onError, shouldStartWithVideo, eventListener, null, getCameraCapturerFactory(), getFieldTrials(), null);
        }
    }
}

package ru.ok.android.externcalls.sdk.factory;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.events.ConversationEventsListener;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.webrtc.CapturedFrameInterceptor;
import ru.ok.android.webrtc.OKCameraCapturer;

/* JADX INFO: compiled from: BaseCallParams.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseCallParams {
    private final OKCameraCapturer.Factory cameraCapturerFactory;
    private final ConversationEventsListener eventListener;
    private final String fieldTrials;
    private final ParticipantId myId;
    private final Function1 onError;
    private final Function1 onPrepared;
    private final boolean shouldStartWithVideo;

    public final CapturedFrameInterceptor getFrameInterceptor() {
        return null;
    }

    protected BaseCallParams(ParticipantId myId, ConversationEventsListener conversationEventsListener, Function1 onPrepared, Function1 onError, boolean z, CapturedFrameInterceptor capturedFrameInterceptor, OKCameraCapturer.Factory factory, String str) {
        Intrinsics.checkNotNullParameter(myId, "myId");
        Intrinsics.checkNotNullParameter(onPrepared, "onPrepared");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.myId = myId;
        this.eventListener = conversationEventsListener;
        this.onPrepared = onPrepared;
        this.onError = onError;
        this.shouldStartWithVideo = z;
        this.cameraCapturerFactory = factory;
        this.fieldTrials = str;
    }

    public final ParticipantId getMyId() {
        return this.myId;
    }

    public final ConversationEventsListener getEventListener() {
        return this.eventListener;
    }

    public final Function1 getOnPrepared() {
        return this.onPrepared;
    }

    public final Function1 getOnError() {
        return this.onError;
    }

    public final boolean getShouldStartWithVideo() {
        return this.shouldStartWithVideo;
    }

    public final OKCameraCapturer.Factory getCameraCapturerFactory() {
        return this.cameraCapturerFactory;
    }

    public final String getFieldTrials() {
        return this.fieldTrials;
    }

    /* JADX INFO: compiled from: BaseCallParams.kt */
    public static abstract class Builder {
        private OKCameraCapturer.Factory cameraCapturerFactory;
        private ConversationEventsListener eventListener;
        private String fieldTrials;
        private ParticipantId myId;
        private Function1 onError;
        private Function1 onPrepared;
        private boolean shouldStartWithVideo;

        protected final CapturedFrameInterceptor getFrameInterceptor() {
            return null;
        }

        protected final ParticipantId getMyId() {
            return this.myId;
        }

        protected final ConversationEventsListener getEventListener() {
            return this.eventListener;
        }

        protected final OKCameraCapturer.Factory getCameraCapturerFactory() {
            return this.cameraCapturerFactory;
        }

        protected final Function1 getOnPrepared() {
            return this.onPrepared;
        }

        protected final Function1 getOnError() {
            return this.onError;
        }

        protected final boolean getShouldStartWithVideo() {
            return this.shouldStartWithVideo;
        }

        protected final String getFieldTrials() {
            return this.fieldTrials;
        }

        public final Builder setMyId(ParticipantId callerId) {
            Intrinsics.checkNotNullParameter(callerId, "callerId");
            this.myId = callerId;
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of ru.ok.android.externcalls.sdk.factory.BaseCallParams.Builder");
            return this;
        }

        public final Builder setEventListener(ConversationEventsListener eventListener) {
            Intrinsics.checkNotNullParameter(eventListener, "eventListener");
            this.eventListener = eventListener;
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of ru.ok.android.externcalls.sdk.factory.BaseCallParams.Builder");
            return this;
        }

        public Builder setOnPrepared(Function1 onPrepared) {
            Intrinsics.checkNotNullParameter(onPrepared, "onPrepared");
            this.onPrepared = onPrepared;
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of ru.ok.android.externcalls.sdk.factory.BaseCallParams.Builder");
            return this;
        }

        public final Builder setOnError(Function1 onError) {
            Intrinsics.checkNotNullParameter(onError, "onError");
            this.onError = onError;
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of ru.ok.android.externcalls.sdk.factory.BaseCallParams.Builder");
            return this;
        }

        public final Builder setStartWithVideo(boolean z) {
            this.shouldStartWithVideo = z;
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of ru.ok.android.externcalls.sdk.factory.BaseCallParams.Builder");
            return this;
        }
    }
}

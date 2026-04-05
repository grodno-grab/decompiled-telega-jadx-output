package ru.ok.android.externcalls.sdk.video.internal;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.VideoSink;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.layout.ConversationVideoTrackParticipantKey;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.externcalls.sdk.renderer.ConversationRenderers;
import ru.ok.android.externcalls.sdk.video.VideoRenderManager;
import ru.ok.android.webrtc.Call;
import ru.ok.android.webrtc.DelayedVideoRendererSource;
import ru.ok.android.webrtc.opengl.CallOpenGLRenderer;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.videotracks.CallVideoTrackParticipantKey;
import ru.ok.android.webrtc.videotracks.VideoTrackType;

/* JADX INFO: compiled from: VideoRenderManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class VideoRenderManagerImpl implements VideoRenderManager, DelayedVideoRendererSource {
    private final HashMap cache;
    private final Call call;
    private final ConversationRenderers conversationRenderers;
    private final Function0 state;
    private final ParticipantStore store;

    /* JADX INFO: compiled from: VideoRenderManagerImpl.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VideoTrackType.values().length];
            try {
                iArr[VideoTrackType.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VideoTrackType.SCREEN_CAPTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VideoTrackType.MOVIE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VideoTrackType.STREAM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VideoTrackType.ANIMOJI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // ru.ok.android.webrtc.DelayedVideoRendererSource
    public boolean isEnabled() {
        return true;
    }

    public VideoRenderManagerImpl(Function0 state, Call call, ConversationRenderers conversationRenderers, ParticipantStore store) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(conversationRenderers, "conversationRenderers");
        Intrinsics.checkNotNullParameter(store, "store");
        this.state = state;
        this.call = call;
        this.conversationRenderers = conversationRenderers;
        this.store = store;
        this.cache = new HashMap();
    }

    @Override // ru.ok.android.externcalls.sdk.video.VideoRenderManager
    public CallOpenGLRenderer getCallRenderer() {
        if (this.state.invoke() != Conversation.State.Finished) {
            return this.call.displayRenderer;
        }
        return null;
    }

    @Override // ru.ok.android.externcalls.sdk.video.VideoRenderManager
    public void setRenderers(ConversationVideoTrackParticipantKey key, List list) {
        Intrinsics.checkNotNullParameter(key, "key");
        ParticipantStore participantStore = this.store;
        ParticipantId participantId = key.getParticipantId();
        Intrinsics.checkNotNullExpressionValue(participantId, "getParticipantId(...)");
        ConversationParticipant conversationParticipant = participantStore.get(participantId);
        if (conversationParticipant == null || !conversationParticipant.isUseable()) {
            return;
        }
        CallVideoTrackParticipantKey.Builder type = new CallVideoTrackParticipantKey.Builder().setType(key.getType());
        CallParticipant.ParticipantId participantId2 = conversationParticipant.getCallParticipant().getParticipantId();
        Intrinsics.checkNotNull(participantId2);
        CallVideoTrackParticipantKey callVideoTrackParticipantKeyBuild = type.setParticipantId(participantId2).setMovieId(key.getMovieId()).build();
        this.conversationRenderers.setRenderers(key, list);
        if (conversationParticipant == this.store.getMe()) {
            Intrinsics.checkNotNull(callVideoTrackParticipantKeyBuild);
            setRenderersForMe(callVideoTrackParticipantKeyBuild, list);
        } else {
            Intrinsics.checkNotNull(callVideoTrackParticipantKeyBuild);
            setRenderersForOthers(callVideoTrackParticipantKeyBuild, list);
        }
    }

    @Override // ru.ok.android.webrtc.DelayedVideoRendererSource
    public Map getRemoteVideoRenderers(CallParticipant.ParticipantId participantId) {
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        Map map = (Map) this.cache.get(participantId);
        return map == null ? MapsKt.emptyMap() : map;
    }

    private final void setRenderersForMe(CallVideoTrackParticipantKey callVideoTrackParticipantKey, List list) {
        int i = WhenMappings.$EnumSwitchMapping$0[callVideoTrackParticipantKey.getType().ordinal()];
        if (i == 1) {
            List list2 = list;
            this.call.setLocalVideoRenderer((list2 == null || list2.isEmpty()) ? null : (VideoSink) list.get(0));
        } else if (i != 2) {
            if (i == 3 || i == 4) {
                setRenderers(callVideoTrackParticipantKey, list);
                this.call.setRemoteVideoRenderers(callVideoTrackParticipantKey, list);
            } else {
                if (i == 5) {
                    this.call.setLocalAnimojiRenderers(list);
                    return;
                }
                throw new RuntimeException("Unknown track type");
            }
        }
    }

    private final void setRenderersForOthers(CallVideoTrackParticipantKey callVideoTrackParticipantKey, List list) {
        setRenderers(callVideoTrackParticipantKey, list);
        this.call.setRemoteVideoRenderers(callVideoTrackParticipantKey, list);
    }

    private final void setRenderers(CallVideoTrackParticipantKey callVideoTrackParticipantKey, List list) {
        HashMap map = this.cache;
        CallParticipant.ParticipantId participantId = callVideoTrackParticipantKey.getParticipantId();
        Intrinsics.checkNotNullExpressionValue(participantId, "getParticipantId(...)");
        Object map2 = map.get(participantId);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(participantId, map2);
        }
        ((Map) map2).put(callVideoTrackParticipantKey, list);
    }
}

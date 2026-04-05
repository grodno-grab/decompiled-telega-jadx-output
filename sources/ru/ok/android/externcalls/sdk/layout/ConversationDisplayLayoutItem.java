package ru.ok.android.externcalls.sdk.layout;

import ru.ok.android.webrtc.layout.VideoDisplayLayout;

/* JADX INFO: loaded from: classes5.dex */
public final class ConversationDisplayLayoutItem {
    private final VideoDisplayLayout layout;
    private final ConversationVideoTrackParticipantKey videoTrackParticipantKey;

    public ConversationDisplayLayoutItem(ConversationVideoTrackParticipantKey conversationVideoTrackParticipantKey, VideoDisplayLayout videoDisplayLayout) {
        this.videoTrackParticipantKey = conversationVideoTrackParticipantKey;
        this.layout = videoDisplayLayout;
    }

    public ConversationVideoTrackParticipantKey getVideoTrackParticipantKey() {
        return this.videoTrackParticipantKey;
    }

    public VideoDisplayLayout getLayout() {
        return this.layout;
    }
}

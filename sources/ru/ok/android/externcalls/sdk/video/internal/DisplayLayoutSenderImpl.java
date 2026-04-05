package ru.ok.android.externcalls.sdk.video.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.layout.ConversationDisplayLayoutItem;
import ru.ok.android.externcalls.sdk.video.DisplayLayoutSender;
import ru.ok.android.webrtc.layout.CallDisplayLayoutItem;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.videotracks.CallVideoTrackParticipantKey;
import ru.ok.android.webrtc.videotracks.VideoTrackType;

/* JADX INFO: compiled from: DisplayLayoutSenderImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DisplayLayoutSenderImpl implements DisplayLayoutSender {
    private final Function1 sender;
    private final Function1 store;

    public DisplayLayoutSenderImpl(Function1 store, Function1 sender) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(sender, "sender");
        this.store = store;
        this.sender = sender;
    }

    @Override // ru.ok.android.externcalls.sdk.video.DisplayLayoutSender
    public void sendDisplayLayouts(Collection items) {
        CallParticipant.ParticipantId participantId;
        Intrinsics.checkNotNullParameter(items, "items");
        ArrayList arrayList = new ArrayList();
        Iterator it = items.iterator();
        while (it.hasNext()) {
            ConversationDisplayLayoutItem conversationDisplayLayoutItem = (ConversationDisplayLayoutItem) it.next();
            VideoTrackType type = conversationDisplayLayoutItem.getVideoTrackParticipantKey().getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            ParticipantId participantId2 = conversationDisplayLayoutItem.getVideoTrackParticipantKey().getParticipantId();
            Intrinsics.checkNotNullExpressionValue(participantId2, "getParticipantId(...)");
            ConversationParticipant conversationParticipant = (ConversationParticipant) this.store.invoke(participantId2);
            if (conversationParticipant != null && conversationParticipant.isUseable() && (participantId = conversationParticipant.getCallParticipant().getParticipantId()) != null) {
                arrayList.add(new CallDisplayLayoutItem(new CallVideoTrackParticipantKey.Builder().setParticipantId(participantId).setType(type).setMovieId(conversationDisplayLayoutItem.getVideoTrackParticipantKey().getMovieId()).build(), conversationDisplayLayoutItem.getLayout()));
            }
        }
        this.sender.invoke(arrayList);
    }
}

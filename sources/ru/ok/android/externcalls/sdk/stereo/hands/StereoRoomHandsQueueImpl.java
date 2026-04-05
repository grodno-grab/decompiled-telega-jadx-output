package ru.ok.android.externcalls.sdk.stereo.hands;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.stereo.internal.command.StereoRoomCommandExecutor;
import ru.ok.android.externcalls.sdk.stereo.internal.listener.StereoRoomListenerManagerImpl;
import ru.ok.android.externcalls.sdk.stereo.listener.StereoRoomManagerListener;
import ru.ok.android.webrtc.chatroom.CallWaitingRoomEvent;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: compiled from: StereoRoomHandsQueueImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class StereoRoomHandsQueueImpl {
    private final StereoRoomCommandExecutor commandExecutor;
    private final Function1 getExternalId;
    private final HashMap handQueue;
    private boolean hasMore;
    private final Function2 idsResolverHelper;
    private final StereoRoomListenerManagerImpl listenersManager;
    private final TimeProvider timeProvider;
    private int totalCount;

    public StereoRoomHandsQueueImpl(StereoRoomCommandExecutor commandExecutor, Function2 idsResolverHelper, Function1 getExternalId, StereoRoomListenerManagerImpl listenersManager, TimeProvider timeProvider) {
        Intrinsics.checkNotNullParameter(commandExecutor, "commandExecutor");
        Intrinsics.checkNotNullParameter(idsResolverHelper, "idsResolverHelper");
        Intrinsics.checkNotNullParameter(getExternalId, "getExternalId");
        Intrinsics.checkNotNullParameter(listenersManager, "listenersManager");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.commandExecutor = commandExecutor;
        this.idsResolverHelper = idsResolverHelper;
        this.getExternalId = getExternalId;
        this.listenersManager = listenersManager;
        this.timeProvider = timeProvider;
        this.handQueue = new HashMap();
        this.hasMore = true;
    }

    public List getQueue() {
        HashMap map = this.handQueue;
        ArrayList arrayList = new ArrayList();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            StereoHandQueueItem stereoHandQueueItem = (StereoHandQueueItem) ((Map.Entry) it.next()).getValue();
            if (stereoHandQueueItem != null) {
                arrayList.add(stereoHandQueueItem);
            }
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: ru.ok.android.externcalls.sdk.stereo.hands.StereoRoomHandsQueueImpl$getQueue$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.compareValues(Long.valueOf(((StereoHandQueueItem) obj).getAddedTs()), Long.valueOf(((StereoHandQueueItem) obj2).getAddedTs()));
            }
        });
    }

    public final void onHandUp(final CallWaitingRoomEvent.HandUp event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.idsResolverHelper.invoke(CollectionsKt.plus((Collection) event.getAddedParticipantIds(), (Iterable) event.getRemovedParticipantIds()), new Function0() { // from class: ru.ok.android.externcalls.sdk.stereo.hands.StereoRoomHandsQueueImpl.onHandUp.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m18478invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m18478invoke() {
                List removedParticipantIds = event.getRemovedParticipantIds();
                StereoRoomHandsQueueImpl stereoRoomHandsQueueImpl = this;
                Iterator it = removedParticipantIds.iterator();
                while (it.hasNext()) {
                    ParticipantId participantId = (ParticipantId) stereoRoomHandsQueueImpl.getExternalId.invoke((CallParticipant.ParticipantId) it.next());
                    if (participantId != null) {
                        stereoRoomHandsQueueImpl.participantHandChanged(new StereoHandQueueItem(participantId, stereoRoomHandsQueueImpl.timeProvider.utcTimeMs()), false);
                    }
                }
                List addedParticipantIds = event.getAddedParticipantIds();
                StereoRoomHandsQueueImpl stereoRoomHandsQueueImpl2 = this;
                Iterator it2 = addedParticipantIds.iterator();
                while (it2.hasNext()) {
                    ParticipantId participantId2 = (ParticipantId) stereoRoomHandsQueueImpl2.getExternalId.invoke((CallParticipant.ParticipantId) it2.next());
                    if (participantId2 != null) {
                        stereoRoomHandsQueueImpl2.participantHandChanged(new StereoHandQueueItem(participantId2, stereoRoomHandsQueueImpl2.timeProvider.utcTimeMs()), true);
                    }
                }
                this.totalCount = event.getTotalCount();
                this.notifyHandsStatusChanged();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void participantHandChanged(StereoHandQueueItem stereoHandQueueItem, boolean z) {
        if (z) {
            this.handQueue.put(stereoHandQueueItem.getParticipantId(), stereoHandQueueItem);
        } else {
            this.handQueue.remove(stereoHandQueueItem.getParticipantId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyHandsStatusChanged() {
        this.listenersManager.onHandStatusChange(new StereoRoomManagerListener.HandStatusUpdated(this.totalCount, getQueue()));
    }
}

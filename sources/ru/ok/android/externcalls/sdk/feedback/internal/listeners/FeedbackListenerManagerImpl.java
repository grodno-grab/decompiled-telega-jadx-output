package ru.ok.android.externcalls.sdk.feedback.internal.listeners;

import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.feedback.ParticipantFeedback;
import ru.ok.android.externcalls.sdk.id.IdMappingWrapper;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.id.mapping.IdMappingResolver;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.webrtc.feedback.CallFeedback;
import ru.ok.android.webrtc.listeners.CallFeedbackListener;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: compiled from: FeedbackListenerManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class FeedbackListenerManagerImpl implements FeedbackListenerManager, CallFeedbackListener {
    private HashMap activeFeedback;
    private final Conversation conversation;
    private final LinkedList generations;
    private final IdMappingResolver idMappingResolver;
    private final IdMappingWrapper idMappingWrapper;
    private final CopyOnWriteArraySet listeners;
    private final Handler mainHandler;
    private final ParticipantStore store;
    private long timeout;

    public FeedbackListenerManagerImpl(Conversation conversation, ParticipantStore store, IdMappingResolver idMappingResolver, IdMappingWrapper idMappingWrapper) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(idMappingResolver, "idMappingResolver");
        Intrinsics.checkNotNullParameter(idMappingWrapper, "idMappingWrapper");
        this.conversation = conversation;
        this.store = store;
        this.idMappingResolver = idMappingResolver;
        this.idMappingWrapper = idMappingWrapper;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.listeners = new CopyOnWriteArraySet();
        this.activeFeedback = new HashMap();
        this.timeout = 10000L;
        this.generations = new LinkedList();
    }

    /* JADX INFO: compiled from: FeedbackListenerManagerImpl.kt */
    private static final class CallParticipantFeedback {
        private final String feedbackId;
        private final CallParticipant.ParticipantId participantId;

        public CallParticipantFeedback(CallParticipant.ParticipantId participantId, String feedbackId) {
            Intrinsics.checkNotNullParameter(participantId, "participantId");
            Intrinsics.checkNotNullParameter(feedbackId, "feedbackId");
            this.participantId = participantId;
            this.feedbackId = feedbackId;
        }

        public final CallParticipant.ParticipantId getParticipantId() {
            return this.participantId;
        }

        public final String getFeedbackId() {
            return this.feedbackId;
        }
    }

    @Override // ru.ok.android.webrtc.listeners.CallFeedbackListener
    public void onFeedback(CallFeedbackListener.Feedback feedback) {
        Intrinsics.checkNotNullParameter(feedback, "feedback");
        if (Intrinsics.areEqual(feedback.getRoomId(), this.store.getActiveRoomId())) {
            List listUnrollReceivedFeedback = unrollReceivedFeedback(feedback);
            if (listUnrollReceivedFeedback.isEmpty()) {
                return;
            }
            final ArrayList arrayList = new ArrayList();
            final List listProcessFeedbackForResolvedInternalIds = processFeedbackForResolvedInternalIds(listUnrollReceivedFeedback, arrayList);
            if (listProcessFeedbackForResolvedInternalIds.isEmpty()) {
                notifyResolvedFeedbackItems(arrayList);
                return;
            }
            IdMappingResolver idMappingResolver = this.idMappingResolver;
            List list = listProcessFeedbackForResolvedInternalIds;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((CallParticipantFeedback) it.next()).getParticipantId());
            }
            idMappingResolver.resolveExternalsByInternalsIds(arrayList2, new Runnable() { // from class: ru.ok.android.externcalls.sdk.feedback.internal.listeners.FeedbackListenerManagerImpl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    FeedbackListenerManagerImpl.onFeedback$lambda$1(this.f$0, listProcessFeedbackForResolvedInternalIds, arrayList);
                }
            }, new Runnable() { // from class: ru.ok.android.externcalls.sdk.feedback.internal.listeners.FeedbackListenerManagerImpl$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    FeedbackListenerManagerImpl.onFeedback$lambda$2(this.f$0, arrayList);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFeedback$lambda$1(FeedbackListenerManagerImpl this$0, List unresolvedFeedbackItems, List feedbacks) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(unresolvedFeedbackItems, "$unresolvedFeedbackItems");
        Intrinsics.checkNotNullParameter(feedbacks, "$feedbacks");
        this$0.processFeedbackForResolvedInternalIds(unresolvedFeedbackItems, feedbacks);
        this$0.notifyResolvedFeedbackItems(feedbacks);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFeedback$lambda$2(FeedbackListenerManagerImpl this$0, List feedbacks) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(feedbacks, "$feedbacks");
        this$0.notifyResolvedFeedbackItems(feedbacks);
    }

    public final void onFeedbackEnabledChanged(boolean z) {
        notifyFeedbackEnabledChanged(z);
    }

    private final void updateActiveFeedback(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ParticipantFeedback participantFeedback = (ParticipantFeedback) it.next();
            this.activeFeedback.put(participantFeedback.getParticipantId(), participantFeedback);
        }
    }

    private final void scheduleRemoving() {
        Long l = (Long) CollectionsKt.removeFirstOrNull(this.generations);
        if (l != null) {
            final long jLongValue = l.longValue();
            this.mainHandler.postDelayed(new Runnable() { // from class: ru.ok.android.externcalls.sdk.feedback.internal.listeners.FeedbackListenerManagerImpl$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    FeedbackListenerManagerImpl.scheduleRemoving$lambda$4(this.f$0, jLongValue);
                }
            }, jLongValue - System.currentTimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleRemoving$lambda$4(FeedbackListenerManagerImpl this$0, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.tryToRemoveOld(j);
    }

    private final void tryToRemoveOld(long j) {
        Iterator it = this.activeFeedback.entrySet().iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (((ParticipantFeedback) entry.getValue()).getFinishTimeMs() <= j) {
                it.remove();
                arrayList.add(entry.getValue());
            }
        }
        if (!arrayList.isEmpty()) {
            notifyFeedbackRemoved(arrayList);
        }
        scheduleRemoving();
    }

    private final void notifyFeedbackRemoved(List list) {
        Iterator it = this.listeners.iterator();
        if (it.hasNext()) {
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            throw null;
        }
    }

    private final void notifyFeedbackAdded(List list) {
        Iterator it = this.listeners.iterator();
        if (it.hasNext()) {
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            throw null;
        }
    }

    private final void notifyFeedbackEnabledChanged(boolean z) {
        Iterator it = this.listeners.iterator();
        if (it.hasNext()) {
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            throw null;
        }
    }

    private final List unrollReceivedFeedback(CallFeedbackListener.Feedback feedback) {
        List<CallFeedback> feedbacks = feedback.getFeedbacks();
        ArrayList arrayList = new ArrayList();
        for (CallFeedback callFeedback : feedbacks) {
            List participantIds = callFeedback.getParticipantIds();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(participantIds, 10));
            Iterator it = participantIds.iterator();
            while (it.hasNext()) {
                arrayList2.add(new CallParticipantFeedback((CallParticipant.ParticipantId) it.next(), callFeedback.getFeedbackId()));
            }
            CollectionsKt.addAll(arrayList, arrayList2);
        }
        return arrayList;
    }

    private final List processFeedbackForResolvedInternalIds(List list, List list2) {
        ParticipantId byInternal;
        long jCurrentTimeMillis = System.currentTimeMillis() + this.timeout;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CallParticipantFeedback callParticipantFeedback = (CallParticipantFeedback) it.next();
            ConversationParticipant byInternal2 = this.store.getByInternal(callParticipantFeedback.getParticipantId());
            if (byInternal2 == null || (byInternal = byInternal2.getExternalId()) == null) {
                byInternal = this.idMappingWrapper.getByInternal(callParticipantFeedback.getParticipantId());
            }
            ParticipantId participantId = byInternal;
            ParticipantFeedback participantFeedback = participantId != null ? new ParticipantFeedback(callParticipantFeedback.getFeedbackId(), jCurrentTimeMillis, participantId, null, 8, null) : null;
            if (participantFeedback != null) {
                list2.add(participantFeedback);
            } else {
                arrayList.add(callParticipantFeedback);
            }
        }
        this.generations.add(Long.valueOf(jCurrentTimeMillis));
        return arrayList;
    }

    private final void notifyResolvedFeedbackItems(List list) {
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ParticipantFeedback participantFeedback = (ParticipantFeedback) obj;
            ParticipantFeedback participantFeedback2 = (ParticipantFeedback) this.activeFeedback.get(participantFeedback.getParticipantId());
            if (!Intrinsics.areEqual(participantFeedback2 != null ? participantFeedback2.getKey() : null, participantFeedback.getKey())) {
                arrayList.add(obj);
            }
        }
        updateActiveFeedback(list);
        if (!arrayList.isEmpty()) {
            notifyFeedbackAdded(arrayList);
        }
        scheduleRemoving();
    }
}

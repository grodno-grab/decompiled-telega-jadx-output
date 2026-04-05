package ru.ok.android.externcalls.sdk.waiting_room;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.core.SingleEmitter;
import io.reactivex.rxjava3.core.SingleOnSubscribe;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.functions.Consumer;
import io.reactivex.rxjava3.functions.Function;
import io.reactivex.rxjava3.schedulers.Schedulers;
import io.reactivex.rxjava3.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.id.CallExternalIdConverter;
import ru.ok.android.externcalls.sdk.id.IdMappingWrapper;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.id.mapping.IdMappingResolver;
import ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants;
import ru.ok.android.webrtc.Call;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.chatroom.CallWaitingRoomEvent;
import ru.ok.android.webrtc.listeners.CallWaitingRoomListener;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.waiting.CallWaitingParticipant;
import ru.ok.android.webrtc.participant.waiting.CallWaitingParticipantId;
import ru.ok.android.webrtc.participant.waiting.CallWaitingRoomParticipantsPage;

/* JADX INFO: compiled from: WaitingRoomParticipants.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class WaitingRoomParticipants implements CallWaitingRoomListener {
    public static final Companion Companion = new Companion(null);
    private volatile Call call;
    private final CompositeDisposable compositeDisposable;
    private final IdMappingResolver idMappingResolver;
    private final IdMappingWrapper idMappingWrapper;
    private volatile boolean isMeAdmin;
    private volatile boolean isWaitingRoomEnabled;
    private volatile WaitingRoomParticipantsUpdate lastSentParticipantIds;
    private final Listener listener;
    private final PublishSubject loadEventSubject;
    private final RTCLog log;

    /* JADX INFO: compiled from: WaitingRoomParticipants.kt */
    public interface Listener {
        void onMeInWaitingRoomChanged(boolean z);

        void onWaitingRoomParticipantsChanged(WaitingRoomParticipantsUpdate waitingRoomParticipantsUpdate);
    }

    @Override // ru.ok.android.webrtc.listeners.CallWaitingRoomListener
    public void onFeedback(CallWaitingRoomEvent.Feedback event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // ru.ok.android.webrtc.listeners.CallWaitingRoomListener
    public void onHandUp(CallWaitingRoomEvent.HandUp event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // ru.ok.android.webrtc.listeners.CallWaitingRoomListener
    public void onPromotionUpdated(CallWaitingRoomEvent.PromotionApproved event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public WaitingRoomParticipants(Listener listener, IdMappingWrapper idMappingWrapper, IdMappingResolver idMappingResolver, RTCLog log) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(idMappingWrapper, "idMappingWrapper");
        Intrinsics.checkNotNullParameter(idMappingResolver, "idMappingResolver");
        Intrinsics.checkNotNullParameter(log, "log");
        this.listener = listener;
        this.idMappingWrapper = idMappingWrapper;
        this.idMappingResolver = idMappingResolver;
        this.log = log;
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.loadEventSubject = publishSubjectCreate;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.compositeDisposable = compositeDisposable;
        WaitingRoomParticipantsUpdate waitingRoomParticipantsUpdate = WaitingRoomParticipantsUpdate.EMPTY;
        this.lastSentParticipantIds = waitingRoomParticipantsUpdate;
        Disposable disposableForEach = publishSubjectCreate.throttleLatest(3L, TimeUnit.SECONDS).observeOn(Schedulers.io()).map(new Function() { // from class: ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants$loadDisposable$1
            @Override // io.reactivex.rxjava3.functions.Function
            public final WaitingRoomParticipantsUpdate apply(Boolean bool) {
                return this.this$0.loadWaitingParticipantIds();
            }
        }).onErrorReturnItem(waitingRoomParticipantsUpdate).observeOn(AndroidSchedulers.mainThread()).forEach(new Consumer() { // from class: ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants$loadDisposable$2
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(WaitingRoomParticipantsUpdate data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.this$0.notifyListener(data);
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableForEach, "forEach(...)");
        compositeDisposable.add(disposableForEach);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WaitingRoomParticipants.kt */
    static final class WaitingParticipantsPage {
        private boolean hasMore;
        private final List participantIds;

        public WaitingParticipantsPage(List participantIds, boolean z) {
            Intrinsics.checkNotNullParameter(participantIds, "participantIds");
            this.participantIds = participantIds;
            this.hasMore = z;
        }

        public final List getParticipantIds() {
            return this.participantIds;
        }

        public final boolean getHasMore() {
            return this.hasMore;
        }
    }

    public final void setCall(Call call) {
        this.call = call;
    }

    public final void onIsMeAdminMayHaveChanged(boolean z) {
        if (this.isMeAdmin != z) {
            this.isMeAdmin = z;
            update();
        }
    }

    public final void onWaitingRoomEnabled(boolean z) {
        if (this.isWaitingRoomEnabled != z) {
            this.isWaitingRoomEnabled = z;
            update();
        }
    }

    @Override // ru.ok.android.webrtc.listeners.CallWaitingRoomListener
    public void onMeInWaitingRoomChanged(boolean z) {
        this.listener.onMeInWaitingRoomChanged(z);
    }

    @Override // ru.ok.android.webrtc.listeners.CallWaitingRoomListener
    public void onAttendee(CallWaitingRoomEvent.Attendee event) {
        Intrinsics.checkNotNullParameter(event, "event");
        onWaitingRoomParticipantsMayHaveChanged();
    }

    private final void update() {
        if (shouldSendWaitingList()) {
            scheduleLoad();
        } else {
            notifyListenerWithEmptyList();
        }
    }

    private final void onWaitingRoomParticipantsMayHaveChanged() {
        if (shouldSendWaitingList()) {
            scheduleLoad();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WaitingRoomParticipantsUpdate loadWaitingParticipantIds() {
        CallWaitingParticipantId callWaitingParticipantIdFromInternalLong;
        boolean z;
        Call call = this.call;
        if (call == null || !this.isMeAdmin || !this.isWaitingRoomEnabled) {
            WaitingRoomParticipantsUpdate EMPTY = WaitingRoomParticipantsUpdate.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            return EMPTY;
        }
        ArrayList arrayList = new ArrayList();
        ConversationWaitingParticipantId conversationWaitingParticipantId = null;
        do {
            if (conversationWaitingParticipantId != null) {
                try {
                    Object objBlockingGet = resolveInternalIdSingle(conversationWaitingParticipantId).blockingGet();
                    Intrinsics.checkNotNullExpressionValue(objBlockingGet, "blockingGet(...)");
                    callWaitingParticipantIdFromInternalLong = fromInternalLong(conversationWaitingParticipantId, (CallParticipant.ParticipantId) objBlockingGet);
                } catch (Throwable th) {
                    this.log.log("WaitingRoomParticipants", "can't resolve internal id for " + conversationWaitingParticipantId + ". Error: " + th.getMessage());
                }
            } else {
                callWaitingParticipantIdFromInternalLong = null;
            }
            try {
                Object objBlockingGet2 = loadWaitingParticipantIdsPageSingle(call, callWaitingParticipantIdFromInternalLong).blockingGet();
                Intrinsics.checkNotNull(objBlockingGet2);
                WaitingParticipantsPage waitingParticipantsPage = (WaitingParticipantsPage) objBlockingGet2;
                Iterator it = waitingParticipantsPage.getParticipantIds().iterator();
                while (it.hasNext()) {
                    ParticipantId participantId = ((ConversationWaitingParticipantId) it.next()).getParticipantId();
                    Intrinsics.checkNotNullExpressionValue(participantId, "getParticipantId(...)");
                    arrayList.add(participantId);
                }
                z = waitingParticipantsPage.getHasMore() && !waitingParticipantsPage.getParticipantIds().isEmpty();
                if (!waitingParticipantsPage.getParticipantIds().isEmpty()) {
                    conversationWaitingParticipantId = (ConversationWaitingParticipantId) waitingParticipantsPage.getParticipantIds().get(waitingParticipantsPage.getParticipantIds().size() - 1);
                }
            } catch (Throwable th2) {
                this.log.log("WaitingRoomParticipants", "can't load next page. Error: " + th2.getMessage());
            }
        } while (z);
        HashSet hashSet = new HashSet(this.lastSentParticipantIds.participantsIds);
        HashSet hashSet2 = new HashSet(arrayList);
        hashSet.removeAll(arrayList);
        List participantsIds = this.lastSentParticipantIds.participantsIds;
        Intrinsics.checkNotNullExpressionValue(participantsIds, "participantsIds");
        hashSet2.removeAll(participantsIds);
        this.lastSentParticipantIds = new WaitingRoomParticipantsUpdate(arrayList, !hashSet2.isEmpty(), !hashSet.isEmpty());
        WaitingRoomParticipantsUpdate lastSentParticipantIds = this.lastSentParticipantIds;
        Intrinsics.checkNotNullExpressionValue(lastSentParticipantIds, "lastSentParticipantIds");
        return lastSentParticipantIds;
    }

    private final Single resolveInternalIdSingle(final ConversationWaitingParticipantId conversationWaitingParticipantId) {
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants$$ExternalSyntheticLambda1
            @Override // io.reactivex.rxjava3.core.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                WaitingRoomParticipants.resolveInternalIdSingle$lambda$1(this.f$0, conversationWaitingParticipantId, singleEmitter);
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resolveInternalIdSingle$lambda$1(WaitingRoomParticipants this$0, final ConversationWaitingParticipantId waitingParticipantId, final SingleEmitter emitter) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(waitingParticipantId, "$waitingParticipantId");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        IdMappingResolver idMappingResolver = this$0.idMappingResolver;
        ParticipantId participantId = waitingParticipantId.getParticipantId();
        Intrinsics.checkNotNullExpressionValue(participantId, "getParticipantId(...)");
        idMappingResolver.withInternalId(participantId, new ru.ok.android.webrtc.utils.Consumer() { // from class: ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants$$ExternalSyntheticLambda4
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                emitter.onSuccess((CallParticipant.ParticipantId) obj);
            }
        }, new Runnable() { // from class: ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                WaitingRoomParticipants.resolveInternalIdSingle$lambda$1$lambda$0(emitter, waitingParticipantId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resolveInternalIdSingle$lambda$1$lambda$0(SingleEmitter emitter, ConversationWaitingParticipantId waitingParticipantId) {
        Intrinsics.checkNotNullParameter(emitter, "$emitter");
        Intrinsics.checkNotNullParameter(waitingParticipantId, "$waitingParticipantId");
        emitter.onError(new RuntimeException("No external id for " + waitingParticipantId.getParticipantId()));
    }

    private final Single loadWaitingParticipantIdsPageSingle(final Call call, final CallWaitingParticipantId callWaitingParticipantId) {
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants$$ExternalSyntheticLambda0
            @Override // io.reactivex.rxjava3.core.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                WaitingRoomParticipants.loadWaitingParticipantIdsPageSingle$lambda$6(call, callWaitingParticipantId, this, singleEmitter);
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadWaitingParticipantIdsPageSingle$lambda$6(Call call, CallWaitingParticipantId callWaitingParticipantId, final WaitingRoomParticipants this$0, final SingleEmitter emitter) {
        Intrinsics.checkNotNullParameter(call, "$call");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        call.getWaitingRoomParticipants(callWaitingParticipantId, 50, false, new ru.ok.android.webrtc.utils.Consumer() { // from class: ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants$$ExternalSyntheticLambda2
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                WaitingRoomParticipants.loadWaitingParticipantIdsPageSingle$lambda$6$lambda$4(this.f$0, emitter, (CallWaitingRoomParticipantsPage) obj);
            }
        }, new Runnable() { // from class: ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                WaitingRoomParticipants.loadWaitingParticipantIdsPageSingle$lambda$6$lambda$5(emitter);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadWaitingParticipantIdsPageSingle$lambda$6$lambda$4(final WaitingRoomParticipants this$0, final SingleEmitter emitter, final CallWaitingRoomParticipantsPage page) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(emitter, "$emitter");
        Intrinsics.checkNotNullParameter(page, "page");
        final List participants = page.getParticipants();
        Intrinsics.checkNotNullExpressionValue(participants, "getParticipants(...)");
        this$0.putIdMappingsToCache(participants);
        List internalIdsToResolve = this$0.getInternalIdsToResolve(participants);
        if (internalIdsToResolve.isEmpty()) {
            emitter.onSuccess(new WaitingParticipantsPage(this$0.getResolvedWaitingParticipantIds(participants), page.hasMore()));
        } else {
            this$0.idMappingResolver.resolveExternalsByInternalsIds(internalIdsToResolve, new Runnable() { // from class: ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants$loadWaitingParticipantIdsPageSingle$lambda$6$lambda$4$$inlined$resolveInternalIds$1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        emitter.onSuccess(new WaitingRoomParticipants.WaitingParticipantsPage(this.this$0.getResolvedWaitingParticipantIds(participants), page.hasMore()));
                    } catch (Exception e) {
                        emitter.tryOnError(new RuntimeException("Can't resolve internal ids: " + e.getMessage()));
                    }
                }
            }, new Runnable() { // from class: ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants$loadWaitingParticipantIdsPageSingle$lambda$6$lambda$4$$inlined$resolveInternalIds$2
                @Override // java.lang.Runnable
                public final void run() {
                    RuntimeException runtimeException = new RuntimeException("Can't resolve extenral ids");
                    emitter.tryOnError(new RuntimeException("Can't resolve internal ids: " + runtimeException.getMessage()));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadWaitingParticipantIdsPageSingle$lambda$6$lambda$5(SingleEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "$emitter");
        emitter.tryOnError(new RuntimeException("Can't get waiting room partiicpants"));
    }

    private final CallWaitingParticipantId fromInternalLong(ConversationWaitingParticipantId conversationWaitingParticipantId, CallParticipant.ParticipantId participantId) {
        return new CallWaitingParticipantId(participantId, conversationWaitingParticipantId.addedTs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List getResolvedWaitingParticipantIds(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CallWaitingParticipant callWaitingParticipant = (CallWaitingParticipant) it.next();
            CallParticipant.ParticipantId participantId = callWaitingParticipant.getWaitingParticipantId().getParticipantId();
            Intrinsics.checkNotNullExpressionValue(participantId, "getParticipantId(...)");
            ParticipantId byInternal = this.idMappingWrapper.getByInternal(participantId);
            if (byInternal != null) {
                arrayList.add(new ConversationWaitingParticipantId(ParticipantId.withoutDeviceId(byInternal.id, byInternal.isAnon), callWaitingParticipant.getWaitingParticipantId().getAddedTs()));
            }
        }
        return arrayList;
    }

    private final List getInternalIdsToResolve(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CallWaitingParticipantId waitingParticipantId = ((CallWaitingParticipant) it.next()).getWaitingParticipantId();
            Intrinsics.checkNotNullExpressionValue(waitingParticipantId, "getWaitingParticipantId(...)");
            if (this.idMappingWrapper.getByInternal(waitingParticipantId.getParticipantId()) == null) {
                arrayList.add(waitingParticipantId.getParticipantId());
            }
        }
        return arrayList;
    }

    private final void putIdMappingsToCache(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CallWaitingParticipant callWaitingParticipant = (CallWaitingParticipant) it.next();
            ParticipantId participantIdConvert = CallExternalIdConverter.convert(callWaitingParticipant.getExternalId());
            if (participantIdConvert != null) {
                this.idMappingWrapper.addMapping(participantIdConvert, callWaitingParticipant.getWaitingParticipantId().getParticipantId());
            }
        }
    }

    private final void scheduleLoad() {
        this.loadEventSubject.onNext(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyListener(WaitingRoomParticipantsUpdate waitingRoomParticipantsUpdate) {
        if (shouldSendWaitingList()) {
            notifyIfListChanged(waitingRoomParticipantsUpdate);
        } else {
            notifyListenerWithEmptyList();
        }
    }

    private final boolean shouldSendWaitingList() {
        return this.isMeAdmin && this.isWaitingRoomEnabled;
    }

    private final void notifyListenerWithEmptyList() {
        this.lastSentParticipantIds = WaitingRoomParticipantsUpdate.EMPTY;
        WaitingRoomParticipantsUpdate lastSentParticipantIds = this.lastSentParticipantIds;
        Intrinsics.checkNotNullExpressionValue(lastSentParticipantIds, "lastSentParticipantIds");
        notifyIfListChanged(lastSentParticipantIds);
    }

    private final void notifyIfListChanged(WaitingRoomParticipantsUpdate waitingRoomParticipantsUpdate) {
        this.listener.onWaitingRoomParticipantsChanged(waitingRoomParticipantsUpdate);
    }

    public final void release() {
        this.compositeDisposable.dispose();
    }

    /* JADX INFO: compiled from: WaitingRoomParticipants.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

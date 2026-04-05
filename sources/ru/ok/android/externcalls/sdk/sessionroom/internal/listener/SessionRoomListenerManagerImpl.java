package ru.ok.android.externcalls.sdk.sessionroom.internal.listener;

import android.os.Handler;
import android.os.Looper;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.externcalls.sdk.sessionroom.SessionRoomsManager$OwnRoomsListener;
import ru.ok.android.externcalls.sdk.sessionroom.SessionRoomsManager$SessionRoomInfo;
import ru.ok.android.webrtc.listeners.CallSessionRoomsListener;
import ru.ok.android.webrtc.sessionroom.SessionRoom;

/* JADX INFO: compiled from: SessionRoomListenerManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SessionRoomListenerManagerImpl implements CallSessionRoomsListener {
    private final CopyOnWriteArraySet listeners;
    private final Handler mainHandler;
    private final ParticipantStore store;

    public SessionRoomListenerManagerImpl(ParticipantStore store) {
        Intrinsics.checkNotNullParameter(store, "store");
        this.store = store;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.listeners = new CopyOnWriteArraySet();
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomsListener
    public void onRoomRemoved(final CallSessionRoomsListener.RemovedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.mainHandler.post(new Runnable() { // from class: ru.ok.android.externcalls.sdk.sessionroom.internal.listener.SessionRoomListenerManagerImpl$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SessionRoomListenerManagerImpl.onRoomRemoved$lambda$3(this.f$0, params);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onRoomRemoved$lambda$3(SessionRoomListenerManagerImpl this$0, CallSessionRoomsListener.RemovedParams params) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(params, "$params");
        Iterator it = this$0.listeners.iterator();
        while (it.hasNext()) {
            ((SessionRoomsManager$OwnRoomsListener) it.next()).onRoomRemoved(new SessionRoomsManager$SessionRoomInfo(params.getRoomId(), null));
        }
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomsListener
    public void onRoomUpdated(final CallSessionRoomsListener.UpdatedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.mainHandler.post(new Runnable() { // from class: ru.ok.android.externcalls.sdk.sessionroom.internal.listener.SessionRoomListenerManagerImpl$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                SessionRoomListenerManagerImpl.onRoomUpdated$lambda$5(this.f$0, params);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onRoomUpdated$lambda$5(SessionRoomListenerManagerImpl this$0, CallSessionRoomsListener.UpdatedParams params) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(params, "$params");
        Iterator it = this$0.listeners.iterator();
        while (it.hasNext()) {
            ((SessionRoomsManager$OwnRoomsListener) it.next()).onRoomUpdated(new SessionRoomsManager$SessionRoomInfo(params.getRoomId(), params.getRoom()));
        }
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomsListener
    public void onCurrentParticipantInvitedToRoom(final CallSessionRoomsListener.InvitedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.mainHandler.post(new Runnable() { // from class: ru.ok.android.externcalls.sdk.sessionroom.internal.listener.SessionRoomListenerManagerImpl$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                SessionRoomListenerManagerImpl.onCurrentParticipantInvitedToRoom$lambda$7(this.f$0, params);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCurrentParticipantInvitedToRoom$lambda$7(SessionRoomListenerManagerImpl this$0, CallSessionRoomsListener.InvitedParams params) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(params, "$params");
        Iterator it = this$0.listeners.iterator();
        while (it.hasNext()) {
            ((SessionRoomsManager$OwnRoomsListener) it.next()).onProposedRoomChanged(new SessionRoomsManager$SessionRoomInfo(params.getRoomId(), params.getRoom()));
        }
    }

    @Override // ru.ok.android.webrtc.listeners.CallSessionRoomsListener
    public void onCurrentParticipantActiveRoomChanged(final CallSessionRoomsListener.ActiveRoomChangedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.mainHandler.post(new Runnable() { // from class: ru.ok.android.externcalls.sdk.sessionroom.internal.listener.SessionRoomListenerManagerImpl$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                SessionRoomListenerManagerImpl.onCurrentParticipantActiveRoomChanged$lambda$9(this.f$0, params);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCurrentParticipantActiveRoomChanged$lambda$9(SessionRoomListenerManagerImpl this$0, CallSessionRoomsListener.ActiveRoomChangedParams params) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(params, "$params");
        Iterator it = this$0.listeners.iterator();
        while (it.hasNext()) {
            ((SessionRoomsManager$OwnRoomsListener) it.next()).onActiveRoomChanged(new SessionRoomsManager$SessionRoomInfo(params.getRoomId(), params.getRoom()));
        }
    }

    public void addListener(SessionRoomsManager$OwnRoomsListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.add(listener);
        sendActualState(listener);
    }

    private final void sendActualState(final SessionRoomsManager$OwnRoomsListener sessionRoomsManager$OwnRoomsListener) {
        this.mainHandler.post(new Runnable() { // from class: ru.ok.android.externcalls.sdk.sessionroom.internal.listener.SessionRoomListenerManagerImpl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SessionRoomListenerManagerImpl.sendActualState$lambda$12(this.f$0, sessionRoomsManager$OwnRoomsListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendActualState$lambda$12(SessionRoomListenerManagerImpl this$0, SessionRoomsManager$OwnRoomsListener listener) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(listener, "$listener");
        if (this$0.listeners.contains(listener)) {
            SessionRoom proposedRoom = this$0.store.getProposedRoom();
            if (proposedRoom != null) {
                listener.onProposedRoomChanged(new SessionRoomsManager$SessionRoomInfo(proposedRoom.getId(), proposedRoom));
            }
            SessionRoom activeRoom = this$0.store.getActiveRoom();
            if (activeRoom != null) {
                listener.onActiveRoomChanged(new SessionRoomsManager$SessionRoomInfo(activeRoom.getId(), activeRoom));
            }
        }
    }
}

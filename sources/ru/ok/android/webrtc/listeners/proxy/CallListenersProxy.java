package ru.ok.android.webrtc.listeners.proxy;

/* JADX INFO: loaded from: classes5.dex */
public interface CallListenersProxy {
    ActiveSessionRoomParticipantsListenerProxy getActiveSessionRoomParticipantsListenerProxy();

    AsrListenerProxy getAsrListenerProxy();

    ChatListenerProxy getChatListenerProxy();

    ContactCallListenerProxy getContactCallListenerProxy();

    FeedbackListenerProxy getFeedbackListenerProxy();

    NetworkStatusListenerProxy getNetworkStatusListenerProxy();

    ParticipantStateListenerProxy getParticipantStateListenerProxy();

    ParticipantsListenerProxy getParticipantsListenerProxy();

    RateCallListenerProxy getRateCallListenersProxy();

    RecordListenerProxy getRecordProxy();

    SessionRoomAsrRecordListenerProxy getSessionRoomAsrRecordInfoProxy();

    SessionRoomRecordInfoListenerProxy getSessionRoomRecordInfoProxy();

    SessionRoomsListenerProxy getSessionRoomsListenerProxy();

    UrlSharingListenerProxy getUrlSharingListenerProxy();

    VideoQualityListenerProxy getVideoQualityListenerProxy();

    WaitingRoomListenerProxy getWaitingRoomListenerProxy();
}

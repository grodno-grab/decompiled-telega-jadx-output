package ru.ok.android.webrtc.di.factory;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.listeners.proxy.CallListenersProxy;
import ru.ok.android.webrtc.media_options.internal.CallMediaOptionsDelegate;
import ru.ok.android.webrtc.participant.CallParticipants;
import ru.ok.android.webrtc.sessionroom.CallSessionRooms;
import ru.ok.android.webrtc.sessionroom.CallSessionRoomsManager;
import ru.ok.android.webrtc.sessionroom.GetRoomsCommand;
import ru.ok.android.webrtc.signaling.participant.GetParticipantListChunkCommand;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class CallSessionRoomsManagerFactory {
    public final RTCLog a;
    public final CallParticipants b;
    public final CallSessionRooms c;
    public final CallMediaOptionsDelegate d;
    public final CallListenersProxy e;
    public final TimeProvider f;

    public CallSessionRoomsManagerFactory(RTCLog logger, CallParticipants callParticipants, CallSessionRooms callSessionRooms, CallMediaOptionsDelegate mediaOptionsDelegate, CallListenersProxy callListenersProxy, TimeProvider serverTimeProvider) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(callParticipants, "callParticipants");
        Intrinsics.checkNotNullParameter(callSessionRooms, "callSessionRooms");
        Intrinsics.checkNotNullParameter(mediaOptionsDelegate, "mediaOptionsDelegate");
        Intrinsics.checkNotNullParameter(callListenersProxy, "callListenersProxy");
        Intrinsics.checkNotNullParameter(serverTimeProvider, "serverTimeProvider");
        this.a = logger;
        this.b = callParticipants;
        this.c = callSessionRooms;
        this.d = mediaOptionsDelegate;
        this.e = callListenersProxy;
        this.f = serverTimeProvider;
    }

    public final CallSessionRoomsManager createCallSessionRoomsManager(GetParticipantListChunkCommand getParticipantListChunkCommand, GetRoomsCommand getAllRoomsCommand) {
        Intrinsics.checkNotNullParameter(getParticipantListChunkCommand, "getParticipantListChunkCommand");
        Intrinsics.checkNotNullParameter(getAllRoomsCommand, "getAllRoomsCommand");
        return new CallSessionRoomsManager(this.a, this.b, this.c, this.d, this.e, getParticipantListChunkCommand, getAllRoomsCommand, this.f);
    }
}

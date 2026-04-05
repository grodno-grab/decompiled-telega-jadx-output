package ru.ok.android.externcalls.sdk.sessionroom.internal.participant;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import ru.ok.android.externcalls.sdk.id.IdMappingWrapper;
import ru.ok.android.externcalls.sdk.id.mapping.IdMappingResolver;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.externcalls.sdk.sessionroom.SessionRoomsManager$OwnRoomsListener;
import ru.ok.android.externcalls.sdk.sessionroom.SessionRoomsManager$SessionRoomInfo;
import ru.ok.android.externcalls.sdk.sessionroom.internal.listener.SessionRoomListenerManagerImpl;
import ru.ok.android.webrtc.sessionroom.SessionRoom;

/* JADX INFO: compiled from: SessionRoomParticipantsDataProviderImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SessionRoomParticipantsDataProviderImpl {
    private final IdMappingResolver idMappingResolver;
    private final IdMappingWrapper idMappingWrapper;
    private final Map knownSessionRooms;
    private final SessionRoomParticipantsDataProviderImpl$roomsListener$1 roomsListener;
    private final ParticipantStore store;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [ru.ok.android.externcalls.sdk.sessionroom.SessionRoomsManager$OwnRoomsListener, ru.ok.android.externcalls.sdk.sessionroom.internal.participant.SessionRoomParticipantsDataProviderImpl$roomsListener$1] */
    public SessionRoomParticipantsDataProviderImpl(ParticipantStore store, SessionRoomListenerManagerImpl listenerManager, IdMappingResolver idMappingResolver, IdMappingWrapper idMappingWrapper) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(listenerManager, "listenerManager");
        Intrinsics.checkNotNullParameter(idMappingResolver, "idMappingResolver");
        Intrinsics.checkNotNullParameter(idMappingWrapper, "idMappingWrapper");
        this.store = store;
        this.idMappingResolver = idMappingResolver;
        this.idMappingWrapper = idMappingWrapper;
        this.knownSessionRooms = new LinkedHashMap();
        ?? r2 = new SessionRoomsManager$OwnRoomsListener() { // from class: ru.ok.android.externcalls.sdk.sessionroom.internal.participant.SessionRoomParticipantsDataProviderImpl$roomsListener$1
            @Override // ru.ok.android.externcalls.sdk.sessionroom.SessionRoomsManager$OwnRoomsListener
            public void onActiveRoomChanged(SessionRoomsManager$SessionRoomInfo event) {
                Intrinsics.checkNotNullParameter(event, "event");
            }

            @Override // ru.ok.android.externcalls.sdk.sessionroom.SessionRoomsManager$OwnRoomsListener
            public void onProposedRoomChanged(SessionRoomsManager$SessionRoomInfo event) {
                Intrinsics.checkNotNullParameter(event, "event");
            }

            @Override // ru.ok.android.externcalls.sdk.sessionroom.SessionRoomsManager$OwnRoomsListener
            public void onRoomRemoved(SessionRoomsManager$SessionRoomInfo event) {
                Intrinsics.checkNotNullParameter(event, "event");
                Map map = this.this$0.knownSessionRooms;
                TypeIntrinsics.asMutableMap(map).remove(event.getRoomId());
            }

            @Override // ru.ok.android.externcalls.sdk.sessionroom.SessionRoomsManager$OwnRoomsListener
            public void onRoomUpdated(SessionRoomsManager$SessionRoomInfo event) {
                Intrinsics.checkNotNullParameter(event, "event");
                SessionRoom room = event.getRoom();
                if (room == null) {
                    return;
                }
                this.this$0.knownSessionRooms.put(room.getId(), room);
            }
        };
        this.roomsListener = r2;
        listenerManager.addListener(r2);
    }
}

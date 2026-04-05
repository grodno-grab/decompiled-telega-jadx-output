package ru.ok.android.externcalls.sdk.sessionroom;

/* JADX INFO: compiled from: SessionRoomsManager.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface SessionRoomsManager$OwnRoomsListener {
    void onActiveRoomChanged(SessionRoomsManager$SessionRoomInfo sessionRoomsManager$SessionRoomInfo);

    void onProposedRoomChanged(SessionRoomsManager$SessionRoomInfo sessionRoomsManager$SessionRoomInfo);

    void onRoomRemoved(SessionRoomsManager$SessionRoomInfo sessionRoomsManager$SessionRoomInfo);

    void onRoomUpdated(SessionRoomsManager$SessionRoomInfo sessionRoomsManager$SessionRoomInfo);
}

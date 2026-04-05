package ru.ok.android.webrtc.sessionroom;

/* JADX INFO: loaded from: classes5.dex */
public interface SessionRoomId {

    public static final class MainCall implements SessionRoomId {
        public static final MainCall INSTANCE = new MainCall();
    }

    public static final class Room implements SessionRoomId {
        public final int a;

        public Room(int i) {
            this.a = i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Room) && this.a == ((Room) obj).a;
        }

        public final int getId() {
            return this.a;
        }

        public int hashCode() {
            return Integer.hashCode(this.a);
        }

        public String toString() {
            return "Room(id=" + this.a + ")";
        }
    }
}

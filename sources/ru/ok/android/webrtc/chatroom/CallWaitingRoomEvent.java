package ru.ok.android.webrtc.chatroom;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.feedback.CallFeedback;

/* JADX INFO: loaded from: classes5.dex */
public interface CallWaitingRoomEvent {

    public static final class Attendee implements CallWaitingRoomEvent {
        public final int a;
        public final List b;
        public final List c;

        public Attendee(int i, List addedParticipantIds, List removedParticipantIds) {
            Intrinsics.checkNotNullParameter(addedParticipantIds, "addedParticipantIds");
            Intrinsics.checkNotNullParameter(removedParticipantIds, "removedParticipantIds");
            this.a = i;
            this.b = addedParticipantIds;
            this.c = removedParticipantIds;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Attendee)) {
                return false;
            }
            Attendee attendee = (Attendee) obj;
            return this.a == attendee.a && Intrinsics.areEqual(this.b, attendee.b) && Intrinsics.areEqual(this.c, attendee.c);
        }

        public final List getAddedParticipantIds() {
            return this.b;
        }

        public final List getRemovedParticipantIds() {
            return this.c;
        }

        public final int getTotalCount() {
            return this.a;
        }

        public int hashCode() {
            return this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31);
        }

        public String toString() {
            return "Attendee(totalCount=" + this.a + ", addedParticipantIds=" + this.b + ", removedParticipantIds=" + this.c + ")";
        }
    }

    public static final class Feedback implements CallWaitingRoomEvent {
        public final CallFeedback a;

        public Feedback(CallFeedback feedback) {
            Intrinsics.checkNotNullParameter(feedback, "feedback");
            this.a = feedback;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Feedback) && Intrinsics.areEqual(this.a, ((Feedback) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "Feedback(feedback=" + this.a + ")";
        }
    }

    public static final class HandUp implements CallWaitingRoomEvent {
        public final int a;
        public final List b;
        public final List c;

        public HandUp(int i, List addedParticipantIds, List removedParticipantIds) {
            Intrinsics.checkNotNullParameter(addedParticipantIds, "addedParticipantIds");
            Intrinsics.checkNotNullParameter(removedParticipantIds, "removedParticipantIds");
            this.a = i;
            this.b = addedParticipantIds;
            this.c = removedParticipantIds;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HandUp)) {
                return false;
            }
            HandUp handUp = (HandUp) obj;
            return this.a == handUp.a && Intrinsics.areEqual(this.b, handUp.b) && Intrinsics.areEqual(this.c, handUp.c);
        }

        public final List getAddedParticipantIds() {
            return this.b;
        }

        public final List getRemovedParticipantIds() {
            return this.c;
        }

        public final int getTotalCount() {
            return this.a;
        }

        public int hashCode() {
            return this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31);
        }

        public String toString() {
            return "HandUp(totalCount=" + this.a + ", addedParticipantIds=" + this.b + ", removedParticipantIds=" + this.c + ")";
        }
    }

    public static final class PromotionApproved implements CallWaitingRoomEvent {
        public final boolean a;

        public PromotionApproved(boolean z) {
            this.a = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PromotionApproved) && this.a == ((PromotionApproved) obj).a;
        }

        public final boolean getApproved() {
            return this.a;
        }

        public int hashCode() {
            return Boolean.hashCode(this.a);
        }

        public String toString() {
            return "PromotionApproved(approved=" + this.a + ")";
        }
    }
}

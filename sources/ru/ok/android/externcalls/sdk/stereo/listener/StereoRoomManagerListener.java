package ru.ok.android.externcalls.sdk.stereo.listener;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StereoRoomManagerListener.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface StereoRoomManagerListener {
    void onHandStatusChange(HandStatusUpdated handStatusUpdated);

    void onListenersChanged(ListenersUpdated listenersUpdated);

    void onOwnPromotionChanged(boolean z);

    void onPromotionRequestUpdated(PromotionRequestUpdated promotionRequestUpdated);

    /* JADX INFO: compiled from: StereoRoomManagerListener.kt */
    public static final class ListenersUpdated {
        private final List addedParticipantIds;
        private final List removedParticipantIds;
        private final int totalCount;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ListenersUpdated)) {
                return false;
            }
            ListenersUpdated listenersUpdated = (ListenersUpdated) obj;
            return this.totalCount == listenersUpdated.totalCount && Intrinsics.areEqual(this.addedParticipantIds, listenersUpdated.addedParticipantIds) && Intrinsics.areEqual(this.removedParticipantIds, listenersUpdated.removedParticipantIds);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.totalCount) * 31) + this.addedParticipantIds.hashCode()) * 31) + this.removedParticipantIds.hashCode();
        }

        public String toString() {
            return "ListenersUpdated(totalCount=" + this.totalCount + ", addedParticipantIds=" + this.addedParticipantIds + ", removedParticipantIds=" + this.removedParticipantIds + ")";
        }

        public ListenersUpdated(int i, List addedParticipantIds, List removedParticipantIds) {
            Intrinsics.checkNotNullParameter(addedParticipantIds, "addedParticipantIds");
            Intrinsics.checkNotNullParameter(removedParticipantIds, "removedParticipantIds");
            this.totalCount = i;
            this.addedParticipantIds = addedParticipantIds;
            this.removedParticipantIds = removedParticipantIds;
        }
    }

    /* JADX INFO: compiled from: StereoRoomManagerListener.kt */
    public static final class HandStatusUpdated {
        private final List raisedHands;
        private final int totalCount;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HandStatusUpdated)) {
                return false;
            }
            HandStatusUpdated handStatusUpdated = (HandStatusUpdated) obj;
            return this.totalCount == handStatusUpdated.totalCount && Intrinsics.areEqual(this.raisedHands, handStatusUpdated.raisedHands);
        }

        public int hashCode() {
            return (Integer.hashCode(this.totalCount) * 31) + this.raisedHands.hashCode();
        }

        public String toString() {
            return "HandStatusUpdated(totalCount=" + this.totalCount + ", raisedHands=" + this.raisedHands + ")";
        }

        public HandStatusUpdated(int i, List raisedHands) {
            Intrinsics.checkNotNullParameter(raisedHands, "raisedHands");
            this.totalCount = i;
            this.raisedHands = raisedHands;
        }
    }

    /* JADX INFO: compiled from: StereoRoomManagerListener.kt */
    public static final class PromotionRequestUpdated {
        private final boolean approved;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PromotionRequestUpdated) && this.approved == ((PromotionRequestUpdated) obj).approved;
        }

        public int hashCode() {
            return Boolean.hashCode(this.approved);
        }

        public String toString() {
            return "PromotionRequestUpdated(approved=" + this.approved + ")";
        }

        public PromotionRequestUpdated(boolean z) {
            this.approved = z;
        }
    }
}

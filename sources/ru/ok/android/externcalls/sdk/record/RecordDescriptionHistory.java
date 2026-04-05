package ru.ok.android.externcalls.sdk.record;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecordDescriptionHistory.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class RecordDescriptionHistory {
    private final RecordDescription currentState;
    private final RecordDescription previousState;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecordDescriptionHistory)) {
            return false;
        }
        RecordDescriptionHistory recordDescriptionHistory = (RecordDescriptionHistory) obj;
        return Intrinsics.areEqual(this.currentState, recordDescriptionHistory.currentState) && Intrinsics.areEqual(this.previousState, recordDescriptionHistory.previousState);
    }

    public int hashCode() {
        RecordDescription recordDescription = this.currentState;
        int iHashCode = (recordDescription == null ? 0 : recordDescription.hashCode()) * 31;
        RecordDescription recordDescription2 = this.previousState;
        return iHashCode + (recordDescription2 != null ? recordDescription2.hashCode() : 0);
    }

    public String toString() {
        return "RecordDescriptionHistory(currentState=" + this.currentState + ", previousState=" + this.previousState + ")";
    }

    public RecordDescriptionHistory(RecordDescription recordDescription, RecordDescription recordDescription2) {
        this.currentState = recordDescription;
        this.previousState = recordDescription2;
    }

    public final RecordDescription getCurrentState() {
        return this.currentState;
    }
}
